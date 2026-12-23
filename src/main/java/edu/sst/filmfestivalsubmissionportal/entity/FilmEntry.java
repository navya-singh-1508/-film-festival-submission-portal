package edu.sst.filmfestivalsubmissionportal.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "film_entries")
public class FilmEntry {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 180) private String title;
    @Column(nullable = false, columnDefinition = "TEXT") private String synopsis;
    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "film_entry_tags", joinColumns = @JoinColumn(name = "film_entry_id"))
    @Column(name = "tag", nullable = false, length = 60)
    private List<String> tags = new ArrayList<>();
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "owner_id", nullable = false, foreignKey = @ForeignKey(name = "fk_film_entry_owner"))
    private FilmmakerProfile owner;
    public FilmEntry() {}
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getTitle(){return title;} public void setTitle(String title){this.title=title;}
    public String getSynopsis(){return synopsis;} public void setSynopsis(String synopsis){this.synopsis=synopsis;}
    public List<String> getTags(){return tags;} public void setTags(List<String> tags){this.tags=tags==null?new ArrayList<>():new ArrayList<>(tags);}
    public FilmmakerProfile getOwner(){return owner;} public void setOwner(FilmmakerProfile owner){this.owner=owner;}
}
