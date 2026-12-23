package edu.sst.filmfestivalsubmissionportal.controller;
import edu.sst.filmfestivalsubmissionportal.dto.*; import edu.sst.filmfestivalsubmissionportal.service.FilmmakerProfileService; import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.util.List;
@RestController @RequestMapping("/api/profiles")
public class FilmmakerProfileController {
 private final FilmmakerProfileService service; public FilmmakerProfileController(FilmmakerProfileService service){this.service=service;}
 @PostMapping public ResponseEntity<FilmmakerProfileResponse> create(@Valid @RequestBody FilmmakerProfileCreateRequest r){return ResponseEntity.status(HttpStatus.CREATED).body(service.create(r));}
 @GetMapping public List<FilmmakerProfileResponse> findAll(){return service.findAll();}
 @GetMapping("/{id}") public FilmmakerProfileResponse findById(@PathVariable Long id){return service.findById(id);}
 @PutMapping("/{id}") public FilmmakerProfileResponse replace(@PathVariable Long id,@Valid @RequestBody FilmmakerProfileReplaceRequest r){return service.replace(id,r);}
 @PatchMapping("/{id}") public FilmmakerProfileResponse patch(@PathVariable Long id,@RequestBody FilmmakerProfilePatchRequest r){return service.patch(id,r);}
 @GetMapping("/search") public List<FilmmakerProfileResponse> searchByTag(@RequestParam String tag){return service.searchByTag(tag);}
}
