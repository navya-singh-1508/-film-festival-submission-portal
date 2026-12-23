package edu.sst.filmfestivalsubmissionportal.repository;
import edu.sst.filmfestivalsubmissionportal.entity.FilmEntry; import org.springframework.data.jpa.repository.*; import org.springframework.data.repository.query.Param; import java.util.List;
public interface FilmEntryRepository extends JpaRepository<FilmEntry,Long> {
 @Query("select distinct f from FilmEntry f join f.tags t where lower(t) = lower(:tag)") List<FilmEntry> findDistinctByTag(@Param("tag") String tag);
 List<FilmEntry> findByOwner_Id(Long ownerId);
}
