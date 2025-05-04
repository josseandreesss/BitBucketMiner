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
        ProjectGitMiner project = getProjectFromAPI(workspace,repo_slug, nCommits,nIssues,maxPages);
        return project;
    }

    @PostMapping("/{workspace}/{repo_slug}")
    @ResponseStatus(HttpStatus.CREATED)
    public ProjectGitMiner createProject(@PathVariable String workspace, @PathVariable String repo, @RequestParam(defaultValue = "2") Integer nCommits, @RequestParam(defaultValue = "20") Integer nIssues, @RequestParam(defaultValue = "2") Integer maxPages) {
        ProjectGitMiner  response = getProjectFromAPI(workspace,repo, nCommits,nIssues,maxPages);
        String url = "http://localhost:8080/gitminer/projects";
        RestTemplate restTemplate = new RestTemplate();
        ProjectGitMiner project = restTemplate.postForObject(url, response, ProjectGitMiner.class);
        return project;
    }

    public ProjectGitMiner  getProjectFromAPI(String workspace, String repo, int nCommits, int nIssues, int maxPages) {
        Repository repository = repositoryService .getRepository(workspace,repo);
        List<Commit> commits = commitService.getCommits(workspace, repo);
        List<Issue> issues = issueService.getIssues(workspace, repo);
        Map<Issue,List<Pair<Comment, User>>> commentsIssueAuthor=new HashMap<Issue,List<Pair<Comment,User>>>();
        Map<Issue,User> issueAutor=new HashMap<Issue,User>();
        Map<Issue,User> issueAsignee=new HashMap<Issue,User>();

        for(Issue issue:issues){
           
            List<Comment> comments = commentService.getComments(workspace,repo,issue.id);
            List<Pair<Comment,User>> commentAuthor = new ArrayList<Pair<Comment,User>>();
            if(!comments.isEmpty()){
                for(Comment comment:comments){
                    User user= comment.user;
                    Pair<Comment,User> pair =Pair.of(comment, user);
                    commentAuthor.add(pair);
                }
            }
            commentsIssueAuthor.put(issue, commentAuthor);

            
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
        return Transformer.toProject(repository,commits,issues,commentsIssueAuthor,issueAutor,issueAsignee);
    }
}