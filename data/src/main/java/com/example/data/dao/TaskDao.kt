package com.example.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.data.storage.task.models.TaskCompletionStatus
import com.example.data.storage.task.models.TaskEntity
import com.example.data.storage.task.models.TaskName
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {
    // Почему я здесь не написал отдельные методы по типу getTodoTasks и getCompletedTasks и т. п.,
    // как в репозитории? Потому что мне пришлось бы писать:
    //
    // @Query("SELECT * FROM tasks WHERE completed LIKE 1")
    // fun getCompletedTasks(): Flow<List<TaskEntity>>
    //
    // Но откуда DAO знать, что слово Completed в названии метода означает, что нам нужно искать
    // таски по completed, равному 1? DAO здесь уже подключает логику, которую он не должен знать,
    // так как от него требуется только получать и сохранять данные по параметрам, передаваемым в
    // метод (ну, и по ключевым словам в самом имени метода по типу get, insert, update, delete, но
    // здесь стоит заметить, что по общепринятым словам, а не как в этом случае - completed, откуда
    // DAO знает, что методу с таким словом в имени нужно получить таски по completed, равному 1?

    // Я не помечаю функции, возвращающие Flow, модификатором suspend, т. к. Room так и так будет
    // выполнять все операции на Flow в каком-то своем отдельном потоке выполнения (вроде IO), а
    // для того, чтобы получить сам Flow, нам корутина не нужна.

    @Query("SELECT * FROM tasks WHERE completed = :completed")
    fun getTasks(completed: Boolean): Flow<List<TaskEntity>>

    @Query("SELECT * FROM tasks WHERE completed = :completed AND name LIKE '%' || :name || '%'")
    fun searchTasks(completed: Boolean, name: String): Flow<List<TaskEntity>>

    @Insert
    suspend fun insertTask(taskEntity: TaskEntity)

    @Update(entity = TaskEntity::class)
    suspend fun updateTaskCompletionStatus(taskCompletionStatus: TaskCompletionStatus)

    @Update(entity = TaskEntity::class)
    suspend fun updateTaskName(taskName: TaskName)

    @Query("DELETE FROM tasks WHERE id = :id")
    suspend fun deleteTaskById(id: Int)

    @Query("DELETE from tasks WHERE completed = :completed")
    suspend fun deleteTasks(completed: Boolean)
}