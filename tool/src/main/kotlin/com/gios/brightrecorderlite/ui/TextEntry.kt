package com.gios.brightrecorderlite.ui

import com.thelightphone.sdk.SimpleLightScreen
import com.thelightphone.sdk.textentry.LightTextEditResult
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

/**
 * One line of text from Light's keyboard: the system keyboard where LightOS has one, the
 * SDK's built-in one otherwise. [onText] gets what was submitted; backing out calls nothing.
 *
 * The SDK can hand the result over while its own keyboard screen is still on top, where a
 * navigateTo or goBack would be taken by that screen's closing. So the result is acted on
 * one turn of the main loop later, once that screen is gone.
 */
fun SimpleLightScreen<*>.editLine(
    title: String,
    initial: String,
    submitLabel: String = "SAVE",
    onText: (String) -> Unit,
) = editText(title = title, text = initial, singleLine = true, submitLabel = submitLabel) { result ->
    if (result is LightTextEditResult.Submitted) afterKeyboard { onText(result.text) }
}

/** Runs [block] on the next turn of the main loop. */
private fun afterKeyboard(block: () -> Unit) {
    CoroutineScope(Dispatchers.Main).launch { block() }
}
