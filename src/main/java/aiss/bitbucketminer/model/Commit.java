
package aiss.bitbucketminer.model;


import aiss.bitbucketminer.model.auxiliar.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;


@JsonIgnoreProperties(ignoreUnknown = true)
public class Commit {

    @JsonProperty("hash")
    public String id;
    @JsonProperty("date")
    public String authored_date;
    @JsonProperty("message")
    public String message;
    @JsonProperty("author")
    public Author author;
    @JsonProperty("links")
    public Links links;

    @Override
    public String toString() {
        return "Commit {\n" +
                "  id = " + id + "\n" +
                "  authored_ date = " + authored_date + "\n" +
                "  message = " + message + "\n" +
                "  author_name = " + author.getAuthorName() + "\n" +
                "  author_email = " + author.getAuthorEmail() + "\n" +
                "  web_url = " + links.getHtml().getHref() + "\n" +
                "}";
    }

}