package pl.festiwal.festival_manager.lineup;

import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Repository;
import pl.festiwal.festival_manager.common.InMemoryRepository;

@Repository
public class ArtistRepository extends InMemoryRepository<Artist> {

    @Override
    protected Long getId(Artist artist) {
        return artist.getId();
    }

    @Override
    protected void setId(Artist artist, Long id) {
        artist.setId(id);
    }

    public List<Artist> findByManagerId(Long managerId) {
        return storage.values().stream()
                .filter(artist -> artist.getManager() != null
                        && Objects.equals(artist.getManager().getId(), managerId))
                .toList();
    }
}
