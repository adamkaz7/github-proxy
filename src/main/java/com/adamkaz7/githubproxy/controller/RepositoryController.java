package com.adamkaz7.githubproxy.controller;

import com.adamkaz7.githubproxy.dto.RepositoryDetailDto;
import com.adamkaz7.githubproxy.service.RepositoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/repositories")
@RequiredArgsConstructor
public class RepositoryController {
    private final RepositoryService repositoryService;

    @GetMapping("/{owner}/{repositoryName}")
    public RepositoryDetailDto getRepositoryDetails(@PathVariable String owner, @PathVariable String repositoryName) {
        return repositoryService.getRepositoryDetails(owner, repositoryName);
    }
}
