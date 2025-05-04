package aiss.bitbucketminer.service;

import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import aiss.bitbucketminer.model.Comment;
@Service
public class CommentService {

    @Autowired
    RestTemplate restTemplate;

    public List<Comment> getComments(String workspace, String repo, Integer issueId) {
        String uri = "https://api.bitbucket.org/2.0/repositories/" + workspace + "/" + repo + "/issues" + "/" + issueId + "/comments";
        ResponseEntity<Comment> response = restTemplate.exchange(uri, HttpMethod.GET, null, Comment.class);
        return Objects.requireNonNull(response.getBody()).getValues();
    }


}
