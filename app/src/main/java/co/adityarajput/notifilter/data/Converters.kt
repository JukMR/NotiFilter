package co.adityarajput.notifilter.data

import androidx.room.TypeConverter
import co.adityarajput.notifilter.data.models.Action
import co.adityarajput.notifilter.data.models.ActionListSerializer
import kotlinx.serialization.json.Json

class Converters {
    @TypeConverter
    fun fromActions(actions: List<Action>) = Json.encodeToString(ActionListSerializer, actions)

    @TypeConverter
    fun toActions(value: String): List<Action> =
        try {
            Json.decodeFromString(ActionListSerializer, value)
        } catch (_: Exception) {
            // INFO: Databases created before multiple actions support hold one action's
            // `toString()`, e.g. `DISMISS` or `ALERT(alertLifespan=2.0)`
            listOf(Action.fromString(value))
        }

    @TypeConverter
    fun fromDays(days: Set<Int>) = days.joinToString(",")

    @TypeConverter
    fun toDays(value: String) = value.split(",").map { it.toInt() }.toSet()
}
