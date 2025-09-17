import androidx.room.TypeConverter

class IntListConverter {
    @TypeConverter
    fun fromList(values: List<Int>): String {
        return values.joinToString(",")
    }

    @TypeConverter
    fun toList(data: String): List<Int> {
        return if (data.isEmpty()) emptyList() else data.split(",").map { it.toInt() }
    }
}
