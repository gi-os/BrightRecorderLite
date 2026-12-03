package com.gios.brightrecorderlite.ui

import com.thelightphone.sdk.SimpleLightScreen
import com.thelightphone.sdk.textentry.LightTextEditResult

/**
 * One line of text from Light's keyboard: the system keyboard where LightOS has one, the
 * SDK's built-in one otherwise. [onText] gets what was submitted; backing out calls nothing.
 */
fun SimpleLightScreen<*>.editLine(
    title: String,
    initial: String,
    submitLabel: String = "SAVE",
    onText: (String) -> Unit,
) = editText(title = title, text = initial, singleLine = true, submitLabel = submitLabel) { result ->
    if (result is LightTextEditResult.Submitted) onText(result.text)
}
