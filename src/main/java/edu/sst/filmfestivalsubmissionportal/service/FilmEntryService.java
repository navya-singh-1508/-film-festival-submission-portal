package edu.sst.filmfestivalsubmissionportal.service;
import edu.sst.filmfestivalsubmissionportal.dto.*; import edu.sst.filmfestivalsubmissionportal.entity.*; import edu.sst.filmfestivalsubmissionportal.exception.ResourceNotFoundException; import edu.sst.filmfestivalsubmissionportal.repository.*; import com.fasterxml.jackson.databind.JsonNode; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.util.*;
@Service @Transactional
public class FilmEntryService {
 private final FilmEntryRepository repo; private final FilmmakerProfileRepository profiles;
 public FilmEntryService(FilmEntryRepository repo,FilmmakerProfileRepository profiles){this.repo=repo;this.profiles=profiles;}
 public FilmEntryResponse create(FilmEntryCreateRequest r){FilmEntry f=new FilmEntry();f.setTitle(r.title().trim());f.setSynopsis(r.synopsis().trim());f.setTags(cleanTags(r.tags()));f.setOwner(owner(r.ownerId()));return map(repo.save(f));}
 @Transactional(readOnly=true) public List<FilmEntryResponse> findAll(){return repo.findAll().stream().map(this::map).toList();}
 @Transactional(readOnly=true) public FilmEntryResponse findById(Long id){return map(get(id));}
 public FilmEntryResponse replace(Long id,FilmEntryReplaceRequest r){FilmEntry f=get(id);f.setTitle(r.title().trim());f.setSynopsis(r.synopsis().trim());f.setTags(cleanTags(r.tags()));f.setOwner(owner(r.ownerId()));return map(repo.save(f));}
 public FilmEntryResponse patch(Long id,FilmEntryPatchRequest r){FilmEntry f=get(id);
  if(r.getTitle()!=null){String v=string(r.getTitle(),"title");if(v.isBlank()||v.length()>180)throw new IllegalArgumentException("title must contain 1-180 characters");f.setTitle(v.trim());}
  if(r.getSynopsis()!=null){String v=string(r.getSynopsis(),"synopsis");if(v.isBlank())throw new IllegalArgumentException("synopsis cannot be blank");f.setSynopsis(v.trim());}
  if(r.getTags()!=null){if(!r.getTags().isArray())throw new IllegalArgumentException("tags must be an array and cannot be null");List<String> ts=new ArrayList<>();r.getTags().forEach(n->{if(!n.isTextual()||n.asText().isBlank()||n.asText().length()>60)throw new IllegalArgumentException("each tag must be a nonblank string of at most 60 characters");ts.add(n.asText().trim());});f.setTags(cleanTags(ts));}
  if(r.getOwnerId()!=null){if(!r.getOwnerId().canConvertToLong()||r.getOwnerId().asLong()<=0)throw new IllegalArgumentException("ownerId must be a positive integer");f.setOwner(owner(r.getOwnerId().asLong()));}
  return map(repo.save(f));}
 @Transactional(readOnly=true) public List<FilmEntryResponse> searchByTag(String tag){if(tag==null||tag.isBlank())throw new IllegalArgumentException("tag query parameter is required");return repo.findDistinctByTag(tag.trim()).stream().map(this::map).toList();}
 @Transactional(readOnly=true) public List<FilmEntryResponse> findByOwnerId(Long ownerId){owner(ownerId);return repo.findByOwner_Id(ownerId).stream().map(this::map).toList();}
 private FilmEntry get(Long id){return repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Film entry "+id+" not found"));}
 private FilmmakerProfile owner(Long id){return profiles.findById(id).orElseThrow(()->new ResourceNotFoundException("Filmmaker profile "+id+" not found"));}
 private FilmEntryResponse map(FilmEntry f){return new FilmEntryResponse(f.getId(),f.getTitle(),f.getSynopsis(),List.copyOf(f.getTags()),f.getOwner().getId(),f.getOwner().getName());}
 private static String string(JsonNode n,String field){if(n.isNull()||!n.isTextual())throw new IllegalArgumentException(field+" must be a string");return n.asText();}
 private static List<String> cleanTags(List<String> tags){if(tags==null)throw new IllegalArgumentException("tags are required");return tags.stream().map(String::trim).distinct().toList();}
}
