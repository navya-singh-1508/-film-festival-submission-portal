package edu.sst.filmfestivalsubmissionportal.dto;
import com.fasterxml.jackson.annotation.JsonSetter; import com.fasterxml.jackson.databind.JsonNode;
public class FilmEntryPatchRequest {
 private JsonNode title, synopsis, tags, ownerId;
 @JsonSetter("title") public void setTitle(JsonNode v){title=v;} @JsonSetter("synopsis") public void setSynopsis(JsonNode v){synopsis=v;} @JsonSetter("tags") public void setTags(JsonNode v){tags=v;} @JsonSetter("ownerId") public void setOwnerId(JsonNode v){ownerId=v;}
 public JsonNode getTitle(){return title;} public JsonNode getSynopsis(){return synopsis;} public JsonNode getTags(){return tags;} public JsonNode getOwnerId(){return ownerId;}
}
