package com.example.taskapi.controller;

import com.example.taskapi.model.Task;
import com.example.taskapi.model.TaskStatus;

public record TaskResponse(Long id, String title, String description, TaskStatus status) {

	public static TaskResponse fromEntity(Task task) {
		return new TaskResponse(task.getId(), task.getTitle(), task.getDescription(), task.getStatus());
	}
}
