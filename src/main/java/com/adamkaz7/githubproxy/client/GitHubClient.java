package com.adamkaz7.githubproxy.client;

import com.adamkaz7.githubproxy.dto.GitHubRepositoryResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "github", url = "https://api.github.com")
public interface GitHubClient {
    @GetMapping("/repos/{owner}/{repo}")
    GitHubRepositoryResponse getRepository(
            @PathVariable String owner,
            @PathVariable String repo
    );
}
