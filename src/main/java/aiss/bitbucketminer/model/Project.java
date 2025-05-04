package aiss.bitbucketminer.model;

import aiss.bitbucketminer.model.auxiliar.Links;
import aiss.bitbucketminer.model.gitMiner.IssueGitMiner;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Project {
    @JsonProperty("uuid")
    private String id;
    @JsonProperty("name")
    private String name;

    private String web_url;

    @JsonProperty("links")
    private void unpackLinks (Map<String, Map<String, String>> link) {
        if(link.containsKey("html")) {
            this.web_url = link.get("html").get("href");
        }
    }
    // Getters and Setters
    @JsonProperty("id")
    public String getId() {
        return id;
    }

    @JsonProperty("id")
    public void setId(String id) {
        this.id = id;
    }

    @JsonProperty("name")
    public String getName() {
        return name;
    }

    @JsonProperty("name")
    public void setName(String name) {
        this.name = name;
    }

    public String getWeb_url() { return web_url; }

    public void setWeb_url(String web_url) { this.web_url = web_url; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Project.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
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
        if (sb.charAt((sb.length()- 1)) == ',') {
            sb.setCharAt((sb.length()- 1), ']');
        } else {
            sb.append(']');
        }
        return sb.toString();
    }

}