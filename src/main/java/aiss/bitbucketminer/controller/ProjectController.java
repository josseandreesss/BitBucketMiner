package aiss.bitbucketminer.controller;

import aiss.bitbucketminer.etl.Transformer;
import aiss.bitbucketminer.model.*;
import aiss.bitbucketminer.model.gitMiner.ProjectGitMiner;
import aiss.bitbucketminer.service.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.util.Pair;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpServerErrorException;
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

    @Value("${nCommits}")
    private String nCommits;
    @Value("${nIssues}")
    private String nIssues;
    @Value("${maxPages}")
    private String maxPages;
    @GetMapping("/{workspace}/{repo}")
    public ProjectGitMiner getProject(@PathVariable String workspace, @PathVariable String repo,  @RequestParam(required = false)  String nCommits, @RequestParam(required = false)  String nIssues, @RequestParam(required = false)  String maxPages) {
        if (nCommits == null) {
            nCommits = this.nCommits;
        }
        if (nIssues == null) {
            nIssues = this.nIssues;
        }
        if (maxPages == null) {
            maxPages = this.maxPages;
        }
        ProjectGitMiner project = getProjectFromAPI(workspace,repo, nCommits,nIssues,maxPages);
        return project;
    }

    @PostMapping("/{workspace}/{repo}")
    @ResponseStatus(HttpStatus.CREATED)
    public ProjectGitMiner createProject(@PathVariable String workspace, @PathVariable String repo, @RequestParam(required = false) String nCommits, @RequestParam(required = false) String nIssues, @RequestParam(required = false) String maxPages) {
        if (nCommits == null) {
            nCommits = this.nCommits;
        }
        if (nIssues == null) {
            nIssues = this.nIssues;
        }
        if (maxPages == null) {
            maxPages = this.maxPages;
        }
        ProjectGitMiner response = getProjectFromAPI(workspace, repo, nCommits, nIssues, maxPages);
        String url = "http://localhost:8080/gitminer/projects";
        RestTemplate restTemplate = new RestTemplate();
        ProjectGitMiner project = restTemplate.postForObject(url, response, ProjectGitMiner.class);
        return project;
    }

    public ProjectGitMiner  getProjectFromAPI(String workspace, String repo, String nCommits, String nIssues, String maxPages) {
        Repository repository = repositoryService .getRepository(workspace,repo);
        List<Commit> commits = commitService.getCommits(workspace, repo, nCommits, maxPages);
        List<Issue> issues = issueService.getIssues(workspace, repo, nIssues, maxPages);
        Map<Issue,List<Pair<Comment, User>>> commentsIssueAuthor=new HashMap<Issue,List<Pair<Comment,User>>>();
        Map<Issue,User> issueAuthor=new HashMap<Issue,User>();
        Map<Issue,User> issueAssignee=new HashMap<Issue,User>();

        for(Issue issue:issues){
           
            List<Comment> comments = commentService.getComments(workspace,repo,issue.id);
            List<Pair<Comment,User>> commentAuthor = new ArrayList<Pair<Comment,User>>();
            if(!comments.isEmpty()){
                for (Comment comment : comments) {
                    if (comment.content.getRaw() == null) continue;
                    User user = comment.user;
                    Pair<Comment, User> pair = Pair.of(comment, user);
                    commentAuthor.add(pair);
                }

            }
            commentsIssueAuthor.put(issue, commentAuthor);

            
            User author= issue.author;
            issueAuthor.put(issue,author);

            if(issue.assignee!=null){
                User asignee= issue.assignee;
                issueAssignee.put(issue,asignee);
            }
            else{
                issueAssignee.put(issue,null);
            }
        }
        return Transformer.toProject(repository,commits,issues,commentsIssueAuthor,issueAuthor,issueAssignee);
    }
}