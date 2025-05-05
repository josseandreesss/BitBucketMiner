package aiss.bitbucketminer.etl;

import aiss.bitbucketminer.model.*;
import aiss.bitbucketminer.model.gitMiner.*;
import org.springframework.data.util.Pair;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Transformer {
    public static ProjectGitMiner toProject(
            Repository repo,
            List<Commit> commits,
            List<Issue> issues,
            Map<Issue, List<Pair<Comment, User>>> issueComments,
            Map<Issue, User> authorIssue,
            Map<Issue, User> issueAssignee) {

        ProjectGitMiner projectGitMiner = new ProjectGitMiner();

        projectGitMiner.setId(repo.getid());
        projectGitMiner.setName(repo.getName());
        projectGitMiner.setWeb_url(repo.getLinks().getHtml().getHref());

        List<CommitGitMiner> commitList = new ArrayList<>();

        for (Commit commit : commits) {
            CommitGitMiner newCommit = new CommitGitMiner();
            newCommit.setId(commit.id);

            if (commit.message != null && !commit.message.isEmpty()) {
                String[] parts = commit.message.split("\n", 2); // titulo /n/n message /n message...
                String title = parts[0];
                String message = parts[1].replace("\n", "");
                newCommit.setTitle(title);
                newCommit.setMessage(message);
            } else {
                newCommit.setTitle("");
                newCommit.setMessage("");
            }

            newCommit.setAuthor_name(commit.author.getAuthorName());
            newCommit.setAuthor_email(commit.author.getAuthorEmail());
            newCommit.setAuthored_date(commit.authored_date);
            newCommit.setWeb_url(commit.links.getHtml().getHref());

            commitList.add(newCommit);
        }
        projectGitMiner.setCommits(commitList);

        List<IssueGitMiner> issueList = new ArrayList<>();

        for (Issue issue : issues) {
            IssueGitMiner newIssue = new IssueGitMiner();
            newIssue.setId(issue.id.toString());
            newIssue.setTitle(issue.title);
            String description = issue.description.getRaw().replace("\r", "").replace("\n", "");
            newIssue.setDescription(description);
            newIssue.setState(issue.state);
            newIssue.setCreated_at(issue.createdAt);
            newIssue.setUpdated_at(issue.updatedAt);
            if ( issue.state.equals("closed")) {
                newIssue.setClosed_at(issue.updatedAt);
            } else {
                newIssue.setClosed_at(null);
            }
            List<String> labels = new ArrayList<>();
            if (issue.label != null) labels.add(issue.label);

            newIssue.setLabels(labels);
            newIssue.setVotes(issue.votes);

            User author = authorIssue.get(issue);

            if (author != null) {
                UserGitMiner newAuthor = new UserGitMiner();
                newAuthor.setId(author.id);
                newAuthor.setUsername(author.username);
                newAuthor.setName(author.name);
                newAuthor.setAvatar_url(author.links.getAvatar().getHref());
                newAuthor.setWeb_url(author.links.getHtml().getHref());

                newIssue.setAuthor(newAuthor);
            }
            User assignee = issueAssignee.get(issue);
            if (assignee != null) {
                UserGitMiner newAssignee = new UserGitMiner();
                newAssignee.setId(assignee.id);
                newAssignee.setUsername(assignee.username);
                newAssignee.setName(assignee.name);
                newAssignee.setAvatar_url(assignee.links.getAvatar().getHref());
                newAssignee.setWeb_url(assignee.links.getHtml().getHref());

                newIssue.setAssignee(newAssignee);
            }

            List<CommentGitMiner> commentList = new ArrayList<>();
            List<Pair<Comment, User>> comments = issueComments.get(issue);

            if (comments != null) {
                for (Pair<Comment, User> comentarioPair : comments) {
                    Comment commentBit = comentarioPair.getFirst();
                    User authorCommentBit = comentarioPair.getSecond();

                    CommentGitMiner newComment = new CommentGitMiner();

                    newComment.setId(commentBit.id.toString());
                    String body = commentBit.content.getRaw() != null ? commentBit.content.getRaw().replace("\n", "") : null;
                    newComment.setBody(body);
                    newComment.setCreated_at(commentBit.createdAt);
                    newComment.setUpdated_at(commentBit.updatedAt);

                    UserGitMiner authorComment = new UserGitMiner();

                    authorComment.setId(authorCommentBit.id);
                    authorComment.setUsername(authorCommentBit.username);
                    authorComment.setName(authorCommentBit.name);
                    authorComment.setAvatar_url(authorCommentBit.links.getAvatar().getHref());
                    authorComment.setWeb_url(authorCommentBit.links.getHtml().getHref());

                    newComment.setAuthor(authorComment);
                    commentList.add(newComment);
                }
            }
            newIssue.setComments(commentList);

            issueList.add(newIssue);
        }
        projectGitMiner.setIssues(issueList);

        return projectGitMiner;
    }
}
