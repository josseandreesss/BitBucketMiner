package aiss.bitbucketminer.model;


import aiss.bitbucketminer.model.auxiliar.Links;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Repository {

    @JsonProperty("uuid")
    private String id;
    @JsonProperty("name")
    private String name;
    @JsonProperty("links")
    private Links links;


    private String web_Url;


    public String getWeb_Url() {
        return (links != null && links.getHtml() != null) ? links.getHtml().getHref() : null;
    }


    public void setWeb_Url(String web_Url) {
        this.web_Url = web_Url;
    }
    @JsonProperty("links")
    public void setLinks(Links links) {
        this.links = links;
    }

    @JsonProperty("id")
    public String getid() {
        return id;
    }

    @JsonProperty("id")
    public void setid(String id) {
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



    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Repository.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("links");
        sb.append('=');
        sb.append((web_Url == null)?"<null>":this.web_Url);
        sb.append(',');
        sb.append("id");
        sb.append('=');
        sb.append(((this.id == null)?"<null>":this.id));
        sb.append(',');
        sb.append("name");
        sb.append('=');
        sb.append(((this.name == null)?"<null>":this.name));
        if (sb.charAt((sb.length()- 1)) == ',') {
            sb.setCharAt((sb.length()- 1), ']');
        } else {
            sb.append(']');
        }
        return sb.toString();
    }
}