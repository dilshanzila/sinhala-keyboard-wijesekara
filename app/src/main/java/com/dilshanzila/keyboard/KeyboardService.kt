package com.dilshanzila.keyboard

import android.inputmethodservice.InputMethodService
import android.view.View
import android.view.inputmethod.InputMethodManager

/**
 * Main IME service for the Sinhala Wijesekara keyboard
 */
class KeyboardService : InputMethodService() {

    private var keyboardView: SimpleKeyboardView? = null

    override fun onCreateInputView(): View {
        keyboardView = layoutInflater.inflate(R.layout.keyboard_view, null) as SimpleKeyboardView
        keyboardView?.setInputConnection(currentInputConnection)
        keyboardView?.onKeyClickListener = { key ->
            when (key.type) {
                Layouts.KeyType.SWITCH -> {
                    // Switch to next input method
                    val inputMethodManager = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
                    inputMethodManager.showInputMethodPicker()
                }
                else -> {
                    // Other key types are handled in SimpleKeyboardView
                }
            }
        }
        return keyboardView!!
    }

    override fun onStartInput(attribute: android.view.inputmethod.EditorInfo?, restarting: Boolean) {
        super.onStartInput(attribute, restarting)
        keyboardView?.setInputConnection(currentInputConnection)
    }

    override fun onStartInputView(info: android.view.inputmethod.EditorInfo?, restarting: Boolean) {
        super.onStartInputView(info, restarting)
        keyboardView?.setInputConnection(currentInputConnection)
    }

    override fun onFinishInputView(finishingInput: Boolean) {
        super.onFinishInputView(finishingInput)
        keyboardView?.setInputConnection(null)
    }

    override fun onEvaluateFullscreenMode(): Boolean {
        // Always disable fullscreen mode as specified
        return false
    }

    override fun onEvaluateInputViewShown(): Boolean {
        // Always show the input view
        return true
    }
}
