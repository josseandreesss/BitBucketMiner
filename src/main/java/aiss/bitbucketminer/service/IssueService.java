package aiss.bitbucketminer.service;

import aiss.bitbucketminer.model.Issue;
import aiss.bitbucketminer.model.auxiliar.Value;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.List;

@Service
public class IssueService {

    @Autowired
    RestTemplate restTemplate;

    public List<Issue> getIssues(String workspace, String repo) {
        String uri = "https://api.bitbucket.org/2.0/repositories/" + workspace + "/" + repo + "/issues";
        ResponseEntity<Value> response = restTemplate.exchange(uri, HttpMethod.GET, null , Value.class);
        Value issuesList = response.getBody();
        return issuesList.getValues();
    }
}

