package com.oscarpino.common

fun String.replaceZero(): String {
    for (i in this.indices) {
        if (this[i] != '0') {
            return this.substring(i)
        }
    }
    return ""
}