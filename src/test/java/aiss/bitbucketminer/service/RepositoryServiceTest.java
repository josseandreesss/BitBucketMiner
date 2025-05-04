package aiss.bitbucketminer.service;

import aiss.bitbucketminer.model.Repository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class RepositoryServiceTest {
    @Autowired
    RepositoryService repositoryService;
    @Test
    @DisplayName("List of projects")
    void getRepository() {
        Repository project = repositoryService.getRepository("gentlero", "bitbucket-api");
        assertNotNull(project);
        System.out.println(project);
    }
}