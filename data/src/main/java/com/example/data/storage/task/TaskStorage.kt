package com.example.data.storage.task

import com.example.data.storage.task.models.TaskCompletionStatus
import com.example.data.storage.task.models.TaskEntity
import com.example.data.storage.task.models.TaskName
import kotlinx.coroutines.flow.Flow

interface TaskStorage {
    // Почему я здесь не написал отдельные методы по типу getTodoTasks и getCompletedTasks и т. п.,
    // как в репозитории? Потому что в DAO такие же методы, как здесь, внизу. А storage не имеет
    // права заниматься логикой передачи данных в методы DAO по своему усмотрению. То есть, если бы
    // в storage был метод getCompletedTasks, то storage пришлось бы подключить логику, которую он
    // не должен знать, для того, чтобы понять, что в getCompletedTasks нужно вызвать
    // dao.getTasks(completed = true). Почему по слову Completed в названии своего метода storage
    // определил, что в dao.getTasks нужно передать completed = true, непонятно. Это все же логика
    // репозитория - определять, куда и в каком виде отправлять данные в storage, а из него уже
    // впоследствие в dao. storage и dao же являются лишь "тупыми" классами, в которые ты что-то
    // передаешь и они по этому чему-то что-то делают - извлекают, сохраняют, удаляют и т. п., - без
    // придумывания чего-либо, не связанного с этой логикой.

    fun getTasks(completed: Boolean): Flow<List<TaskEntity>>

    fun searchTasks(completed: Boolean, name: String): Flow<List<TaskEntity>>

    suspend fun insertTask(taskEntity: TaskEntity)

    suspend fun updateTaskCompletionStatus(taskCompletionStatus: TaskCompletionStatus)

    suspend fun updateTaskName(taskName: TaskName)

    suspend fun deleteTaskById(id: Int)

    suspend fun deleteTasks(completed: Boolean)
}