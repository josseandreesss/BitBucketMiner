
package aiss.bitbucketminer.model;

import aiss.bitbucketminer.model.auxiliar.Links;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public class User {

    @JsonProperty("display_name")
    public String name;
    @JsonProperty("uuid")
    public String id;  //id
    @JsonProperty("nickname")
    public String username;
    @JsonProperty("links")
    public Links links;


    public String getAvatar_url() {
        return links != null && links.getAvatar() != null ? links.getAvatar().getHref() : null;
    }

    public String getWeb_url() {
        return links != null && links.getHtml() != null ? links.getHtml().getHref() : null;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(User.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("name");
        sb.append('=');
        sb.append(((this.name == null)?"<null>":this.name));
        sb.append(',');
        sb.append("id");
        sb.append('=');
        sb.append(((this.id == null)?"<null>":this.id));
        sb.append(',');
        sb.append("username");
        sb.append('=');
        sb.append(((this.username == null)?"<null>":this.username));
        sb.append(',');
        sb.append("avatar_url");
        sb.append('=');
        sb.append(((getAvatar_url() == null)?"<null>":getAvatar_url()));
        sb.append(',');
        sb.append("web_url");
        sb.append('=');
        sb.append(((getWeb_url() == null)?"<null>":getWeb_url()));
        sb.append(',');
        if (sb.charAt((sb.length()- 1)) == ',') {
            sb.setCharAt((sb.length()- 1), ']');
        } else {
            sb.append(']');
        }
        return sb.toString();
    }

}
