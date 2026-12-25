package com.example.myapplication.domain

interface TaskRepository {
    fun getTasks(): List<TaskModel>
}