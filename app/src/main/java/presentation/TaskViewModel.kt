package com.example.myapplication.presentation

import androidx.lifecycle.ViewModel
import com.example.myapplication.data.TaskRepositoryImpl
import com.example.myapplication.domain.TaskModel
import com.example.myapplication.domain.TaskRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class TaskViewModel(
    private val repository: TaskRepository = TaskRepositoryImpl()
) : ViewModel() {

    private val _tasks = MutableStateFlow<List<TaskModel>>(emptyList())
    val tasks: StateFlow<List<TaskModel>> = _tasks

    init {
        loadTasks()
    }

    private fun loadTasks() {
        _tasks.value = repository.getTasks()
    }
}