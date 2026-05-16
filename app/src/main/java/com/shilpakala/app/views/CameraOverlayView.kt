package com.shilpakala.app.views

import android.content.Context
import android.graphics.*
import android.util.AttributeSet
import android.view.View

class CameraOverlayView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private val dimPaint = Paint().apply {
        color = Color.parseColor("#80000000")
        style = Paint.Style.FILL
    }

    private val borderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#FFD700")
        style = Paint.Style.STROKE
        strokeWidth = 3f
    }

    private val cornerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#FFD700")
        style = Paint.Style.STROKE
        strokeWidth = 8f
        strokeCap = Paint.Cap.ROUND
    }

    private val frameRect = RectF()
    private val cornerLength = 40f

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val w = width.toFloat()
        val h = height.toFloat()
        val margin = w * 0.1f
        val frameW = w - margin * 2
        val frameH = frameW * 1.2f
        val frameTop = (h - frameH) / 2f
        frameRect.set(margin, frameTop, margin + frameW, frameTop + frameH)

        // Draw dim overlay using save/clipRect
        canvas.save()
        canvas.clipRect(0f, 0f, w, h)
        canvas.drawRect(0f, 0f, w, h, dimPaint)
        canvas.restore()

        // Clear inside frame
        val clearPaint = Paint().apply {
            xfermode = PorterDuffXfermode(PorterDuff.Mode.CLEAR)
        }
        canvas.drawRect(frameRect, clearPaint)

        // Draw frame border
        canvas.drawRect(frameRect, borderPaint)

        // Draw corner accents
        val l = frameRect.left
        val t = frameRect.top
        val r = frameRect.right
        val b = frameRect.bottom

        // Top-left
        canvas.drawLine(l, t, l + cornerLength, t, cornerPaint)
        canvas.drawLine(l, t, l, t + cornerLength, cornerPaint)
        // Top-right
        canvas.drawLine(r - cornerLength, t, r, t, cornerPaint)
        canvas.drawLine(r, t, r, t + cornerLength, cornerPaint)
        // Bottom-left
        canvas.drawLine(l, b - cornerLength, l, b, cornerPaint)
        canvas.drawLine(l, b, l + cornerLength, b, cornerPaint)
        // Bottom-right
        canvas.drawLine(r - cornerLength, b, r, b, cornerPaint)
        canvas.drawLine(r, b - cornerLength, r, b, cornerPaint)
    }

    override fun setLayerType(layerType: Int, paint: Paint?) {
        super.setLayerType(LAYER_TYPE_SOFTWARE, paint)
    }

    init {
        setLayerType(LAYER_TYPE_SOFTWARE, null)
    }
}
