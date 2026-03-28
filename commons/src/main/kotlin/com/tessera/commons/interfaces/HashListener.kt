package com.tessera.commons.interfaces

interface HashListener {
    fun receivedHash(hash: String, type: Int)
}
