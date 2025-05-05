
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


    @Override
    public String toString() {
        return "User {\n" +
                "  id = " + id + "\n" +
                "  username = " + username + "\n" +
                "  name = " + name + "\n" +
                "  avatar_url = " + links.getAvatar().getHref() + "\n" +
                "  web_url = " + links.getHtml().getHref() + "\n" +
                "}";
    }

}
