package ai.sol.next.vision

import android.graphics.Bitmap
import kotlin.math.*

/** Compare every pixel to the frame that produced the OCR boxes. No raw frames retained. */
internal class ScreenTiles private constructor(val width:Int,val height:Int,private val cells:LongArray) {
    companion object {
        private const val EDGE=48
        private val scratch=ThreadLocal<IntArray>()
        fun from(bitmap:Bitmap):ScreenTiles {
            val w=bitmap.width
            val h=bitmap.height
            val buf=scratch.get()?.takeIf{it.size>=w*EDGE} ?: IntArray(w*EDGE).also { scratch.set(it) }
            val cells=LongArray(((w+EDGE-1)/EDGE)*((h+EDGE-1)/EDGE))
            var idx=0
            for(y in 0 until h step EDGE) {
                val rows=min(h-y,EDGE)
                bitmap.getPixels(buf,0,w,0,y,w,rows)
                for(x in 0 until w step EDGE) {
                    val cols=min(w-x,EDGE)
                    var hash=-3750763034362895579L
                    for(row in 0 until rows) {
                        var cursor=row*w+x
                        val stop=cursor+cols
                        while(cursor<stop) hash=(hash xor buf[cursor++].toLong())*1099511628211L
                    }
                    cells[idx++]=hash
                }
            }
            return ScreenTiles(w,h,cells)
        }
    }
    /** Empty = unchanged, null = refresh all. Otherwise crop in the 0..999 coordinate space. */
    fun dirty(previous:ScreenTiles?):IntArray? {
        if(previous==null || previous.width!=width || previous.height!=height)return null
        val cols=(width+EDGE-1)/EDGE
        var x0=width;var x1=0;var y0=height;var y1=0
        for(i in cells.indices) if(cells[i]!=previous.cells[i]) {
            val x=(i%cols)*EDGE; val y=(i/cols)*EDGE
            x0=min(x,x0); x1=max(x+EDGE,x1); y0=min(y,y0); y1=max(y+EDGE,y1)
        }
        if(x1==0)return intArrayOf()
        if((x1-x0).toLong()*(y1-y0)>width.toLong()*height/3) return null
        return intArrayOf(999*x0/width,999*y0/height,min(999,1000*x1/width),min(999,1000*y1/height))
    }
}
