package taskflow.service;


import java.util.List;
import taskflow.model.Task;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import taskflow.repository.TaskRepository;
import java.util.Optional;

@Service
public class TaskService{
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository){
        this.taskRepository = taskRepository;
    }

    public List<Task> getAllTasks(){
        return taskRepository.findAll();
    }


    public Optional<Task> getTaskById(Long id){
       return taskRepository.findById(id);   
    }

    public Task createTask(Task task){
         Task savedTask = taskRepository.save(task);

        return savedTask;
    }

   public Optional<Task> updateTask(Long id, Task task) {

    Optional<Task> existingTask = taskRepository.findById(id);

    if (existingTask.isPresent()) {

        Task taskToUpdate = existingTask.get();

        taskToUpdate.setTitle(task.getTitle());
        taskToUpdate.setDescription(task.getDescription());
        taskToUpdate.setStatus(task.getStatus());

        Task savedTask = taskRepository.save(taskToUpdate);

        return Optional.of(savedTask);
    }

    return Optional.empty();
}

    public boolean  deleteTask(Long id){
        if (!taskRepository.existsById(id)) {
             return false;
        }

        taskRepository.deleteById(id);
        return true;
    }
    

}


    
