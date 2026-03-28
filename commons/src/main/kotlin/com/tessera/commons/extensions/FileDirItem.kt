package com.tessera.commons.extensions

import android.content.Context
import com.tessera.commons.models.FileDirItem

fun FileDirItem.isRecycleBinPath(context: Context): Boolean {
    return path.startsWith(context.recycleBinPath)
}
