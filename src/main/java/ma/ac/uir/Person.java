package ma.ac.uir;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Person {
    private final String givenName;
    private final String surname;
    private final LocalDate dateOfBirth;

    public Person(String givenName, String surname, LocalDate dateOfBirth) {
        this.givenName = givenName;
        this.surname = surname;
        this.dateOfBirth = dateOfBirth;
    }

    public String getDisplayName() {
        return surname + ", " + givenName;
    }

    public long getAge() {
        return ChronoUnit.YEARS.between(dateOfBirth, LocalDate.now());
    }

    // Méthode principale pour tester rapidement
    public static void main(String[] args) {
        Person person = new Person("Joey", "Doe", LocalDate.parse("2013-01-12"));
        System.out.println(person.getDisplayName() + ": " + person.getAge() + " years");
    }
}
