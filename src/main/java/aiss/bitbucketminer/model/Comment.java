package aiss.bitbucketminer.model;

import aiss.bitbucketminer.model.auxiliar.Content;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;



@JsonIgnoreProperties(ignoreUnknown = true)
public class Comment {

    @JsonProperty("id")
    public Integer id;

    @JsonProperty("content")
    public Content content;

    @JsonProperty("created_on")
    public String createdAt;

    @JsonProperty("updated_on")
    public String updatedAt;

    @JsonProperty("user")
    public User user;


    @Override
    public String toString() {
        return "Comment {\n" +
                "  id = " + id + "\n" +
                "  body = " + content + "\n" +
                "  createdAt = " + createdAt + "\n" +
                "  updatedAt = " + updatedAt + "\n" +
                "  author  = " + user + "\n" +
                "}";
    }
}