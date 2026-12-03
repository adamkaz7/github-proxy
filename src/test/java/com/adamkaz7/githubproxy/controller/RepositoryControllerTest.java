package com.adamkaz7.githubproxy.controller;

import com.adamkaz7.githubproxy.dto.RepositoryDetailDto;
import com.adamkaz7.githubproxy.service.RepositoryService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.Instant;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(RepositoryController.class)
public class RepositoryControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @MockitoBean
    private RepositoryService repositoryService;

    @Test
    void getRepositoryDetails_RepositoryExists_ReturnsOk()  throws Exception {
        // given
        RepositoryDetailDto details = new RepositoryDetailDto(
                "adamkaz7/github-proxy",
                "Test repository",
                "https://github.com/adamkaz7/github-proxy.git",
                12,
                Instant.parse("2026-12-03T09:21:24Z")
        );
        when(repositoryService.getRepositoryDetails("adamkaz7", "github-proxy"))
                .thenReturn(details);
        // when & then
        mockMvc.perform(get("/repositories/{owner}/{repositoryName}", "adamkaz7", "github-proxy"))
                .andExpectAll(
                        status().isOk(),
                        jsonPath("$.fullName").value("adamkaz7/github-proxy"),
                        jsonPath("$.description").value("Test repository"),
                        jsonPath("$.cloneUrl").value("https://github.com/adamkaz7/github-proxy.git"),
                        jsonPath("$.stars").value(12),
                        jsonPath("$.createdAt").value("2026-12-03T09:21:24Z")
                );
    }
}
