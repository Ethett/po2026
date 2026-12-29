package pl.festiwal.festival_manager.common;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Bazowe repozytorium w pamięci operacyjnej (bez bazy danych).
 * Przechowuje obiekty w mapie (ID -> obiekt) i automatycznie nadaje kolejne ID.
 */
public abstract class InMemoryRepository<T> {

    protected final Map<Long, T> storage = new LinkedHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    protected abstract Long getId(T entity);

    protected abstract void setId(T entity, Long id);

    public T save(T entity) {
        Long id = getId(entity);
        if (id == null) {
            id = idGenerator.getAndIncrement();
            setId(entity, id);
        }
        storage.put(id, entity);
        return entity;
    }

    public List<T> saveAll(Collection<T> entities) {
        List<T> saved = new ArrayList<>();
        for (T entity : entities) {
            saved.add(save(entity));
        }
        return saved;
    }

    public Optional<T> findById(Long id) {
        if (id == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(storage.get(id));
    }

    public List<T> findAll() {
        return new ArrayList<>(storage.values());
    }

    public void deleteById(Long id) {
        if (id != null) {
            storage.remove(id);
        }
    }

    public long count() {
        return storage.size();
    }
}
