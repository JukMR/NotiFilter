package co.adityarajput.notifilter.data

import co.adityarajput.notifilter.data.models.Action
import kotlin.test.Test
import kotlin.test.assertEquals

class ConvertersTest {
    @Test
    fun Converters_Actions_roundtrip() {
        Converters().run {
            Action.entries.forEach {
                assertEquals(listOf(it), toActions(fromActions(listOf(it))))
            }

            val actions = listOf(Action.ALERT(2.0), Action.DISMISS_STALE(15.0), Action.DISMISS)
            assertEquals(actions, toActions(fromActions(actions)))
        }
    }

    @Test
    fun Converters_Actions_legacySingleAction() {
        Converters().run {
            assertEquals(listOf(Action.DISMISS), toActions("DISMISS"))
            assertEquals(
                listOf(Action.ALERT(2.0)),
                toActions("ALERT(alertLifespan=2.0)"),
            )
        }
    }

    @Test
    fun Converters_Days_roundtrip() {
        Converters().run {
            listOf(
                setOf(1, 2), setOf(2, 1),
                setOf(2, 4, 6), setOf(2, 3, 5),
                setOf(0, 1, 2, 3, 4, 5, 6),
            ).forEach {
                assertEquals(it, toDays(fromDays(it)))
            }
        }
    }
}
