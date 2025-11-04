package com.example.project.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.project.entities.Task;
import com.example.project.services.TaskService;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
	
	@Autowired
	private TaskService taskService;
	
	@PostMapping
	public Task Create(@RequestBody Task task) {
		return taskService.saveTask(task);
	}
	
	@GetMapping
	public Iterable<Task> listAll(){
		return taskService.listAllTasks();
	}
	
	@GetMapping("/{id}")
	public Task getTask(@PathVariable Integer id) {
		return taskService.getTaskById(id);
	}
	
	@PutMapping("/{id}")
	public Task updateTask(@PathVariable Integer id,@RequestBody Task task) {
		task.setId(id);
		return taskService.saveTask(task);
	}
	
	@DeleteMapping("/{id}")
	public String delete(@PathVariable Integer id) {
		taskService.deleteTask(id);
		return "Task deleted with id"+id;
	}
	

}
