package edu.sst.filmfestivalsubmissionportal.dto;
import com.fasterxml.jackson.annotation.JsonSetter; import com.fasterxml.jackson.databind.JsonNode; import java.util.List;
public class FilmmakerProfilePatchRequest {
 private JsonNode name, email, bio, tags;
 @JsonSetter("name") public void setName(JsonNode v){name=v;} @JsonSetter("email") public void setEmail(JsonNode v){email=v;} @JsonSetter("bio") public void setBio(JsonNode v){bio=v;} @JsonSetter("tags") public void setTags(JsonNode v){tags=v;}
 public JsonNode getName(){return name;} public JsonNode getEmail(){return email;} public JsonNode getBio(){return bio;} public JsonNode getTags(){return tags;}
}
