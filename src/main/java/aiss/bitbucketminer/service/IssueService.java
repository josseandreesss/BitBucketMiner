package aiss.bitbucketminer.service;

import aiss.bitbucketminer.model.Issue;
import aiss.bitbucketminer.model.auxiliar.Values;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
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
        ResponseEntity<Values<Issue>> response = restTemplate.exchange(uri, HttpMethod.GET, null ,  new ParameterizedTypeReference<Values<Issue>>() {}); //como values es de tipo genérico el parameterized indica el tipo al que debe convertir la respuesta
        Values<Issue> issues = response.getBody();
        return issues != null ? issues.getValues() : List.of();
    }
}

