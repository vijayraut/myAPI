package com.example.taskapi.service;

import com.example.taskapi.controller.TaskRequest;
import com.example.taskapi.exception.TaskNotFoundException;
import com.example.taskapi.model.Task;
import com.example.taskapi.repository.TaskRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class TaskService {

	private final TaskRepository taskRepository;

	public TaskService(TaskRepository taskRepository) {
		this.taskRepository = taskRepository;
	}

	@Transactional(readOnly = true)
	public List<Task> findAll() {
		return taskRepository.findAll();
	}

	@Transactional(readOnly = true)
	public Task findById(Long id) {
		return taskRepository.findById(id)
				.orElseThrow(() -> new TaskNotFoundException(id));
	}

	public Task create(TaskRequest request) {
		Task task = new Task(request.title(), request.description(), request.status());
		return taskRepository.save(task);
	}

	public Task update(Long id, TaskRequest request) {
		Task task = findById(id);
		task.setTitle(request.title());
		task.setDescription(request.description());
		if (request.status() != null) {
			task.setStatus(request.status());
		}
		return taskRepository.save(task);
	}

	public void delete(Long id) {
		Task task = findById(id);
		taskRepository.delete(task);
	}
}
