package aiss.bitbucketminer.service;

import aiss.bitbucketminer.model.Issue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class IssueServiceTest {

    @Autowired
    IssueService issueService;

    @Value("${workspace_exp}")
    String workspace;
    @Value("${repo_exp}")
    String repo;
    @Value("${nIssues}")
    String nIssues;
    @Value("${maxPages}")
    String maxPages;

    @Test
    @DisplayName("List of issues")
    void getIssues() {
        List<Issue> issues = null;
        issues = issueService.getIssues(workspace, repo, nIssues, maxPages);
        assertNotNull(issues);
        System.out.println(issues);
    }
}