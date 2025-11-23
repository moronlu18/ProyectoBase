package app.infrastructure.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "person")
data class AccountEntity(
    @PrimaryKey val id: String,
    val name: String,
    val email: String
)