package com.utkarsh.notepad.model

data class Todo(
    val id: Long,
    val title: String,
    val description: String = "",
    val highPriority: Boolean = false,
    val isDone: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)