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
        List<Commit> commits = commitService.getCommits("gentlero", "bitbucket-api");
        commits = commitService.getCommits("gentlero", "bitbucket-api");
        assertNotNull(commits);
        System.out.println(commits);
    }
    @Test
    @DisplayName("Create a commit")
    void createCommit() {
        Commit newCommit = new Commit();
        newCommit.setTitle("Commit de ejemplo");
        newCommit.setMessage("Descripcion del ejemplo");
        newCommit.setAuthored_date("2025-04-26T12:36:00");
        Commit createCommit = commitService.createCommit("gentlero", "bitbucket-api");
        assertNotNull(createCommit);
        assertEquals("Commit de ejemplo", newCommit.getTitle());
        assertEquals("Descripcion del ejemplo", newCommit.getMessage());
        System.out.println(createCommit);


}
}
