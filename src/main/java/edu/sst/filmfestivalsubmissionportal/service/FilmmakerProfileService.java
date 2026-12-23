
package edu.sst.filmfestivalsubmissionportal.service;

import edu.sst.filmfestivalsubmissionportal.dto.*;
import edu.sst.filmfestivalsubmissionportal.entity.FilmmakerProfile;
import edu.sst.filmfestivalsubmissionportal.exception.*;
import edu.sst.filmfestivalsubmissionportal.repository.FilmmakerProfileRepository;

import com.fasterxml.jackson.databind.JsonNode;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@Transactional
public class FilmmakerProfileService {

    private final FilmmakerProfileRepository repo;

    public FilmmakerProfileService(FilmmakerProfileRepository repo) {
        this.repo = repo;
    }

    public FilmmakerProfileResponse create(FilmmakerProfileCreateRequest r) {
        ensureEmailFree(r.email(), null);

        FilmmakerProfile p = new FilmmakerProfile();
        p.setName(r.name().trim());
        p.setEmail(r.email().trim());
        p.setBio(r.bio());
        p.setTags(cleanTags(r.tags()));

        return map(repo.save(p));
    }

    @Transactional(readOnly = true)
    public List<FilmmakerProfileResponse> findAll() {
        return repo.findAll().stream()
                .map(this::map)
                .toList();
    }

    @Transactional(readOnly = true)
    public FilmmakerProfileResponse findById(Long id) {
        return map(get(id));
    }

    public FilmmakerProfileResponse replace(
            Long id, FilmmakerProfileReplaceRequest r) {

        FilmmakerProfile p = get(id);
        ensureEmailFree(r.email(), id);

        p.setName(r.name().trim());
        p.setEmail(r.email().trim());
        p.setBio(r.bio());
        p.setTags(cleanTags(r.tags()));

        return map(repo.save(p));
    }

    public FilmmakerProfileResponse patch(
            Long id, FilmmakerProfilePatchRequest r) {

        FilmmakerProfile p = get(id);

        if (r.getName() != null) {
            String v = text(r.getName(), "name");

            if (v.isBlank() || v.length() > 120) {
                throw new IllegalArgumentException(
                        "name must contain 1-120 characters");
            }

            p.setName(v.trim());
        }

        if (r.getEmail() != null) {
            String v = text(r.getEmail(), "email").trim();

            if (!v.matches(
                    "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+[.][A-Za-z]{2,}$")
                    || v.length() > 190) {

                throw new IllegalArgumentException(
                        "email must be valid");
            }

            ensureEmailFree(v, id);
            p.setEmail(v);
        }

        if (r.getBio() != null) {
            if (r.getBio().isNull()) {
                p.setBio(null);
            } else {
                p.setBio(text(r.getBio(), "bio"));
            }
        }

        if (r.getTags() != null) {
            if (!r.getTags().isArray()) {
                throw new IllegalArgumentException(
                        "tags must be an array and cannot be null");
            }

            List<String> ts = new ArrayList<>();

            r.getTags().forEach(n -> {
                if (!n.isTextual()
                        || n.asText().isBlank()
                        || n.asText().length() > 60) {

                    throw new IllegalArgumentException(
                            "each tag must be a nonblank string of at most 60 characters");
                }

                ts.add(n.asText().trim());
            });

            p.setTags(cleanTags(ts));
        }

        return map(repo.save(p));
    }

    @Transactional(readOnly = true)
    public List<FilmmakerProfileResponse> searchByTag(String tag) {
        return repo.findDistinctByTag(validTag(tag))
                .stream()
                .map(this::map)
                .toList();
    }

    private FilmmakerProfile get(Long id) {
        return repo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Filmmaker profile " + id + " not found"));
    }

    private void ensureEmailFree(String email, Long id) {
        repo.findByEmailIgnoreCase(email.trim())
                .filter(x -> !Objects.equals(x.getId(), id))
                .ifPresent(x -> {
                    throw new DuplicateEmailException(
                            "Contact email is already in use");
                });
    }

    private FilmmakerProfileResponse map(FilmmakerProfile p) {
        return new FilmmakerProfileResponse(
                p.getId(),
                p.getName(),
                p.getEmail(),
                p.getBio(),
                List.copyOf(p.getTags())
        );
    }

    private static String text(JsonNode n, String field) {
        if (n == null || n.isNull() || !n.isTextual()) {
            throw new IllegalArgumentException(
                    field + " must be a string");
        }

        return n.asText();
    }

    static List<String> cleanTags(List<String> tags) {
        if (tags == null) {
            throw new IllegalArgumentException("tags are required");
        }

        return tags.stream()
                .map(String::trim)
                .distinct()
                .toList();
    }

    static String validTag(String tag) {
        if (tag == null || tag.isBlank()) {
            throw new IllegalArgumentException(
                    "tag query parameter is required");
        }

        return tag.trim();
    }
}
