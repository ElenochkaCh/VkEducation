package com.example.myapplication.data

import com.example.myapplication.domain.TaskModel
import com.example.myapplication.domain.TaskRepository

class TaskRepositoryImpl : TaskRepository {

    private val hardcodedTasksDto = listOf(
        TaskDto(1, "Создать слои Clean Architecture", "data, domain, presentation"),
        TaskDto(2, "Реализовать DTO и Mapper", "Преобразовать DTO в Domain model"),
        TaskDto(3, "Сделать Pull Request", "Отправить решение в репозиторий")
    )


    override fun getTasks(): List<TaskModel> {
        return hardcodedTasksDto.map { it.toDomain() }
    }
}