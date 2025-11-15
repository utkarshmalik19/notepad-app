package com.utkarsh.notepad.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.utkarsh.notepad.model.Todo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class TodoViewModel : ViewModel() {

    private val _todos = MutableStateFlow<List<Todo>>(emptyList())
    val todos: StateFlow<List<Todo>> = _todos

    private var nextId = 1L


    fun addTodo(title: String, description: String, highPriority: Boolean) {
        if (title.isBlank()) return
        viewModelScope.launch {
            val new = Todo(
                id = nextId++,
                title = title.trim(),
                description = description.trim(),
                highPriority = highPriority
            )
            _todos.value = listOf(new) + _todos.value // newest first
        }
    }

    fun deleteTodo(id: Long) {
        viewModelScope.launch {
            _todos.value = _todos.value.filterNot { it.id == id }
        }
    }

    fun toggleDone(id: Long) {
        viewModelScope.launch {
            _todos.value = _todos.value.map {
                if (it.id == id) it.copy(isDone = !it.isDone) else it
            }
        }
    }
}