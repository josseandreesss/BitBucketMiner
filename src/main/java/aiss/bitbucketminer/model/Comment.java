package aiss.bitbucketminer.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Comment {

    @JsonProperty("id")
    private Integer id;

    @JsonProperty("content")
    private Content content;

    @JsonProperty("created_on")
    private String createdAt;

    @JsonProperty("updated_on")
    private String updatedAt;

    @JsonProperty("author")
    private User author;

    @JsonProperty("values")
    private List<Comment> values;

    public List<Comment> getValues() {
        return values;
    }

    public void setValues(List<Comment> values) {
        this.values = values;
    }



    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Comment.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("id");
        sb.append('=');
        sb.append(((this.id == null) ? "<null>" : this.id));
        sb.append(',');
        sb.append("content");
        sb.append('=');
        sb.append(((this.content == null) ? "<null>" : this.content));
        sb.append(',');
        sb.append("createdAt");
        sb.append('=');
        sb.append(((this.createdAt == null) ? "<null>" : this.createdAt));
        sb.append(',');
        sb.append("updatedAt");
        sb.append('=');
        sb.append(((this.updatedAt == null) ? "<null>" : this.updatedAt));
        sb.append(',');
        sb.append("author");
        sb.append('=');
        sb.append(((this.author == null) ? "<null>" : this.author));
        sb.append(',');
        if (sb.charAt((sb.length() - 1)) == ',') {
            sb.setCharAt((sb.length() - 1), ']');
        } else {
            sb.append(']');
        }
        return sb.toString();
    }

    // Clase interna para manejar el contenido del comentario
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Content {
        @JsonProperty("raw")
        private String raw;

        @Override
        public String toString() {
            return raw; // Para representar el contenido en texto sin formato
        }

        // Getters y setters
        public String getRaw() {
            return raw;
        }

        public void setRaw(String raw) {
            this.raw = raw;
        }
    }
}