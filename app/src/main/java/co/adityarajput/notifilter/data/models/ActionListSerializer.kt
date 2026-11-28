package co.adityarajput.notifilter.data.models

import kotlinx.serialization.KSerializer
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.decodeFromJsonElement

/**
 * Serializes a list of actions as a JSON array.
 *
 * Also accepts a single action object, so that JSON exported by older versions
 * (which stored exactly one action per filter) can still be imported.
 */
object ActionListSerializer : KSerializer<List<Action>> {
    private val delegate = ListSerializer(Action.serializer())

    override val descriptor: SerialDescriptor = delegate.descriptor

    override fun serialize(encoder: Encoder, value: List<Action>) =
        delegate.serialize(encoder, value)

    override fun deserialize(decoder: Decoder): List<Action> {
        val element = JsonElement.serializer().deserialize(decoder)
        val array = element as? JsonArray ?: JsonArray(listOf(element))

        return Json.decodeFromJsonElement(delegate, array)
    }
}
