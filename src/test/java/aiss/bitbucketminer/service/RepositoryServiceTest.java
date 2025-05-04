package aiss.bitbucketminer.service;

import aiss.bitbucketminer.model.Repository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class RepositoryServiceTest {
    @Autowired
    RepositoryService repositoryService;

    @Value("${workspace_exp}")
    String workspace;
    @Value("${repo_exp}")
    String repo;

    @Test
    @DisplayName("List of projects")
    void getRepository() {
        Repository project = repositoryService.getRepository(workspace, repo);
        assertNotNull(project);
        System.out.println(project);
    }
}