package aiss.bitbucketminer.model.auxiliar;

import aiss.bitbucketminer.model.Issue;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Value {

    @JsonProperty("values")
    private List<Issue> values;

    public List<Issue> getValues() {
        return values;
    }

    public void setValues(List<Issue> values) {
        this.values = values;
    }
}
