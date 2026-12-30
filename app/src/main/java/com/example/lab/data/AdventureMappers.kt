package com.example.lab.data

import com.example.lab.data.local.AdventureEntity
import com.example.lab.model.Adventure

fun AdventureEntity.toAdventure(): Adventure {
    return Adventure(
        id = id,
        title = title,
        description = description,
        date = date,
        location = location,
        distance = distance,
        steps = steps,
        duration = duration,
        elevation = elevation,
        photoUri = photoUri
    )
}

fun Adventure.toEntity(): AdventureEntity {
    return AdventureEntity(
        id = id,
        title = title,
        description = description,
        date = date,
        location = location,
        distance = distance,
        steps = steps,
        duration = duration,
        elevation = elevation,
        photoUri = photoUri
    )
}