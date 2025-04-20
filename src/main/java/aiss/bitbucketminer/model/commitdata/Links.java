package aiss.bitbucketminer.model.commitdata;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Links {
    @JsonProperty("link")
    private HtmlLink link;

    public static class HtmlLink { private String href; }

    @JsonProperty("link")
    public HtmlLink getLink() { return link; }

    @JsonProperty("link")
    public void setLink(HtmlLink link) {
        this.link = link;
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Author.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("link");
        sb.append('=');
        sb.append(((this.link == null)?"<null>":this.link));
        sb.append(',');
        if (sb.charAt((sb.length()- 1)) == ',') {
            sb.setCharAt((sb.length()- 1), ']');
        } else {
            sb.append(']');
        }
        return sb.toString();
    }

}

