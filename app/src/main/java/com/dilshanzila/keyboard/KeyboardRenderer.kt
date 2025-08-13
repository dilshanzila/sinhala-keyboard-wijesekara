package com.dilshanzila.keyboard

import android.content.Context
import android.graphics.*
import android.util.TypedValue

/**
 * Helper class to render keyboard keys
 */
class KeyboardRenderer(private val context: Context) {

    private val keyPaint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val borderPaint = Paint(Paint.ANTI_ALIAS_FLAG)

    // Colors
    private var keyBackgroundColor: Int = 0
    private var keyBackgroundPressedColor: Int = 0
    private var keyTextColor: Int = 0
    private var specialKeyBackgroundColor: Int = 0
    private var specialKeyTextColor: Int = 0
    private var keyboardBackgroundColor: Int = 0

    // Dimensions
    private val keyCornerRadius = dpToPx(4f)
    private val keyMargin = dpToPx(2f)
    private val textSize = dpToPx(16f)
    private val specialTextSize = dpToPx(14f)

    init {
        updateColors()
        setupPaints()
    }

    private fun updateColors() {
        val typedArray = context.obtainStyledAttributes(intArrayOf(
            R.attr.keyboardBackground,
            R.attr.keyBackground,
            R.attr.keyBackgroundPressed,
            R.attr.keyTextColor,
            R.attr.specialKeyBackground,
            R.attr.specialKeyTextColor
        ))

        keyboardBackgroundColor = typedArray.getColor(0, 0xFFF5F5F5.toInt())
        keyBackgroundColor = typedArray.getColor(1, 0xFFFFFFFF.toInt())
        keyBackgroundPressedColor = typedArray.getColor(2, 0xFFE0E0E0.toInt())
        keyTextColor = typedArray.getColor(3, 0xFF212121.toInt())
        specialKeyBackgroundColor = typedArray.getColor(4, 0xFFE8E8E8.toInt())
        specialKeyTextColor = typedArray.getColor(5, 0xFF424242.toInt())

        typedArray.recycle()
    }

    private fun setupPaints() {
        textPaint.textAlign = Paint.Align.CENTER
        textPaint.textSize = textSize
        textPaint.typeface = Typeface.DEFAULT

        borderPaint.style = Paint.Style.STROKE
        borderPaint.strokeWidth = 1f
        borderPaint.color = 0x20000000
    }

    /**
     * Draw the keyboard background
     */
    fun drawBackground(canvas: Canvas, width: Int, height: Int) {
        keyPaint.color = keyboardBackgroundColor
        canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), keyPaint)
    }

    /**
     * Draw a single key
     */
    fun drawKey(
        canvas: Canvas,
        key: Layouts.Key,
        rect: RectF,
        isPressed: Boolean,
        isShifted: Boolean
    ) {
        // Determine key background color
        val backgroundColor = when {
            isPressed -> keyBackgroundPressedColor
            isSpecialKey(key) -> specialKeyBackgroundColor
            else -> keyBackgroundColor
        }

        // Draw key background
        keyPaint.color = backgroundColor
        canvas.drawRoundRect(rect, keyCornerRadius, keyCornerRadius, keyPaint)

        // Draw key border
        canvas.drawRoundRect(rect, keyCornerRadius, keyCornerRadius, borderPaint)

        // Draw key text
        val text = getDisplayText(key, isShifted)
        if (text.isNotEmpty()) {
            val textColor = if (isSpecialKey(key)) specialKeyTextColor else keyTextColor
            textPaint.color = textColor
            textPaint.textSize = if (isSpecialKey(key)) specialTextSize else textSize

            val centerX = rect.centerX()
            val centerY = rect.centerY() - (textPaint.descent() + textPaint.ascent()) / 2

            canvas.drawText(text, centerX, centerY, textPaint)
        }
    }

    private fun isSpecialKey(key: Layouts.Key): Boolean {
        return key.type != Layouts.KeyType.CHAR
    }

    private fun getDisplayText(key: Layouts.Key, isShifted: Boolean): String {
        return when (key.type) {
            Layouts.KeyType.CHAR -> {
                if (isShifted && key.shifted.isNotEmpty()) key.shifted else key.normal
            }
            Layouts.KeyType.SPACE -> ""
            else -> Layouts.getKeyDisplayText(key)
        }
    }

    /**
     * Calculate key bounds for a row
     */
    fun calculateKeyBounds(
        rowKeys: List<Layouts.Key>,
        availableWidth: Float,
        rowY: Float,
        keyHeight: Float
    ): List<RectF> {
        val totalWeight = rowKeys.sumOf { it.width.toDouble() }.toFloat()
        val keyWidth = (availableWidth - keyMargin * 2 * rowKeys.size) / totalWeight

        val bounds = mutableListOf<RectF>()
        var currentX = keyMargin

        for (key in rowKeys) {
            val actualKeyWidth = keyWidth * key.width
            val rect = RectF(
                currentX,
                rowY + keyMargin,
                currentX + actualKeyWidth,
                rowY + keyHeight - keyMargin
            )
            bounds.add(rect)
            currentX += actualKeyWidth + keyMargin * 2
        }

        return bounds
    }

    private fun dpToPx(dp: Float): Float {
        return TypedValue.applyDimension(
            TypedValue.COMPLEX_UNIT_DIP,
            dp,
            context.resources.displayMetrics
        )
    }
}
