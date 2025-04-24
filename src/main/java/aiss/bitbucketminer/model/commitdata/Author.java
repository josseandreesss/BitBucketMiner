
package aiss.bitbucketminer.model.commitdata;


import aiss.bitbucketminer.model.User;
import com.fasterxml.jackson.annotation.JsonProperty;


public class Author {

    @JsonProperty("raw")
    private String raw;

    @JsonProperty("raw")
    public String getRaw() {
        return raw;
    }

    @JsonProperty("raw")
    public void setRaw(String raw) {
        this.raw = raw;
    }

    public String getAuthorName() {
        if(raw != null && raw.contains("<")) {
            return raw.substring(0, raw.indexOf("<")).trim();
        }
        return null;
    }

    public String getAuthorEmail() {
        if(raw != null && raw.contains("<") && raw.contains(">")) {
            return raw.substring(raw.indexOf("<") + 1, raw.indexOf(">")).trim();
        }
        return null;
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Author.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("raw");
        sb.append('=');
        sb.append(((this.raw == null)?"<null>":this.raw));
        sb.append(',');
        sb.append("author_name");
        sb.append('=');
        sb.append(((getAuthorName() == null)?"<null>":getAuthorName()));
        sb.append(',');
        sb.append("author_email");
        sb.append('=');
        sb.append(((getAuthorEmail() == null)?"<null>":getAuthorEmail()));
        sb.append(',');


        if (sb.charAt((sb.length()- 1)) == ',') {
            sb.setCharAt((sb.length()- 1), ']');
        } else {
            sb.append(']');
        }
        return sb.toString();
    }

}
