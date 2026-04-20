package at.winter.safescribe.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "notes")
data class Note(
    val title: String = "New Note",
    val unixTimestamp: Long = Date().time,
    val content: String = "",
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0
) {
    fun toFirebaseObject(): HashMap<String, Any>{
        return hashMapOf(
            "id" to id,
            "title" to title,
            "unixTimestamp" to unixTimestamp,
            "content" to content
        )
    }
}