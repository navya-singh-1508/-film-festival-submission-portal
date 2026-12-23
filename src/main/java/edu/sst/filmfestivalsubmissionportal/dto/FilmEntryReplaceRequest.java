package edu.sst.filmfestivalsubmissionportal.dto;
import jakarta.validation.constraints.*; import java.util.List;
public record FilmEntryReplaceRequest(@NotBlank @Size(max=180) String title, @NotBlank String synopsis, @NotNull List<@NotBlank @Size(max=60) String> tags, @NotNull @Positive Long ownerId) {}
