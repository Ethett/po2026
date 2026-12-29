package pl.festiwal.festival_manager.user;

public class UserAccount {

    private Long id;
    private String email;
    private String password;
    private Role role;
    private boolean enabled = true;
    private Person person;

    public UserAccount(String email, String password, Role role, Person person) {
        this.email = email;
        this.password = password;
        this.role = role;
        this.person = person;
        this.enabled = true;
    }

    public boolean hasRole(Role targetRole) {
        return this.role == targetRole;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public Person getPerson() {
        return person;
    }

    public void setPerson(Person person) {
        this.person = person;
    }
}
