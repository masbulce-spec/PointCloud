package com.masbul.pointcloud

import android.content.Context
import java.io.File

class ProjectStore(private val context: Context) {

    private fun photosDir(project: String): File =
        File(context.getExternalFilesDir(null), "projects/$project/photos")
            .apply { mkdirs() }

    fun count(project: String): Int =
        photosDir(project).listFiles()?.size ?: 0

    fun nextPhotoFile(project: String): File {
        val n = count(project) + 1
        return File(photosDir(project), "IMG_%04d.jpg".format(n))
    }
}
