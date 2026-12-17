package com.example.tasktrackersystem.Controller;

import com.example.tasktrackersystem.Api.ApiResponse;
import com.example.tasktrackersystem.Model.Task;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/task")
public class TaskController {

    private final List<Task> tasks = new ArrayList<>();

    @PostMapping("/add")
    public ApiResponse addTask(@RequestBody Task task) {
        tasks.add(task);
        return new ApiResponse("Task added successfully");
    }

    @GetMapping("/get")
    public List<Task> getTasks() {
        return tasks;
    }

    @PutMapping("/update/{index}")
    public ApiResponse updateTask(@PathVariable int index, @RequestBody Task task) {
        tasks.set(index, task);
        return new ApiResponse("Task updated successfully");
    }

    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteTask(@PathVariable int index) {
        tasks.remove(index);
        return new ApiResponse("Task deleted successfully");
    }

    @PutMapping("/update-status/{index}/{status}")
    public ApiResponse updateTaskStatus(@PathVariable int index, @PathVariable boolean status) {
        Task task = tasks.get(index);
        task.setStatus(status);
        return new ApiResponse("Task status updated successfully");
    }

    @GetMapping("/get/{title}")
    public List<Task> getTasksByTitle(@PathVariable String title) {
        List<Task> list = new ArrayList<>();
        for (Task task : tasks) {
            if (task.getTitle().equalsIgnoreCase(title)) {
                list.add(task);
            }
        }
        return list;
    }
}