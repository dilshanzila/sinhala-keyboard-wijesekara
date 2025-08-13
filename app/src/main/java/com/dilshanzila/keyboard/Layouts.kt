package com.dilshanzila.keyboard

/**
 * Sinhala Wijesekara keyboard layout definitions
 */
object Layouts {

    enum class KeyType {
        CHAR,       // Regular character key
        BACKSPACE,  // Backspace key
        ENTER,      // Enter key
        SHIFT,      // Shift key
        SPACE,      // Space key
        SWITCH,     // Language/IME switch key
        PERIOD      // Period key
    }

    data class Key(
        val type: KeyType,
        val normal: String = "",
        val shifted: String = "",
        val code: Int = 0,
        val width: Float = 1.0f // Relative width (1.0 = normal key width)
    )

    // Number row (top row)
    val numberRow = listOf(
        Key(KeyType.CHAR, "1", "1"),
        Key(KeyType.CHAR, "2", "2"),
        Key(KeyType.CHAR, "3", "3"),
        Key(KeyType.CHAR, "4", "4"),
        Key(KeyType.CHAR, "5", "5"),
        Key(KeyType.CHAR, "6", "6"),
        Key(KeyType.CHAR, "7", "7"),
        Key(KeyType.CHAR, "8", "8"),
        Key(KeyType.CHAR, "9", "9"),
        Key(KeyType.CHAR, "0", "0")
    )

    // First row - Sinhala characters
    val firstRow = listOf(
        Key(KeyType.CHAR, "ු", "ූ"),       // u, uu
        Key(KeyType.CHAR, "ට", "ඨ"),       // ta, tha
        Key(KeyType.CHAR, "එ", "ඒ"),       // e, ee
        Key(KeyType.CHAR, "ර", "ඍ"),       // ra, ru
        Key(KeyType.CHAR, "ත", "ථ"),       // ta, tha
        Key(KeyType.CHAR, "ය", "ඤ"),       // ya, nya
        Key(KeyType.CHAR, "ෙ", "ේ"),       // e, ee
        Key(KeyType.CHAR, "ි", "ී"),       // i, ii
        Key(KeyType.CHAR, "ො", "ෝ"),       // o, oo
        Key(KeyType.CHAR, "ප", "ඵ")        // pa, pha
    )

    // Second row - Sinhala characters
    val secondRow = listOf(
        Key(KeyType.CHAR, "ා", "ැ"),       // aa, ae
        Key(KeyType.CHAR, "ස", "ශ"),       // sa, sha
        Key(KeyType.CHAR, "ද", "ධ"),       // da, dha
        Key(KeyType.CHAR, "ෆ", "ඝ"),       // fa, gha
        Key(KeyType.CHAR, "ග", "ඝ"),       // ga, gha
        Key(KeyType.CHAR, "හ", "ඥ"),       // ha, jnya
        Key(KeyType.CHAR, "ජ", "ඣ"),       // ja, jha
        Key(KeyType.CHAR, "ක", "ඛ"),       // ka, kha
        Key(KeyType.CHAR, "ල", "ළ")        // la, lla
    )

    // Third row - Sinhala characters with wider shift key
    val thirdRow = listOf(
        Key(KeyType.SHIFT, "", "", width = 1.5f),
        Key(KeyType.CHAR, "්", "ං"),       // halant, anusvara
        Key(KeyType.CHAR, "ච", "ඡ"),       // ca, cha
        Key(KeyType.CHAR, "ව", "ළ"),       // va, lla
        Key(KeyType.CHAR, "බ", "භ"),       // ba, bha
        Key(KeyType.CHAR, "න", "ණ"),       // na, nna
        Key(KeyType.CHAR, "ම", "ඹ"),       // ma, mba
        Key(KeyType.CHAR, "්‍ර", "ර්"),      // ra-pilla, ra-kaaranwa
        Key(KeyType.BACKSPACE, "", "", width = 1.5f)
    )

    // Fourth row - Bottom row with space and special keys
    val fourthRow = listOf(
        Key(KeyType.SWITCH, "", "", width = 1.0f),
        Key(KeyType.CHAR, ".", "."),
        Key(KeyType.SPACE, "", "", width = 5.0f),
        Key(KeyType.CHAR, "්‍ය", "්‍ය"),     // ya-pilla
        Key(KeyType.ENTER, "", "", width = 2.0f)
    )

    val allRows = listOf(numberRow, firstRow, secondRow, thirdRow, fourthRow)

    /**
     * Get the character to output for a key based on shift state
     */
    fun getKeyOutput(key: Key, isShifted: Boolean): String {
        return if (isShifted && key.shifted.isNotEmpty()) {
            key.shifted
        } else {
            key.normal
        }
    }

    /**
     * Get display text for special keys
     */
    fun getKeyDisplayText(key: Key): String {
        return when (key.type) {
            KeyType.BACKSPACE -> "⌫"
            KeyType.ENTER -> "↵"
            KeyType.SHIFT -> "⇧"
            KeyType.SPACE -> ""
            KeyType.SWITCH -> "🌐"
            KeyType.PERIOD -> "."
            KeyType.CHAR -> key.normal
        }
    }
}
