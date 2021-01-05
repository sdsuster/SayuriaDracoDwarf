package com.startdown.base.utils

import android.os.Environment
import java.io.File

object AppFile {
    private val pathToExternalStorage = Environment.getExternalStorageDirectory().toString()
    private val appDir = "SayuriaMilkyWay"

    fun getPath(): String? {
        return "$pathToExternalStorage/$appDir"
    }

    fun getDir(): File? {
        val appDirectory = File("$pathToExternalStorage/$appDir")
        if (!appDirectory.isDirectory || !appDirectory.exists()) //Checks if the directory exists
            appDirectory.mkdir()
        return appDirectory
    }
}