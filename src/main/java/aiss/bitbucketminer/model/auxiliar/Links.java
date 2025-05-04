package aiss.bitbucketminer.model.auxiliar;

import aiss.bitbucketminer.model.Repository;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Links {

    @JsonProperty("avatar")
    private Href avatar;

    @JsonProperty("html")
    private Href html;

    @JsonProperty("comments")
    private Href comments;


    public Href getAvatar() {
        return avatar;
    }

    public void setAvatar(Href avatar) {
        this.avatar = avatar;
    }

    public Href getHtml() {
        return html;
    }

    public void setHtml(Href html) {
        this.html = html;
    }

    public Href getComments() {
        return comments;
    }

    public void setComments(Href comments) {
        this.comments = comments;
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Links.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("html");
        sb.append('=');
        sb.append(((this.html == null)?"<null>":this.html));
        sb.append(",");
        sb.append("avatar");
        sb.append('=');
        sb.append(((this.avatar == null)?"<null>":this.avatar));
        sb.append(",");
        sb.append("comments");
        sb.append('=');
        sb.append(((this.comments == null)?"<null>":this.comments));


        if (sb.charAt((sb.length()- 1)) == ',') {
            sb.setCharAt((sb.length()- 1), ']');
        } else {
            sb.append(']');
        }
        return sb.toString();
    }

}