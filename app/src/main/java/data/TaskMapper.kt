package com.example.myapplication.data

import com.example.myapplication.domain.TaskModel

fun TaskDto.toDomain(): TaskModel {
    return TaskModel(
        id = this.taskId,
        title = this.taskTitle,
        description = this.taskDetails
    )
}

