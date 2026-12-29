package pl.festiwal.festival_manager.user;

public class Person {

    private Long id;
    private String firstName;
    private String lastName;
    private String phone;
    private PersonCategory category;

    public Person(String firstName, String lastName, String phone, PersonCategory category) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.category = category;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public PersonCategory getCategory() {
        return category;
    }

    public void setCategory(PersonCategory category) {
        this.category = category;
    }
}
