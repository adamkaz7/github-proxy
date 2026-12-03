package com.adamkaz7.githubproxy.service;

import com.adamkaz7.githubproxy.client.GitHubClient;
import com.adamkaz7.githubproxy.mapper.RepositoryMapper;
import com.adamkaz7.githubproxy.dto.GitHubRepositoryResponse;
import com.adamkaz7.githubproxy.dto.RepositoryDetailDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RepositoryService {
    private final GitHubClient gitHubClient;
    private final RepositoryMapper repositoryMapper;

    public RepositoryDetailDto getRepositoryDetails(String owner, String repositoryName) {
        GitHubRepositoryResponse response = gitHubClient.getRepository(owner, repositoryName);
        return repositoryMapper.toDto(response);
    }
}
