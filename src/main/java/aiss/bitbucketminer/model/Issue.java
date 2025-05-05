package aiss.bitbucketminer.model;

import aiss.bitbucketminer.model.auxiliar.Content;
import aiss.bitbucketminer.model.auxiliar.Links;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;


@JsonIgnoreProperties(ignoreUnknown = true)
public class Issue {

    @JsonProperty("id")
    public Integer id;
    @JsonProperty("title")
    public String title;
    @JsonProperty("content")
    public Content description;
    @JsonProperty("state")
    public String state;
    @JsonProperty("created_on")
    public String createdAt;
    @JsonProperty("updated_on")
    public String updatedAt;
    @JsonProperty("votes")
    public Integer votes;
    @JsonProperty("kind")
    public String label;
    @JsonProperty("reporter")
    public User author;
    @JsonProperty("assignee")
    public User assignee;
    @JsonProperty("links")
    public Links links;

    @Override
    public String toString() {
        return "Issue {\n" +
                "  id = " + id + "\n" +
                "  title = " +  title + "\n" +
                "  description = " + description + "\n" +
                "  state = " + state + "\n" +
                "  createdAt = " + createdAt + "\n" +
                "  updatedAt = " + updatedAt + "\n" +
                "  votes = " + votes + "\n" +
                "  label = " + label + "\n" +
                "  author = " + author + "\n" +
                "  assignee = " + assignee + "\n" +
                "  comments = " + links.getComments().getHref() + "\n" +
                "}";
    }

}