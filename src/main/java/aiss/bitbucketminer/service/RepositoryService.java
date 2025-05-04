package aiss.bitbucketminer.service;

import aiss.bitbucketminer.model.Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class RepositoryService {

    @Autowired
    RestTemplate restTemplate;


    @Value("${baseUri}")
    String baseUri;

    public  Repository getRepository(String workspace, String repo) {
        String uri = baseUri + "/repositories" + "/" + workspace  + "/" + repo;  // URL de la API
        Repository repository = restTemplate.getForObject(uri, Repository.class);
        return repository;
    }
}
