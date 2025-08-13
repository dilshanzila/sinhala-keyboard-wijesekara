package com.dilshanzila.keyboard

import android.content.Context
import android.graphics.Canvas
import android.graphics.RectF
import android.util.AttributeSet
import android.util.TypedValue
import android.view.MotionEvent
import android.view.View
import android.view.inputmethod.InputConnection

/**
 * Custom view that displays and handles touch events for the Sinhala keyboard
 */
class SimpleKeyboardView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private val renderer = KeyboardRenderer(context)
    private var inputConnection: InputConnection? = null

    // State
    private var isShifted = false
    private var pressedKey: Layouts.Key? = null
    private var pressedKeyBounds: RectF? = null

    // Layout
    private val keyHeight = dpToPx(48f)
    private val keyboardPadding = dpToPx(8f)
    private var keyBoundsByRow = mutableListOf<List<RectF>>()
    private var keysByRow = Layouts.allRows

    // Callback
    var onKeyClickListener: ((Layouts.Key) -> Unit)? = null

    init {
        setWillNotDraw(false)
    }

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        val width = MeasureSpec.getSize(widthMeasureSpec)
        val height = (keyHeight * keysByRow.size + keyboardPadding * 2).toInt()
        setMeasuredDimension(width, height)

        // Calculate key bounds
        calculateKeyBounds(width.toFloat())
    }

    private fun calculateKeyBounds(availableWidth: Float) {
        keyBoundsByRow.clear()
        val usableWidth = availableWidth - keyboardPadding * 2

        for (i in keysByRow.indices) {
            val rowY = keyboardPadding + i * keyHeight
            val bounds = renderer.calculateKeyBounds(
                keysByRow[i],
                usableWidth,
                rowY,
                keyHeight
            )
            keyBoundsByRow.add(bounds)
        }
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        // Draw background
        renderer.drawBackground(canvas, width, height)

        // Draw all keys
        for (rowIndex in keysByRow.indices) {
            val rowKeys = keysByRow[rowIndex]
            val rowBounds = keyBoundsByRow.getOrNull(rowIndex) ?: continue

            for (keyIndex in rowKeys.indices) {
                val key = rowKeys[keyIndex]
                val bounds = rowBounds.getOrNull(keyIndex) ?: continue
                val isPressed = key == pressedKey

                renderer.drawKey(canvas, key, bounds, isPressed, isShifted)
            }
        }
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        when (event.action) {
            MotionEvent.ACTION_DOWN, MotionEvent.ACTION_MOVE -> {
                val key = findKeyAt(event.x, event.y)
                if (key != pressedKey) {
                    pressedKey = key
                    invalidate()
                }
                return true
            }

            MotionEvent.ACTION_UP -> {
                pressedKey?.let { key ->
                    handleKeyClick(key)
                }
                pressedKey = null
                invalidate()
                return true
            }

            MotionEvent.ACTION_CANCEL -> {
                pressedKey = null
                invalidate()
                return true
            }
        }
        return super.onTouchEvent(event)
    }

    private fun findKeyAt(x: Float, y: Float): Layouts.Key? {
        for (rowIndex in keyBoundsByRow.indices) {
            val rowBounds = keyBoundsByRow[rowIndex]
            val rowKeys = keysByRow[rowIndex]

            for (keyIndex in rowBounds.indices) {
                val bounds = rowBounds[keyIndex]
                if (bounds.contains(x, y)) {
                    return rowKeys.getOrNull(keyIndex)
                }
            }
        }
        return null
    }

    private fun handleKeyClick(key: Layouts.Key) {
        when (key.type) {
            Layouts.KeyType.CHAR -> {
                val text = Layouts.getKeyOutput(key, isShifted)
                inputConnection?.commitText(text, 1)

                // Reset shift after typing a character (single-tap shift behavior)
                if (isShifted) {
                    isShifted = false
                    invalidate()
                }
            }

            Layouts.KeyType.BACKSPACE -> {
                inputConnection?.deleteSurroundingText(1, 0)
            }

            Layouts.KeyType.ENTER -> {
                inputConnection?.sendKeyEvent(
                    android.view.KeyEvent(
                        android.view.KeyEvent.ACTION_DOWN,
                        android.view.KeyEvent.KEYCODE_ENTER
                    )
                )
                inputConnection?.sendKeyEvent(
                    android.view.KeyEvent(
                        android.view.KeyEvent.ACTION_UP,
                        android.view.KeyEvent.KEYCODE_ENTER
                    )
                )
            }

            Layouts.KeyType.SHIFT -> {
                isShifted = !isShifted
                invalidate()
            }

            Layouts.KeyType.SPACE -> {
                inputConnection?.commitText(" ", 1)
            }

            Layouts.KeyType.SWITCH -> {
                // Notify the IME service to switch input methods
                onKeyClickListener?.invoke(key)
            }

            Layouts.KeyType.PERIOD -> {
                inputConnection?.commitText(".", 1)
            }
        }
    }

    fun setInputConnection(ic: InputConnection?) {
        inputConnection = ic
    }

    private fun dpToPx(dp: Float): Float {
        return TypedValue.applyDimension(
            TypedValue.COMPLEX_UNIT_DIP,
            dp,
            context.resources.displayMetrics
        )
    }
}
