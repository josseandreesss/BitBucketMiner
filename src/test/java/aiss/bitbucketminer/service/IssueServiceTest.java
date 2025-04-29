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
}