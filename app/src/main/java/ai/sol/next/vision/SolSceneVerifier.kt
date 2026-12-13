package ai.sol.next.vision

import ai.onnxruntime.OnnxTensor
import ai.onnxruntime.OrtEnvironment
import ai.onnxruntime.OrtSession
import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Rect
import kotlinx.coroutines.*
import kotlinx.coroutines.sync.Mutex
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.FloatBuffer
import java.util.Locale

/** Optional corroboration only. This classifier does not return actionable handles or coordinates. */
object SolSceneVerifier {
    private const val SIZE=224
    private const val AREA=SIZE*SIZE
    private val unit=Mutex()
    private val mean=floatArrayOf(.48145466f,.4578275f,.40821073f)
    private val scale=floatArrayOf(.26862954f,.26130258f,.27577711f)
    private class Encoder(context:Context) {
        val names=context.assets.open("concepts.txt").bufferedReader().use { it.readLines() }
        val vectors=FloatArray(names.size*512)
        val env=OrtEnvironment.getEnvironment()
        val session:OrtSession
        init {
            val data=context.assets.open("concepts.f32").use {it.readBytes()}
            require(data.size==vectors.size*4)
            ByteBuffer.wrap(data).order(ByteOrder.LITTLE_ENDIAN).asFloatBuffer().get(vectors)
            session=OrtSession.SessionOptions().use { options->
                options.setIntraOpNumThreads(2)
                options.setInterOpNumThreads(1)
                options.setOptimizationLevel(OrtSession.SessionOptions.OptLevel.ALL_OPT)
                context.assets.open("tinyclip.onnx").use {env.createSession(it.readBytes(),options)}
            }
        }
    }
    @Volatile private var encoder:Encoder?=null
    data class Match(val concept:String,val similarity:Float,val margin:Float)

    /** No backlog when calls overlap. A result can only be consumed by the request for its own bitmap. */
    suspend fun observe(context:Context,source:Bitmap):Match?=withContext(Dispatchers.Default) {
        if(source.isRecycled || source.width<64 || source.height<64 || !unit.tryLock())return@withContext null
        try {
            val e=encoder ?: Encoder(context.applicationContext).also { encoder=it }
            ensureActive()
            val edge=minOf(source.width,source.height)
            val x=(source.width-edge)/2
            val y=(source.height-edge)/2
            val scaled=Bitmap.createBitmap(SIZE,SIZE,Bitmap.Config.ARGB_8888)
            val pixels=IntArray(AREA)
            try {
                Canvas(scaled).drawBitmap(source,Rect(x,y,x+edge,y+edge),Rect(0,0,SIZE,SIZE),Paint(Paint.FILTER_BITMAP_FLAG))
                scaled.getPixels(pixels,0,SIZE,0,0,SIZE,SIZE)
            } finally {scaled.recycle()}
            val dest=FloatArray(AREA*3)
            for(i in pixels.indices) {
                val v=pixels[i]
                dest[i]=(((v ushr 16) and 255)/255f-mean[0])/scale[0]
                dest[i+AREA]=(((v ushr 8) and 255)/255f-mean[1])/scale[1]
                dest[i+2*AREA]=((v and 255)/255f-mean[2])/scale[2]
            }
            ensureActive()
            val z=FloatArray(512)
            OnnxTensor.createTensor(e.env,FloatBuffer.wrap(dest),longArrayOf(1,3,224,224)).use { t->
                e.session.run(mapOf("pixels" to t)).use { result ->
                    (result[0] as OnnxTensor).floatBuffer.get(z)
                }
            }
            var first=-1f;var second=-1f;var best=-1
            for(k in e.names.indices) {
                var dot=0f
                for(i in z.indices)dot+=e.vectors[k*512+i]*z[i]
                if(dot>first) { second=first;first=dot;best=k } else if(dot>second)second=dot
            }
            if(best<0 || !first.isFinite())null else Match(e.names[best],first,first-second)
        } catch(c:CancellationException){throw c}
          catch(_:Exception){null}
          catch(_:LinkageError){null}
          finally {unit.unlock()}
    }

    fun agreed(match:Match?,labels:List<String>,ocrCount:Int):String {
        if(match==null || match.similarity<.26f || match.margin<.032f || ocrCount>=4) return ""
        val tokens=match.concept.lowercase(Locale.ROOT).split(' ').filter { it.length>=3 && it !in generic }
        val seen=labels.map {it.lowercase(Locale.ROOT).trim()}.filter {it.length>=3}.toSet()
        val supported=tokens.filter {it in seen}
        if(supported.isEmpty())return ""
        // Only report the overlapping terms. Do not imply that the entire generated hypothesis was verified.
        return "Visual context agreed by local image encoders (non-actionable): "+supported.distinct().joinToString(", ")
    }
    private val generic=setOf("the","and","with","screen","photo","photograph","image","app","game","object","video","picture","view","page","text","white","black","computer")
}
