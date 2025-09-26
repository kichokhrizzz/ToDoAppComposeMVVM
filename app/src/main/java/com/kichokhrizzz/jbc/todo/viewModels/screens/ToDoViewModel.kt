import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.kichokhrizzz.jbc.todo.ui.model.TaskModel

class ToDoViewModel : ViewModel() {

    // Estado privado (solo el ViewModel puede modificarlo)
    private val _tasks = MutableLiveData<List<TaskModel>>(emptyList())

    // Estado público (la UI lo observa)
    val tasks: LiveData<List<TaskModel>> = _tasks

    // Agregar tarea
    fun addTask(task: TaskModel) {
        val currentList = _tasks.value ?: emptyList()
        _tasks.value = currentList + task
    }

    // Eliminar tarea
    fun removeTask(task: TaskModel) {
        val currentList = _tasks.value ?: emptyList()
        _tasks.value = currentList - task
    }
}
