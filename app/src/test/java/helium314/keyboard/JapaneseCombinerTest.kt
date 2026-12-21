// SPDX-License-Identifier: GPL-3.0-only
package helium314.keyboard

import helium314.keyboard.event.Event
import helium314.keyboard.event.KanaCombiner
import helium314.keyboard.event.FlickDakutenCombiner
import helium314.keyboard.keyboard.internal.keyboard_parser.floris.KeyCode
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(RobolectricTestRunner::class)
class JapaneseCombinerTest {
    private fun key(code: Int) = Event.createSoftwareKeypressEvent(code, 0, 0, 0, false)

    @Test fun romajiExamples() {
        for ((input, expected) in mapOf("konnichiha" to "こんにちは", "nihon" to "にほん", "gakkou" to "がっこう", "kan'i" to "かんい", "ko-hi-" to "こーひー")) {
            val combiner = KanaCombiner()
            input.forEach { combiner.processEvent(arrayListOf(), key(it.code)) }
            assertEquals(expected, combiner.combiningStateFeedback.toString(), input)
        }
    }

    @Test fun flickDakutenAndDelete() {
        val combiner = FlickDakutenCombiner()
        combiner.processEvent(arrayListOf(), key('は'.code))
        combiner.processEvent(arrayListOf(), key(FlickDakutenCombiner.DAKUTEN_TOGGLE_CODEPOINT))
        assertEquals("ば", combiner.combiningStateFeedback.toString())
        combiner.processEvent(arrayListOf(), key(FlickDakutenCombiner.DAKUTEN_TOGGLE_CODEPOINT))
        assertEquals("ぱ", combiner.combiningStateFeedback.toString())
        combiner.processEvent(arrayListOf(), key(KeyCode.DELETE))
        assertEquals("", combiner.combiningStateFeedback.toString())
    }
}
