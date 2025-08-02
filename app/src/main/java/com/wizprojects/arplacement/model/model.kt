package com.wizprojects.arplacement.model

import java.io.Serializable

data class Drill(
    val name: String,
    val description: String,
    val imageResId: Int,
    val tips: String
) : Serializable
