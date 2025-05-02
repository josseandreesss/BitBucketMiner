package aiss.bitbucketminer.model.gitMiner;

import aiss.bitbucketminer.model.Comment;
import aiss.bitbucketminer.model.Issue;

import java.util.List;

public class ProjectGitMiner {

    private String id;
    private String name;
    private String web_url;
    private List<CommitGitMiner> commits;
    private List<IssueGitMiner> issues;

    public ProjectGitMiner() {
        this.id = null;
        this.name = null;
        this.web_url = null;
        this.commits = null;
        this.issues = null;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getWeb_url() {
        return web_url;
    }

    public void setWeb_url(String web_url) {
        this.web_url = web_url;
    }

    public List<CommitGitMiner> getCommits() {
        return commits;
    }

    public void setCommits(List<CommitGitMiner> commits) {
        this.commits = commits;
    }

    public List<IssueGitMiner> getIssues() {
        return issues;
    }

    public void setIssues(List<IssueGitMiner> issues) {
        this.issues = issues;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Issue.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("id");
        sb.append('=');
        sb.append(((this.id == null)?"<null>":this.id));
        sb.append(',');
        sb.append("name");
        sb.append('=');
        sb.append(((this.name == null)?"<null>":this.name));
        sb.append(',');
        sb.append("web_url");
        sb.append('=');
        sb.append(((this.web_url == null)?"<null>":this.web_url));
        sb.append(',');
        sb.append("commits");
        sb.append('=');
        sb.append(((this.commits == null)?"<null>":this.commits));
        sb.append(',');
        sb.append("issues");
        sb.append('=');
        sb.append(((this.issues == null)?"<null>":this.issues));
        sb.append(',');
        if (sb.charAt((sb.length()- 1)) == ',') {
            sb.setCharAt((sb.length()- 1), ']');
        } else {
            sb.append(']');
        }
        return sb.toString();
    }
}
