
package aiss.bitbucketminer.model;


import aiss.bitbucketminer.model.auxiliar.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
 public class Commit {
 
     @JsonProperty("hash")
     private String id; 
     @JsonProperty("date")
     private String authored_date;
     @JsonProperty("message")
     private String message;
     @JsonProperty("author")
     private Author author;
     private String web_url;
 
     @JsonProperty("links")
     private void unpackLinks (Map<String, Map<String, String>> link) {
         if(link.containsKey("html")) {
             this.web_url = link.get("html").get("href");
         }
     }
 
     @JsonProperty("hash")
     public String getId() {
         return id;
     }
 
     @JsonProperty("hash")
     public void setId(String id) { this.id = id; }
 
     @JsonProperty("date")
     public String getAuthored_date() {
         return authored_date;
     }
 
     @JsonProperty("date")
     public void setAuthored_date(String authored_date) {
         this.authored_date = authored_date;
     }
 
     @JsonProperty("message")
     public String getMessage() {
         return message;
     }
 
     @JsonProperty("message")
     public void setMessage(String message) {
         this.message = message;
     }
 
     public String getTitle() {
         if(message != null) {
             return message.split("\n", 2)[0];
         }
         return null;
     }
 
     public String getAuthorName() {
         return author != null ? author.getAuthorName() : null;
     }
 
     public String getAuthorEmail() {
         return author != null ? author.getAuthorEmail() : null;
     }
 
     public void setAuthor(Author author) { this.author = author; }
 
     public String getWeb_url() { return web_url; }
 
     public void setWeb_url(String web_url) { this.web_url = web_url; }
 
 
 
     @Override
     public String toString() {
         StringBuilder sb = new StringBuilder();
         sb.append(Commit.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
         sb.append("id");
         sb.append('=');
         sb.append(((this.id == null)?"<null>":this.id));
         sb.append(',');
         sb.append("title");
         sb.append('=');
         sb.append(((getTitle() == null)?"<null>":getTitle()));
         sb.append(',');
         sb.append("message");
         sb.append('=');
         sb.append(((this.message == null)?"<null>":this.message));
         sb.append(',');
         sb.append("author_name");
         sb.append('=');
         sb.append(((getAuthorName() == null)?"<null>":getAuthorName()));
         sb.append(',');
         sb.append("author_email");
         sb.append('=');
         sb.append(((getAuthorEmail() == null)?"<null>":getAuthorEmail()));
         sb.append(',');
         sb.append("authored_date");
         sb.append('=');
         sb.append(((this.authored_date == null)?"<null>":this.authored_date));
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