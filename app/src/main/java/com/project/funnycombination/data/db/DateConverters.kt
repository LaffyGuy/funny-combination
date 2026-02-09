package com.project.funnycombination.data.db

import androidx.room.TypeConverter
import java.time.LocalDate


class DateConverters {

    @TypeConverter
    fun fromLocaleDate(date: LocalDate?): String? {
        return date?.toString()
    }

    @TypeConverter
    fun toLocalDate(date: String?): LocalDate? {
        return date?.let { LocalDate.parse(it) }
    }

}

