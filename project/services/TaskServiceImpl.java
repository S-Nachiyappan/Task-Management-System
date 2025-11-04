package com.example.project.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.project.entities.Task;
import com.example.project.repositories.TaskRepository;
@Service
public class TaskServiceImpl implements TaskService {
	
	@Autowired
	private TaskRepository taskRepository;
	
	@Override
	public Iterable<Task> listAllTasks(){
		return taskRepository.findAll();
	}
	
	@Override
	public Task getTaskById(Integer id) {
		return taskRepository.findById(id).orElse(null);
	}
	
	@Override
	public Task saveTask(Task task) {
		return taskRepository.save(task);
	}
	
	@Override
	public void deleteTask(Integer id) {
		taskRepository.deleteById(id);
	}

}
