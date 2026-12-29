package pl.festiwal.festival_manager.user;

import java.util.Objects;
import java.util.Optional;
import org.springframework.stereotype.Repository;
import pl.festiwal.festival_manager.common.InMemoryRepository;

@Repository
public class UserAccountRepository extends InMemoryRepository<UserAccount> {

    @Override
    protected Long getId(UserAccount account) {
        return account.getId();
    }

    @Override
    protected void setId(UserAccount account, Long id) {
        account.setId(id);
    }

    public Optional<UserAccount> findByEmail(String email) {
        return storage.values().stream()
                .filter(account -> Objects.equals(account.getEmail(), email))
                .findFirst();
    }

    public boolean existsByEmail(String email) {
        return findByEmail(email).isPresent();
    }
}
