package aiss.bitbucketminer.service;

import java.util.List;
import java.util.Objects;

import aiss.bitbucketminer.model.Commit;
import aiss.bitbucketminer.model.auxiliar.Values;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import aiss.bitbucketminer.model.Comment;
@Service
public class CommentService {

    @Autowired
    RestTemplate restTemplate;

    @Value("${baseUri}")
    String baseUri;

    public List<Comment> getComments(String workspace, String repo, Integer issueId) {
        String uri = baseUri + "/" + workspace + "/" + repo + "/issues" + "/" + issueId + "/comments";
        ResponseEntity<Values<Comment>> response = restTemplate.exchange(uri, HttpMethod.GET, null, new ParameterizedTypeReference<Values<Comment>>() {});
        Values<Comment> comments = response.getBody();
        return comments != null ? comments.getValues() : List.of();
    }


}
