package aiss.bitbucketminer.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;

import aiss.bitbucketminer.model.Commit;

@Service
public class CommitService {

    @Autowired
    RestTemplate restTemplate;

    @Value("${baseUri}")
    String baseUri;

    public List<Commit> getCommits(String workspace, String repo, String nCommits, String maxPage) {
        String uri = baseUri + "/" + workspace + "/"+ repo + "/commits?pagelen=" + nCommits + "&page=" + maxPage;
        ResponseEntity<Commit> response = restTemplate.exchange(uri, HttpMethod.GET, null, Commit.class);
        Commit commits = response.getBody();
        return commits.getValues();
    }
}