package com.startdown.base.utils

import java.text.SimpleDateFormat
import java.util.*

object DateUtils {
    val formatter = SimpleDateFormat("dd MMM yyyy")
    val dateTimeFormatter = SimpleDateFormat("dd MMM yyyy, hh:MM")
    fun toDate(date: Date) = formatter.format(date)
    fun toDateTime(date: Date) = dateTimeFormatter.format(date)
}