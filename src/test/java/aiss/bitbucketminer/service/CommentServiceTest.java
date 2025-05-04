package aiss.bitbucketminer.service;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

import aiss.bitbucketminer.model.Comment;

@SpringBootTest
class CommentServiceTest {

    @Autowired
    CommentService commentService;

    @Value("${workspace_exp}")
    String workspace;
    @Value("${repo_exp}")
    String repo;

    @Test   
    @DisplayName("List of comments")
    void getComments() {
        List<Comment> comments = null;
        comments = commentService.getComments(workspace, repo, 87);
        assertNotNull(comments);
        System.out.println(comments);
    }

}

