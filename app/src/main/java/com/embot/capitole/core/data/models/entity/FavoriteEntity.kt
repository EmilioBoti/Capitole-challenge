package com.embot.capitole.core.data.models.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorites")
data class FavoriteEntity(
    @PrimaryKey
    @ColumnInfo("id") val id: Int,
    @ColumnInfo("title") val title: String,
    @ColumnInfo("price") val price: Double,
    @ColumnInfo("description") val description: String = "",
    @ColumnInfo("category") val category: String,
    @ColumnInfo("image") val image: String? = null,
    @ColumnInfo("rate") val rate: Double = 0.0,
    @ColumnInfo("count") val count: Int = 0
)
