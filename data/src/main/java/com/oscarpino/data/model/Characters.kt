package com.oscarpino.data.model

data class Characters(
    val id: Int = -1,
    var name: String = "",
    var status: String = "",
    var species: String = "",
    var type: String = "",
    val gender: String = "",
    val image: String = "",
    val visible:Boolean = true
)