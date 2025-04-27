package aiss.bitbucketminer.model;

import aiss.bitbucketminer.model.auxiliar.Content;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Issue {

    @JsonProperty("id")
    private Long id;
    @JsonProperty("title")
    private String title;
    @JsonProperty("content")
    private Content description;
    @JsonProperty("state")
    private String state;
    @JsonProperty("created_on")
    private String createdAt;
    @JsonProperty("updated_on")
    private String updatedAt;
    //@JsonProperty("resolved_on")  //no sale en el JSON
    //private String closedAt;
    @JsonProperty("votes")
    private Integer votes;
    //@JsonProperty("labels")  // no sale en el JSON
    //private List<String> labels;
    @JsonProperty("reporter")
    private User author;
    @JsonProperty("assignee")
    private User assignee;
    //@JsonProperty("comments")
    //private List<Comment> comments;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description != null ? description.getRaw() : null;
    }

    public void setDescription(String description) {
        if (this.description == null) {
            this.description = new Content();
        }
        this.description.setRaw(description);
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }

    //public String getClosedAt() {
    //    return closedAt;
    //}

    //public void setClosedAt(String closedAt) {
      //  this.closedAt = closedAt;
    //}

    public Integer getVotes() {
        return votes;
    }

    public void setVotes(Integer votes) {
        this.votes = votes;
    }

    //public List<String> getLabels() {
      //  return labels;
    //}

    //public void setLabels(List<String> labels) {
      //  this.labels = labels;
    //}

    public User getAuthor() {
        return author;
    }

    public void setAuthor(User author) {
        this.author = author;
    }

    public User getAssignee() {
        return assignee;
    }

    public void setAssignee(User assignee) {
        this.assignee = assignee;
    }

    //public List<Comment> getComments() { return comments; }

    //public void setComments(List<Comment> comments) { this.comments = comments; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Comment.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("id");
        sb.append('=');
        sb.append(((this.id == null)?"<null>":this.id));
        sb.append(',');
        sb.append("title");
        sb.append('=');
        sb.append(((this.title == null)?"<null>":this.title));
        sb.append(',');
        sb.append("description");
        sb.append('=');
        sb.append(((this.description == null)?"<null>":this.description));
        sb.append(',');
        sb.append("state");
        sb.append('=');
        sb.append(((this.state == null)?"<null>":this.state));
        sb.append(',');
        sb.append("createdAt");
        sb.append('=');
        sb.append(((this.createdAt == null)?"<null>":this.createdAt));
        sb.append(',');
        sb.append("updatedAt");
        sb.append('=');
        sb.append(((this.updatedAt == null)?"<null>":this.updatedAt));
        sb.append(',');
        sb.append("votes");
        sb.append('=');
        sb.append(((this.votes == null)?"<null>":this.votes));
        sb.append(',');
        sb.append("author");
        sb.append('=');
        sb.append(((this.author == null)?"<null>":this.author));
        sb.append(',');
        sb.append("assignee");
        sb.append('=');
        sb.append(((this.assignee == null)?"<null>":this.assignee));
        sb.append(',');
        //sb.append("comments");
        //sb.append('=');
        //sb.append(((this.comments == null)?"<null>":this.comments));
        //sb.append(',');
        if (sb.charAt((sb.length()- 1)) == ',') {
            sb.setCharAt((sb.length()- 1), ']');
        } else {
            sb.append(']');
        }
        return sb.toString();
    }

}
