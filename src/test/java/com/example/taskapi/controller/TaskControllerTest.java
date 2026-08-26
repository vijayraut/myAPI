package com.example.taskapi.controller;

import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class TaskControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	@Test
	void createThenFetchTask() throws Exception {
		TaskRequest request = new TaskRequest("Buy milk", "2%", null);

		String response = mockMvc.perform(post("/api/tasks")
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(request)))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.title", is("Buy milk")))
				.andExpect(jsonPath("$.status", is("PENDING")))
				.andReturn().getResponse().getContentAsString();

		TaskResponse created = objectMapper.readValue(response, TaskResponse.class);

		mockMvc.perform(get("/api/tasks/" + created.id()))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.title", is("Buy milk")));
	}

	@Test
	void rejectsBlankTitle() throws Exception {
		TaskRequest request = new TaskRequest("", null, null);

		mockMvc.perform(post("/api/tasks")
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(request)))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.fieldErrors.title").exists());
	}

	@Test
	void returns404ForMissingTask() throws Exception {
		mockMvc.perform(get("/api/tasks/987654"))
				.andExpect(status().isNotFound());
	}

	@Test
	void deletesTask() throws Exception {
		TaskRequest request = new TaskRequest("Throwaway", null, null);
		String response = mockMvc.perform(post("/api/tasks")
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(request)))
				.andReturn().getResponse().getContentAsString();
		TaskResponse created = objectMapper.readValue(response, TaskResponse.class);

		mockMvc.perform(delete("/api/tasks/" + created.id()))
				.andExpect(status().isNoContent());

		mockMvc.perform(get("/api/tasks/" + created.id()))
				.andExpect(status().isNotFound());
	}
}
