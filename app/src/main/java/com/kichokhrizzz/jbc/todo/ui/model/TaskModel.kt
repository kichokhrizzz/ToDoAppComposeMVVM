package com.kichokhrizzz.jbc.todo.ui.model

import java.util.UUID

data class TaskModel(
    val id: UUID = UUID.randomUUID(),
    var taskName: String,
    var taskDescription: String,
    var completed: Boolean = false
)
