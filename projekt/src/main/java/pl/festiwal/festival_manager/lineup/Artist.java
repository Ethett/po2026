package pl.festiwal.festival_manager.lineup;

import java.util.LinkedHashSet;
import java.util.Set;
import pl.festiwal.festival_manager.user.Person;
import pl.festiwal.festival_manager.user.UserAccount;

public class Artist {

    private Long id;
    private String name;
    private String genre;
    private String bio;
    private UserAccount manager;
    private final Set<Person> members = new LinkedHashSet<>();
    private TechnicalRider technicalRider;

    public Artist(String name, String genre, String bio, UserAccount manager) {
        this.name = name;
        this.genre = genre;
        this.bio = bio;
        this.manager = manager;
    }

    public void addMember(Person person) {
        if (person != null) {
            this.members.add(person);
        }
    }

    public void removeMember(Person person) {
        this.members.remove(person);
    }

    public void setTechnicalRider(TechnicalRider technicalRider) {
        this.technicalRider = technicalRider;
        if (technicalRider != null) {
            technicalRider.setArtist(this);
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public UserAccount getManager() {
        return manager;
    }

    public void setManager(UserAccount manager) {
        this.manager = manager;
    }

    public Set<Person> getMembers() {
        return members;
    }

    public TechnicalRider getTechnicalRider() {
        return technicalRider;
    }
}
