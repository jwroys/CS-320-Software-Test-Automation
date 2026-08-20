package contactservice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class ContactTest {

    @Test
    void testCreateValidContact() {
        Contact contact = new Contact(
                "12345",
                "Jeff",
                "Roys",
                "8035551234",
                "123 Main Street");

        assertEquals("12345", contact.getContactId());
        assertEquals("Jeff", contact.getFirstName());
        assertEquals("Roys", contact.getLastName());
        assertEquals("8035551234", contact.getPhone());
        assertEquals("123 Main Street", contact.getAddress());
    }

    @Test
    void testContactIdCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(null, "Jeff", "Roys",
                    "8035551234", "123 Main Street");
        });
    }

    @Test
    void testContactIdCannotBeTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345678901", "Jeff", "Roys",
                    "8035551234", "123 Main Street");
        });
    }

    @Test
    void testFirstNameCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", null, "Roys",
                    "8035551234", "123 Main Street");
        });
    }

    @Test
    void testFirstNameCannotBeTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "VeryLongName", "Roys",
                    "8035551234", "123 Main Street");
        });
    }

    @Test
    void testLastNameCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Jeff", null,
                    "8035551234", "123 Main Street");
        });
    }

    @Test
    void testLastNameCannotBeTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Jeff", "VeryLongName",
                    "8035551234", "123 Main Street");
        });
    }

    @Test
    void testPhoneCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Jeff", "Roys",
                    null, "123 Main Street");
        });
    }

    @Test
    void testPhoneMustBeTenDigits() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Jeff", "Roys",
                    "803555123", "123 Main Street");
        });
    }

    @Test
    void testPhoneCannotContainLetters() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Jeff", "Roys",
                    "12345abcde", "123 Main Street");
        });
    }

    @Test
    void testAddressCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Jeff", "Roys",
                    "8035551234", null);
        });
    }

    @Test
    void testAddressCannotBeTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Jeff", "Roys",
                    "8035551234",
                    "1234567890123456789012345678901");
        });
    }
}