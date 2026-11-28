package com.example.practice1.auth;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = "spring.kafka.listener.auto-startup=false")
@AutoConfigureMockMvc
@Testcontainers
class AuthSecurityTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:16-alpine");

    @Autowired MockMvc mvc;

    private String login(String user, String pass) throws Exception {
        String body = mvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"%s\",\"password\":\"%s\"}".formatted(user, pass)))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();
        return JsonPath.read(body, "$.token");
    }

    @Test void login_wrongPassword_401() throws Exception {
        mvc.perform(post("/api/auth/login").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"admin\",\"password\":\"wrong\"}"))
                .andExpect(status().isUnauthorized());
    }

    @Test void delete_noToken_401() throws Exception {
        mvc.perform(delete("/api/movie/1")).andExpect(status().isUnauthorized());
    }

    @Test void delete_asStudent_403() throws Exception {
        mvc.perform(delete("/api/movie/1")
                        .header("Authorization", "Bearer " + login("student", "student123")))
                .andExpect(status().isForbidden());
    }

    @Test void delete_asAdmin_204() throws Exception {
        // Fresh container + your seed migration => movie 1 exists
        mvc.perform(delete("/api/movie/1")
                        .header("Authorization", "Bearer " + login("admin", "admin123")))
                .andExpect(status().isNoContent());
    }

    @Test void list_asStudent_200() throws Exception {
        mvc.perform(get("/api/movie")
                        .header("Authorization", "Bearer " + login("student", "student123")))
                .andExpect(status().isOk());
    }
}