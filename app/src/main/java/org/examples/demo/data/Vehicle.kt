package org.examples.demo.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "vehicles")
data class Vehicle(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val vin : String,
    val make: String,  //oem
    val model: String,
    val year: Int
)