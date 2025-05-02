
package aiss.bitbucketminer.model;


import aiss.bitbucketminer.model.auxiliar.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Commit {

    @JsonProperty("hash")
    private String id;
    @JsonProperty("title")
    private String title;
    @JsonProperty("date")
    private String authored_date;
    @JsonProperty("message")
    private String message;
    @JsonProperty("author")
    private Author author;
    @JsonProperty("links")
    private Links links;
    @JsonProperty("values") // Lista de commits
    private List<Commit> values;

    // Otros campos opcionales como paginación: "pagelen", "next", "previous".
    @JsonProperty("pagelen")
    private Integer pageLen;

    @JsonProperty("next")
    private String nextPage;

    @JsonProperty("previous")
    private String previousPage;

    public List<Commit> getValues() {
        return values;
    }

    public void setValues(List<Commit> values) {
        this.values = values;
    }

    public Integer getPageLen() {
        return pageLen;
    }

    public void setPageLen(Integer pageLen) {
        this.pageLen = pageLen;
    }

    public String getNextPage() {
        return nextPage;
    }

    public void setNextPage(String nextPage) {
        this.nextPage = nextPage;
    }

    public String getPreviousPage() {
        return previousPage;
    }

    public void setPreviousPage(String previousPage) {
        this.previousPage = previousPage;
    }



@Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Commit.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("id");
        sb.append('=');
        sb.append(((this.id == null)?"<null>":this.id));
        sb.append(',');
        sb.append("date");
        sb.append('=');
        sb.append(((this.authored_date == null)?"<null>":this.authored_date));
        sb.append(',');
        sb.append("message");
        sb.append('=');
        sb.append(((this.message == null)?"<null>":this.message));
        sb.append(',');
        sb.append("author");
        sb.append('=');
        sb.append(((this.author == null)?"<null>":this.author));
        sb.append(',');
        sb.append("links");
        sb.append('=');
        sb.append(((this.links == null)?"<null>":this.links));
        sb.append(',');
        if (sb.charAt((sb.length()- 1)) == ',') {
            sb.setCharAt((sb.length()- 1), ']');
        } else {
            sb.append(']');
        }
        return sb.toString();
    }

}