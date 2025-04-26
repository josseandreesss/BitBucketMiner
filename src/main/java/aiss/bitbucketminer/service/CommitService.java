package aiss.bitbucketminer.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;

import aiss.bitbucketminer.model.Commit;

@Service
public class CommitService {

    @Autowired
    RestTemplate restTemplate;

    public List<Commit> getCommits(String workspace, String repoSlug) {
        String uri = "https://api.bitbucket.org/2.0/repositories/{workspace}/{repo_slug}/commits";
        ResponseEntity<Commit[]> response = restTemplate.exchange(uri, HttpMethod.GET, null, Commit[].class, workspace, repoSlug);
        return List.of(response.getBody());
    }

    public Commit createCommit(String workspace, String repoSlug){
        Commit commit = null;
        String uri = "https://api.bitbucket.org/2.0/repositories/{workspace}/{repo_slug}/commits";
        HttpEntity<Commit> request = new HttpEntity<>(commit);
        ResponseEntity<Commit> response = restTemplate.exchange(uri, HttpMethod.POST, request, Commit.class, workspace, repoSlug);
        commit = response.getBody();
        return commit;
    }
}
