package aiss.bitbucketminer.service;

import aiss.bitbucketminer.model.Issue;
import aiss.bitbucketminer.model.auxiliar.Values;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.List;

@Service
public class IssueService {

    @Autowired
    RestTemplate restTemplate;

    @Value("${baseUri}")
    String baseUri;

    public List<Issue> getIssues(String workspace, String repo, String nIssues, String maxPages) {
        String uri = baseUri + "/" + workspace + "/" + repo + "/issues?pagelen=" +nIssues + "&page=" + maxPages;
        ResponseEntity<Values> response = restTemplate.exchange(uri, HttpMethod.GET, null , Values.class);
        Values issues = response.getBody();
        return issues.getValues();
    }
}

