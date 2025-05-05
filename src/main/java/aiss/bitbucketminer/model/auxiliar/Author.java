
package aiss.bitbucketminer.model.auxiliar;


import com.fasterxml.jackson.annotation.JsonProperty;


public class Author {

    @JsonProperty("raw")
    private String raw;

    @JsonProperty("raw")
    public String getRaw() {
        return raw;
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
        return "Author {\n" +
                "  author_name = " + getAuthorName() + "\n" +
                "  author_email = " + getAuthorEmail() + "\n" +
                "}";
    }

}
