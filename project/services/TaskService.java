package com.example.project.services;

import com.example.project.entities.Task;

public interface TaskService {
	
	Iterable<Task> listAllTasks();
	Task getTaskById(Integer id);
	Task saveTask(Task task);
	void deleteTask(Integer id);

}
