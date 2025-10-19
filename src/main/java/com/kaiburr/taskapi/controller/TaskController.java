package com.kaiburr.taskapi.controller;

import com.kaiburr.taskapi.model.Task;
import com.kaiburr.taskapi.model.TaskExecution;
import com.kaiburr.taskapi.repository.TaskRepository;
import com.kaiburr.taskapi.util.CommandValidator;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskRepository repo;

    public TaskController(TaskRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Task> getAll() {
        return repo.findAll();
    }

    @GetMapping("/search")
    public List<Task> search(@RequestParam String name) {
        return repo.findByNameContainingIgnoreCase(name);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getById(@PathVariable String id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping
    public ResponseEntity<?> createOrUpdate(@RequestBody Task task) {
        // Validate basic command if present
        if (task.getCommand() != null && !CommandValidator.isValid(task.getCommand())) {
            return ResponseEntity.badRequest().body("Invalid command: " + CommandValidator.rejectionReason(task.getCommand()));
        }
        Task saved = repo.save(task);
        return ResponseEntity.ok(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/ping")
    public String ping() {
        return "pong";
    }

    /**
     * Create a TaskExecution record for the task.
     * NOTE: This implementation only records an execution (Pending). Actual execution will be performed
     * by Task 2 (Kubernetes). When the execution completes, you can update the TaskExecution entry
     * with output/endTime/status using a separate endpoint or by the service that runs the pod.
     */
    @PutMapping("/{id}/executions")
    public ResponseEntity<?> createExecution(@PathVariable String id, @RequestBody(required = false) TaskExecution execBody) {
        Optional<Task> opt = repo.findById(id);
        if (opt.isEmpty()) return ResponseEntity.notFound().build();
        Task task = opt.get();

        // prefer command from body if provided, else use task.command
        String commandToValidate = (execBody != null && execBody.getOutput() != null && !execBody.getOutput().trim().isEmpty())
        ? execBody.getOutput().trim()
        : task.getCommand();

        String command = commandToValidate;


        if (command == null || command.trim().isEmpty()) {
            return ResponseEntity.badRequest().body("No command available for execution");
        }
        if (!CommandValidator.isValid(command)) {
            return ResponseEntity.badRequest().body("Invalid command: " + CommandValidator.rejectionReason(command));
        }

        TaskExecution te = new TaskExecution();
        te.setId(UUID.randomUUID().toString());
        te.setStartTime(Instant.now().toString());
        te.setEndTime(null);
        te.setStatus("Pending");
        te.setOutput("Execution recorded. Kubernetes integration pending (Task 2).");

        task.getTaskExecutions().add(te);
        repo.save(task);

        return ResponseEntity.status(201).body(te);
    }
}
