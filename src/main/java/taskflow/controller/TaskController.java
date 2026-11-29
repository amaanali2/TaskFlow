
package taskflow.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import taskflow.service.TaskService;
import taskflow.model.Task;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    // Constructor Injection
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // GET: Retrieve all tasks
    @GetMapping
    public List<Task> getAllTasks() {
        return taskService.getAllTasks();
    }

    // GET: Retrieve a task by ID
    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long id) {

        Optional<Task> task = taskService.getTaskById(id);

        if (task.isPresent()) {
            return ResponseEntity.ok(task.get());
        }

        return ResponseEntity.notFound().build();
    }

    // POST: Create a new task
    @PostMapping
    public Task createTask(@RequestBody Task task) {

        Task savedTask = taskService.createTask(task);

        return savedTask;
    }

    // PUT: Update an existing task
    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(
            @PathVariable Long id,
            @RequestBody Task task) {

        Optional<Task> updatedTask = taskService.updateTask(id,task);

        if (updatedTask.isPresent()) {
           return ResponseEntity.ok(updatedTask.get());
        }

        return ResponseEntity.notFound().build();
    }

    // DELETE: Delete a task by ID
  @DeleteMapping("/{id}")
public ResponseEntity<Void> deleteTask(@PathVariable Long id) {

    if (!taskService.deleteTask(id)) {
        return ResponseEntity.notFound().build();
    }

    return ResponseEntity.noContent().build();
}
}







// @RestController
// @RequestMapping("/tasks")
// public class TaskController {

//     private final TaskRepository taskRepository;

//     public TaskController(TaskRepository taskRepository) {
//         this.taskRepository = taskRepository;
//     }

//     public TaskController() {
//         tasks.add(new Task(1L, "Learn Spring Boot",
//                 "Understand REST APIs", "Todo"));

//         tasks.add(new Task(2L, "Build TaskFlow",
//                 "Create the backend", "IN_PROGRESS"));
//     }

//     @GetMapping
//     public List<Task> getAllTasks() {
//         return tasks;
//     }
//     @PostMapping
//     public Task createTask(@RequestBody Task task){
//         tasks.add(task);
//         return task;
//     }
//     @GetMapping("/{id}")
// public ResponseEntity<Task> getTaskById(@PathVariable Long id) {

//     Optional<Task> task = taskRepository.findById(id);

//     if (task.isPresent()) {
//         return ResponseEntity.ok(task.get());
//     }

//     return ResponseEntity.notFound().build();
// }
//     @GetMapping("/{id}") 
// public ResponseEntity<Task> getTaskById(@PathVariable Long id) {

//     for (Task task : tasks) {

//         if (task.getId().equals(id)) {
//             return ResponseEntity.ok(task);
//         }
//     }

// //     return ResponseEntity.notFound().build();
// // }
// @PutMapping("/{id}")
// public ResponseEntity<Task> updateTask(@PathVariable Long id,@RequestBody Task updatedTask) {
// for (Task task : tasks) {

//     if (task.getId().equals(id)) {

//         task.setTitle(updatedTask.getTitle());
//             task.setDescription(updatedTask.getDescription());
//             task.setStatus(updatedTask.getStatus());

//         return ResponseEntity.ok(task);
//     }
// }

// return ResponseEntity.notFound().build();
// }
// @DeleteMapping("/{id}")
// public ResponseEntity<Void> deleteTaskById(@PathVariable Long id) {

//     for (Task task : tasks) {

//         if (task.getId().equals(id)) {
//             tasks.remove(task);
//             return ResponseEntity.noContent().build();
//         }
//     }

//     return ResponseEntity.notFound().build();
// }

// }
