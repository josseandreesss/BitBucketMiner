package aiss.bitbucketminer.service;

import aiss.bitbucketminer.model.Issue;
import aiss.bitbucketminer.model.Project;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ProjectServiceTest {
    @Autowired
    ProjectService projectService;
    @Test
    @DisplayName("List of projects")
    void getProject() {
        Project project = projectService.getProject("gentlero", "OSS");
        assertNotNull(project);
        System.out.println(project);
    }
}