package edu.sst.filmfestivalsubmissionportal.dto;
import jakarta.validation.constraints.*; import java.util.List;
public record FilmmakerProfileReplaceRequest(@NotBlank @Size(max=120) String name, @NotBlank @Email @Size(max=190) String email, String bio, @NotNull List<@NotBlank @Size(max=60) String> tags) {}
