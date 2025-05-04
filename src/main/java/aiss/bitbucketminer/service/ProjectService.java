package aiss.bitbucketminer.service;

import aiss.bitbucketminer.model.Project;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Service
public class ProjectService {

    @Autowired
    RestTemplate restTemplate;


    @Value("${baseUri}")
    String baseUri;

    public Project getProject(String workspace, String key) {
        String uri = baseUri + "/workspaces" + "/" + workspace + "/projects" + "/" + key;  // URL de la API
        Project project = restTemplate.getForObject(uri, Project.class);
        return project;
    }

}
