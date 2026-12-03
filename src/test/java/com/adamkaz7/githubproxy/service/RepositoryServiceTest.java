package com.adamkaz7.githubproxy.service;

import com.adamkaz7.githubproxy.client.GitHubClient;
import com.adamkaz7.githubproxy.dto.GitHubRepositoryResponse;
import com.adamkaz7.githubproxy.dto.RepositoryDetailDto;
import com.adamkaz7.githubproxy.mapper.RepositoryMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class RepositoryServiceTest {
    private static final String OWNER = "adamkaz7";
    private static final String REPOSITORY_NAME = "github-proxy";
    private GitHubClient gitHubClient;
    private RepositoryMapper repositoryMapper;
    private RepositoryService repositoryService;

    @BeforeEach
    void setUp() {
        gitHubClient = mock(GitHubClient.class);
        repositoryMapper = mock(RepositoryMapper.class);
        repositoryService = new RepositoryService(gitHubClient,  repositoryMapper);
    }

    @Test
    void getRepositoryDetails_RepositoryExists_ReturnsRepositoryDetailDto() {
        // given
        Instant createdAt = Instant.parse("2026-12-03T09:21:24Z");
        GitHubRepositoryResponse response = new GitHubRepositoryResponse(
                "adamkaz7/github-proxy",
                "Test repository",
                "https://github.com/adamkaz7/github-proxy.git",
                12,
                createdAt
        );
        RepositoryDetailDto expectedDto = new RepositoryDetailDto(
                "adamkaz7/github-proxy",
                "Test repository",
                "https://github.com/adamkaz7/github-proxy.git",
                12,
                createdAt
        );
        when(gitHubClient.getRepository(OWNER, REPOSITORY_NAME)).thenReturn(response);
        when(repositoryMapper.toDto(response)).thenReturn(expectedDto);
        // when
        RepositoryDetailDto result = repositoryService.getRepositoryDetails(OWNER, REPOSITORY_NAME);
        // then
        assertAll(
                () -> assertEquals(expectedDto, result),
                () -> verify(gitHubClient).getRepository(OWNER, REPOSITORY_NAME)
        );
    }
}
