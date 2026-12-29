package pl.festiwal.festival_manager.lineup;

import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Repository;
import pl.festiwal.festival_manager.common.InMemoryRepository;

@Repository
public class StageRepository extends InMemoryRepository<Stage> {

    @Override
    protected Long getId(Stage stage) {
        return stage.getId();
    }

    @Override
    protected void setId(Stage stage, Long id) {
        stage.setId(id);
    }

    public List<Stage> findByFestivalId(Long festivalId) {
        return storage.values().stream()
                .filter(stage -> stage.getFestival() != null
                        && Objects.equals(stage.getFestival().getId(), festivalId))
                .toList();
    }
}
