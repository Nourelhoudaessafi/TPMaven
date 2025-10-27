package ma.ac.uir;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class PersonTest {

    @Test
    void testGetDisplayName() {
        Person person = new Person("Josh", "Hayden", LocalDate.parse("2000-01-01"));
        String displayName = person.getDisplayName();
        assertEquals("Hayden, Josh", displayName);
    }

    @Test
    void testGetAge() {
        Person person = new Person("Joey", "Doe", LocalDate.parse("2013-01-12"));
        long age = person.getAge();
        // ⚠️ La valeur dépend de l'année actuelle
        long expectedAge = LocalDate.now().getYear() - 2013;
        assertEquals(expectedAge, age);
    }
}
