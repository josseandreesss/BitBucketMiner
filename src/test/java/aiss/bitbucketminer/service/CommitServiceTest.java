package aiss.bitbucketminer.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import aiss.bitbucketminer.model.Commit;
import java.util.List;

@SpringBootTest
class CommitServiceTest {
    @Autowired
    CommitService commitService;

    @Test   
    @DisplayName("List of commits")
    void getCommits() {
        List<Commit> commits = null;
        commits = commitService.getCommits("gentlero", "bitbucket-api");
        assertNotNull(commits);
        System.out.println(commits);
    }

}

