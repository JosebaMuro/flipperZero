package es.flipperremote.ui

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Rect
import android.view.View
import com.flipperdevices.protobuf.screen.Gui

/** Dibuja la pantalla 128x64 del Flipper escalada sin suavizado (píxeles nítidos). */
class ScreenView(ctx: Context) : View(ctx) {
    companion object {
        const val W = 128
        const val H = 64
        val FG = Color.rgb(0, 0, 0)
        val BG = Color.rgb(255, 130, 0) // naranja Flipper
    }

    private val bitmap = Bitmap.createBitmap(W, H, Bitmap.Config.ARGB_8888)
    private val pixels = IntArray(W * H) { BG }
    private val paint = Paint().apply { isFilterBitmap = false; isAntiAlias = false }
    private val dst = Rect()

    init {
        bitmap.setPixels(pixels, 0, W, 0, 0, W, H)
    }

    /** Copia del frame actual (para guardarlo o pasárselo a la IA con visión). */
    fun snapshot(): Bitmap = synchronized(bitmap) { bitmap.copy(Bitmap.Config.ARGB_8888, false) }

    /** Decodifica el formato del Flipper: data[x + (y/8)*128], bit (y%8). Seguro desde cualquier hilo. */
    fun setFrame(frame: Gui.ScreenFrame) {
        val data = frame.data.toByteArray()
        if (data.size < W * H / 8) return
        val flip = frame.orientation == Gui.ScreenOrientation.HORIZONTAL_FLIP
        for (y in 0 until H) {
            for (x in 0 until W) {
                val on = (data[x + (y / 8) * W].toInt() shr (y % 8)) and 1 == 1
                val tx = if (flip) W - 1 - x else x
                val ty = if (flip) H - 1 - y else y
                pixels[ty * W + tx] = if (on) FG else BG
            }
        }
        synchronized(bitmap) { bitmap.setPixels(pixels, 0, W, 0, 0, W, H) }
        postInvalidate()
    }

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        val w = MeasureSpec.getSize(widthMeasureSpec)
        setMeasuredDimension(w, w * H / W)
    }

    override fun onDraw(canvas: Canvas) {
        dst.set(0, 0, width, height)
        synchronized(bitmap) { canvas.drawBitmap(bitmap, null, dst, paint) }
    }
}
