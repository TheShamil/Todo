package com.example.data.repository.task.mapper

import com.example.data.storage.task.models.TaskCompletionStatus
import com.example.data.storage.task.models.TaskEntity
import com.example.data.storage.task.models.TaskName
import com.example.domain.models.task.AddTaskParam
import com.example.domain.models.task.Task
import com.example.domain.models.task.UpdateTaskCompletionStatusParam
import com.example.domain.models.task.UpdateTaskNameParam

fun TaskEntity.toTask() = Task(id = id, name = name, completed = completed)

fun AddTaskParam.toTaskEntity() = TaskEntity(name = name, completed = false)

fun UpdateTaskCompletionStatusParam.toTaskCompletionStatus() =
    TaskCompletionStatus(id = id, completed = completed)

fun UpdateTaskNameParam.toTaskName() = TaskName(id = id, name = name)