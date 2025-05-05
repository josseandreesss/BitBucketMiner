package aiss.bitbucketminer.model.auxiliar;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Content {

    @JsonProperty("raw")
    private String raw;

    public String getRaw() {
        return raw;
    }

    @Override
    public String toString() {
        return "Content {\n" +
                " raw = " + raw + "\n" +
                "}";
    }

}
