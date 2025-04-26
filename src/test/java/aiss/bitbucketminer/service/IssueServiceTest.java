package aiss.bitbucketminer.service;

import aiss.bitbucketminer.model.Issue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.graphql.tester.AutoConfigureGraphQlTester;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class IssueServiceTest {

    @Autowired
    IssueService issueService;

    @Test
    @DisplayName("List of issues")
    void getIssues() {
        List<Issue> issues = null;
        issues = issueService.getIssues("gentlero", "bitbucket-api");
        assertNotNull(issues);
        System.out.println(issues);
    }

    @Test
    @DisplayName("Create an issue")
    void createIssue() {
        Issue newIssue = new Issue();
        newIssue.setTitle("Issue de ejemplo");
        newIssue.setDescription("Descripcion del ejemplo");
        newIssue.setCreatedAt("2025-04-26T12:36:00");
        Issue createIssue = issueService.createIssue(newIssue, "gentlero", "bitbucket-api");
        assertNotNull(createIssue);
        assertEquals("Issue de ejemplo", newIssue.getTitle());
        assertEquals("Descripcion del ejemplo", newIssue.getDescription());
        System.out.println(createIssue);
    }
}