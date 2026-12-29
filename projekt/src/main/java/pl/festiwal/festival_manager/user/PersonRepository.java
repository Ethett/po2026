package pl.festiwal.festival_manager.user;

import java.util.List;
import org.springframework.stereotype.Repository;
import pl.festiwal.festival_manager.common.InMemoryRepository;

@Repository
public class PersonRepository extends InMemoryRepository<Person> {

    @Override
    protected Long getId(Person person) {
        return person.getId();
    }

    @Override
    protected void setId(Person person, Long id) {
        person.setId(id);
    }

    public List<Person> findByCategory(PersonCategory category) {
        return storage.values().stream()
                .filter(person -> person.getCategory() == category)
                .toList();
    }
}
