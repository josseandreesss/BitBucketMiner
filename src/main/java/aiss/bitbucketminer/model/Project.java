package aiss.bitbucketminer.model;


import aiss.bitbucketminer.model.auxiliar.Links;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Project {
    @JsonProperty("uuid")
    private String id;
    @JsonProperty("name")
    private String name;
    @JsonProperty("links")
    private Links links;

    // Getters and Setters
    @JsonProperty("id")
    public String getId() {
        return id;
    }

    @JsonProperty("id")
    public void setId(String id) {
        this.id = id;
    }


    @Override
    public String toString() {
        return "Project {\n" +
                "  id = " + id + "\n" +
                "  name = " + name + "\n" +
                "  web_url = " + links.getHtml().getHref() + "\n" +
                "}";
    }

}