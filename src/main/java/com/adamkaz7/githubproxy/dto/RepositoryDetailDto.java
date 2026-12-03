package com.adamkaz7.githubproxy.dto;

import java.time.Instant;

public record RepositoryDetailDto(
        String fullName,
        String description,
        String cloneUrl,
        int stars,
        Instant createdAt
) {
}
