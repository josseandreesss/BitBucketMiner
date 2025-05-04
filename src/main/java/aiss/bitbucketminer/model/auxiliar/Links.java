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

}