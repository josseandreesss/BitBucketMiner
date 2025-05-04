package aiss.bitbucketminer.controller;

import aiss.bitbucketminer.etl.Transformer;
import aiss.bitbucketminer.model.*;
import aiss.bitbucketminer.model.gitMiner.ProjectGitMiner;
import aiss.bitbucketminer.service.*;
import org.springframework.data.util.Pair;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/bitbucket")
public class ProjectController {
    @Autowired
    CommitService commitService;
    @Autowired
    CommentService commentService;
    @Autowired
    IssueService issueService;
    @Autowired
    RepositoryService repositoryService;

    @GetMapping("/{workspace}/{repo_slug}")
    public ProjectGitMiner getProject(@PathVariable String workspace, @PathVariable String repo_slug,  @RequestParam(defaultValue = "5") Integer nCommits, @RequestParam(defaultValue = "30") Integer nIssues, @RequestParam(defaultValue = "2") Integer maxPages) {
        ProjectGitMiner project=getProjectFromAPI(workspace,repo_slug, nCommits,nIssues,maxPages);
        return project;
    }

    @PostMapping("/{workspace}/{repo_slug}")
    @ResponseStatus(HttpStatus.CREATED)
    public ProjectGitMiner createProject(@PathVariable String workspace, @PathVariable String repo, @RequestParam(defaultValue = "2") Integer nCommits, @RequestParam(defaultValue = "20") Integer nIssues, @RequestParam(defaultValue = "2") Integer maxPages) {
        ProjectGitMiner  response =getProjectFromAPI(workspace,repo, nCommits,nIssues,maxPages);
        String url = "http://localhost:8080/gitminer/projects";
        RestTemplate restTemplate = new RestTemplate();
        ProjectGitMiner  savedProject = restTemplate.postForObject(url, response, ProjectGitMiner.class);

        return savedProject;
    }

    public ProjectGitMiner  getProjectFromAPI(String workspace, String repo, int nCommits, int nIssues, int maxPages) {
        Repository repository = repositoryService .getRepository(workspace,repo);
        List<Commit> commits = commitService.getCommits(workspace, repo);
        List<Issue> issues = issueService.getIssues(workspace, repo);
        Map<Issue,List<Pair<Comment, User>>> comentariosPorIssueConAutor=new HashMap<Issue,List<Pair<Comment,User>>>();
        Map<Issue,User> issueAutor=new HashMap<Issue,User>();
        Map<Issue,User> issueAsignee=new HashMap<Issue,User>();

        for(Issue issue:issues){
           
            List<Comment> comentarios = commentService.getComments(workspace,repo,issue.id);
            List<Pair<Comment,User>> comentariosConAutor=new ArrayList<Pair<Comment,User>>();
            if(!comentarios.isEmpty()){
                for(Comment comentario:comentarios){
                    User u= comentario.author;
                    Pair<Comment,User> pair =Pair.of(comentario,u);
                    comentariosConAutor.add(pair);
                }
            }
            comentariosPorIssueConAutor.put(issue,comentariosConAutor);

            
            User author= issue.author;
            issueAutor.put(issue,author);

            if(issue.assignee!=null){
                User asignee= issue.assignee;
                issueAsignee.put(issue,asignee);
            }
            else{
                issueAsignee.put(issue,null);
            }
        }
        return Transformer.toProject(repository,commits,issues,comentariosPorIssueConAutor,issueAutor,issueAsignee);
    }
}