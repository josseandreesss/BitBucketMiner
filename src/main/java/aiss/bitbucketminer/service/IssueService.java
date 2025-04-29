package aiss.bitbucketminer.service;

import aiss.bitbucketminer.model.Issue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class IssueService {

    @Autowired
    RestTemplate restTemplate;

    @Value("${token}")
    String token;

    public List<Issue> getIssues(String workspace, String repo) {
        String uri = "https://api.bitbucket.org/2.0/repositories/" + workspace + "/" + repo + "/issues";
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + token);
        HttpEntity<Issue> req =  new HttpEntity<>(headers);
        ResponseEntity<Issue> response = restTemplate.exchange(uri, HttpMethod.GET, req, Issue.class);
        return List.of(response.getBody());
    }

    public Issue createIssue(Issue issue, String workspace, String repo) {
        String uri = "https://api.bitbucket.org/2.0/repositories/" + workspace + "/" + repo + "/issues";
        HttpEntity<Issue> request = new HttpEntity<>(issue);
        ResponseEntity<Issue> response = restTemplate.exchange(uri, HttpMethod.POST, request, Issue.class);
        issue = response.getBody();
        return issue;
    }
}
