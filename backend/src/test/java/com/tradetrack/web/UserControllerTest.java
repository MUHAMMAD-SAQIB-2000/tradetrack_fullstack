package com.tradetrack.web;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tradetrack.dto.UserCreateRequest;
import com.tradetrack.dto.UserResponse;
import com.tradetrack.exception.GlobalExceptionHandler;
import com.tradetrack.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserController.class)
@Import(GlobalExceptionHandler.class)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private UserService userService;

    @Test
    void create_returns201AndBody() throws Exception {
        UserCreateRequest req = new UserCreateRequest("alice@example.com", "Alice");
        UserResponse saved =
                new UserResponse(1L, "alice@example.com", "Alice", "2026-01-01T00:00:00Z");
        when(userService.create(any(UserCreateRequest.class))).thenReturn(saved);

        mockMvc.perform(
                        post("/api/users")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.email").value("alice@example.com"))
                .andExpect(jsonPath("$.fullName").value("Alice"));
    }

    @Test
    void list_returns200() throws Exception {
        when(userService.findAll())
                .thenReturn(List.of(new UserResponse(1L, "a@b.com", "A", "2026-01-01T00:00:00Z")));

        mockMvc.perform(get("/api/users")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").value(1));
    }
}
