package com.example.taskapi.controller;

import com.example.taskapi.model.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TaskRequest(
		@NotBlank(message = "Title is required") @Size(max = 200) String title,
		@Size(max = 2000) String description,
		TaskStatus status) {
}
