package co.adityarajput.notifilter.data.models

import kotlinx.serialization.json.Json
import kotlin.test.Test
import kotlin.test.assertEquals

class ActionListSerializerTest {
    @Test
    fun ActionListSerializer_roundtrip() {
        val actions = listOf(Action.ALERT(2.0), Action.TAP_BUTTON("Reply"), Action.DISMISS)

        assertEquals(
            actions,
            Json.decodeFromString(
                ActionListSerializer,
                Json.encodeToString(ActionListSerializer, actions),
            ),
        )
    }

    @Test
    fun ActionListSerializer_acceptsSingleAction() {
        // INFO: Older exports stored exactly one action object per filter
        val singleAction = Json.encodeToString(Action.serializer(), Action.ALERT(2.0))

        assertEquals(
            listOf(Action.ALERT(2.0)),
            Json.decodeFromString(ActionListSerializer, singleAction),
        )
    }
}
