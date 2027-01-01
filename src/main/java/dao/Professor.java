package dao;

public class Professor {
    private int idProfessor;
    private String firstName;
    private String lastName;
    private String email;

    public Professor() {}

    public Professor(String firstName, String lastName, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public int getIdProfessor() { return idProfessor; }
    public void setIdProfessor(int idProfessor) { this.idProfessor = idProfessor; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return "Professor [idProfessor=" + idProfessor + ", firstName=" + firstName
                + ", lastName=" + lastName + ", email=" + email + "]";
    }
}
