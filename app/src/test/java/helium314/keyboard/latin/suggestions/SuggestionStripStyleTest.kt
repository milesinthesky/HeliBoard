// SPDX-License-Identifier: GPL-3.0-only
package helium314.keyboard.latin.suggestions

import android.graphics.Typeface
import android.text.Spanned
import android.text.style.StyleSpan
import helium314.keyboard.latin.InputStyle
import helium314.keyboard.latin.dictionary.Dictionary
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

@RunWith(RobolectricTestRunner::class)
class SuggestionStripStyleTest {
    private val dictionary = Dictionary.PhonyDictionary("test")

    private fun word(text: String, kind: Int) =
        SuggestedWordInfo(text, "", 0, kind, dictionary, 0, 0)

    private fun isBold(text: CharSequence?): Boolean {
        val spanned = text as? Spanned ?: return false
        return spanned.getSpans(0, spanned.length, StyleSpan::class.java).any {
            it.style == Typeface.BOLD
        }
    }

    @Test fun `center completion stays bold even without autocorrect`() {
        val typed = word("hel", SuggestedWordInfo.KIND_TYPED)
        val completion = word("hello", SuggestedWordInfo.KIND_COMPLETION)
        val words = SuggestedWords(listOf(typed, completion), null, typed, true,
            false, false, InputStyle.TYPING, 0)
        assertTrue(isBold(SuggestionStripLayoutHelper.getStyledSuggestedWord(words, 1, true, 0, false)))
        assertFalse(isBold(SuggestionStripLayoutHelper.getStyledSuggestedWord(words, 0, false, 0, false)))
        // The separate valid-typed-word preference still works when enabled.
        assertTrue(isBold(SuggestionStripLayoutHelper.getStyledSuggestedWord(words, 0, false, 4, true)))
        assertFalse(words.willAutoCorrect)
    }

    @Test fun `only the centered prediction is bold by default`() {
        val words = SuggestedWords(listOf(word("hello", SuggestedWordInfo.KIND_PREDICTION),
            word("world", SuggestedWordInfo.KIND_PREDICTION)), null, null, false,
            false, false, InputStyle.PREDICTION, 0)
        assertTrue(isBold(SuggestionStripLayoutHelper.getStyledSuggestedWord(words, 0, true, 0, false)))
        assertFalse(isBold(SuggestionStripLayoutHelper.getStyledSuggestedWord(words, 1, false, 0, false)))
    }
}
