package com.shilpakala.app.helpers

import android.content.Context
import android.graphics.*

object BitmapOverlayHelper {

    fun addBrandingOverlay(
        context: Context,
        original: Bitmap,
        artisanName: String,
        woodType: String,
        price: String,
        showHandmade: Boolean,
        showHeritage: Boolean
    ): Bitmap {
        val result = original.copy(Bitmap.Config.ARGB_8888, true)
        val canvas = Canvas(result)
        val density = context.resources.displayMetrics.density

        val bottomBarHeightPx = (80 * density).toInt()
        val paddingPx = (12 * density).toInt()
        val badgePaddingH = (10 * density).toInt()
        val cornerRadius = 10 * density

        // === BOTTOM DARK BAR ===
        val bottomBarPaint = Paint().apply {
            color = Color.parseColor("#CC000000")
            style = Paint.Style.FILL
        }
        val bottomBarTop = result.height - bottomBarHeightPx
        canvas.drawRect(
            0f, bottomBarTop.toFloat(),
            result.width.toFloat(), result.height.toFloat(),
            bottomBarPaint
        )

        // === BOTTOM TEXT (artisan info) ===
        val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.WHITE
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        }
        val nameFontSize = 16 * density
        textPaint.textSize = nameFontSize

        val displayName = if (artisanName.isNotBlank()) artisanName else "Artisan"
        val displayWood = if (woodType.isNotBlank()) woodType else "Wood"
        val displayPrice = if (price.isNotBlank()) "₹$price" else ""

        val line1 = "$displayName  |  $displayWood"
        val line2 = displayPrice

        canvas.drawText(
            line1,
            paddingPx.toFloat(),
            bottomBarTop + (bottomBarHeightPx * 0.42f),
            textPaint
        )

        if (line2.isNotEmpty()) {
            textPaint.textSize = 18 * density
            textPaint.color = Color.parseColor("#FFD700")
            canvas.drawText(
                line2,
                paddingPx.toFloat(),
                bottomBarTop + (bottomBarHeightPx * 0.78f),
                textPaint
            )
        }

        // === TOP-LEFT HANDMADE BADGE ===
        if (showHandmade) {
            val badgeText = "Handmade in Karnataka"
            val badgePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.parseColor("#FFD700")
                style = Paint.Style.FILL
            }
            val badgeTextPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.parseColor("#1B5E20")
                typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
                textSize = 13 * density
            }
            val textWidth = badgeTextPaint.measureText(badgeText)
            val badgeWidth = textWidth + badgePaddingH * 2
            val badgeHeight = (26 * density)
            val badgeLeft = paddingPx.toFloat()
            val badgeTop = paddingPx.toFloat()
            val badgeRect = RectF(badgeLeft, badgeTop, badgeLeft + badgeWidth, badgeTop + badgeHeight)
            canvas.drawRoundRect(badgeRect, cornerRadius, cornerRadius, badgePaint)
            canvas.drawText(
                badgeText,
                badgeLeft + badgePaddingH,
                badgeTop + badgeHeight * 0.7f,
                badgeTextPaint
            )
        }

        // === BOTTOM-RIGHT HERITAGE STAMP ===
        if (showHeritage) {
            val stampPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.parseColor("#CC1B5E20")
                style = Paint.Style.FILL
            }
            val stampBorderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.parseColor("#FFD700")
                style = Paint.Style.STROKE
                strokeWidth = 3 * density
            }
            val stampTextPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.parseColor("#FFD700")
                typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
                textSize = 10 * density
                textAlign = Paint.Align.CENTER
            }
            val stampSize = 60 * density
            val stampRight = result.width - paddingPx.toFloat()
            val stampBottom = bottomBarTop.toFloat() - paddingPx
            val stampLeft = stampRight - stampSize
            val stampTop = stampBottom - stampSize
            val stampRect = RectF(stampLeft, stampTop, stampRight, stampBottom)
            canvas.drawOval(stampRect, stampPaint)
            canvas.drawOval(stampRect, stampBorderPaint)
            val cx = stampLeft + stampSize / 2
            val cy = stampTop + stampSize / 2
            canvas.drawText("Heritage", cx, cy - 4 * density, stampTextPaint)
            canvas.drawText("Craft", cx, cy + 12 * density, stampTextPaint)
        }

        return result
    }
}
