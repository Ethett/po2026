package pl.festiwal.festival_manager.lineup;

import org.springframework.stereotype.Repository;
import pl.festiwal.festival_manager.common.InMemoryRepository;

@Repository
public class FestivalRepository extends InMemoryRepository<Festival> {

    @Override
    protected Long getId(Festival festival) {
        return festival.getId();
    }

    @Override
    protected void setId(Festival festival, Long id) {
        festival.setId(id);
    }
}
