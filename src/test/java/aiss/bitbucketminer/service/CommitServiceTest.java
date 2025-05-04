package aiss.bitbucketminer.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import aiss.bitbucketminer.model.Commit;
import java.util.List;
import java.util.ArrayList;

@SpringBootTest
class CommitServiceTest {
    @Autowired
    CommitService commitService;

    @Value("${workspace_exp}")
    String workspace;
    @Value("${repo_exp}")
    String repo;
    @Value("${nCommits}")
    String nCommits;
    @Value("${maxPages}")
    String maxPages;

    @Test   
    @DisplayName("List of commits")
    void getCommits() {
        List<Commit> commits = new ArrayList<>();
        commits = commitService.getCommits(workspace, repo, nCommits, maxPages);
        assertNotNull(commits);
        System.out.println(commits);
    }

}

