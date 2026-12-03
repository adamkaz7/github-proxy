package com.adamkaz7.githubproxy.mapper;

import com.adamkaz7.githubproxy.dto.GitHubRepositoryResponse;
import com.adamkaz7.githubproxy.dto.RepositoryDetailDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RepositoryMapper {
    @Mapping(source = "stargazersCount", target = "stars")
    RepositoryDetailDto toDto(GitHubRepositoryResponse response);
}
