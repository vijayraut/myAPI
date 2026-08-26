package com.example.taskapi.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.example.taskapi.controller.TaskRequest;
import com.example.taskapi.exception.TaskNotFoundException;
import com.example.taskapi.model.Task;
import com.example.taskapi.model.TaskStatus;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Transactional
class TaskServiceTest {

	@Autowired
	private TaskService taskService;

	@Test
	void createsAndFindsTask() {
		Task created = taskService.create(new TaskRequest("Write tests", "Cover the service layer", null));

		assertThat(created.getId()).isNotNull();
		assertThat(created.getStatus()).isEqualTo(TaskStatus.PENDING);

		Task found = taskService.findById(created.getId());
		assertThat(found.getTitle()).isEqualTo("Write tests");
	}

	@Test
	void updatesTask() {
		Task created = taskService.create(new TaskRequest("Old title", "desc", null));

		Task updated = taskService.update(created.getId(),
				new TaskRequest("New title", "new desc", TaskStatus.DONE));

		assertThat(updated.getTitle()).isEqualTo("New title");
		assertThat(updated.getStatus()).isEqualTo(TaskStatus.DONE);
	}

	@Test
	void deletesTask() {
		Task created = taskService.create(new TaskRequest("Temp", null, null));

		taskService.delete(created.getId());

		assertThatThrownBy(() -> taskService.findById(created.getId()))
				.isInstanceOf(TaskNotFoundException.class);
	}

	@Test
	void throwsWhenTaskMissing() {
		assertThatThrownBy(() -> taskService.findById(9999L))
				.isInstanceOf(TaskNotFoundException.class);
	}
}
