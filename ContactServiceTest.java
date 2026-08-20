package contactservice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class ContactServiceTest {

    @Test
    void testAddContact() {
        ContactService service = new ContactService();

        Contact contact = new Contact(
                "1001",
                "Jeff",
                "Roys",
                "2025550147",
                "123 Main Street");

        service.addContact(contact);

        assertEquals(contact, service.getContact("1001"));
    }

    @Test
    void testAddMultipleContacts() {
        ContactService service = new ContactService();

        Contact firstContact = new Contact(
                "1001",
                "Jeff",
                "Roys",
                "2025550147",
                "123 Main Street");

        Contact secondContact = new Contact(
                "1002",
                "John",
                "Smith",
                "2025550182",
                "456 Oak Avenue");

        service.addContact(firstContact);
        service.addContact(secondContact);

        assertEquals(firstContact, service.getContact("1001"));
        assertEquals(secondContact, service.getContact("1002"));
    }

    @Test
    void testDuplicateContactId() {
        ContactService service = new ContactService();

        Contact firstContact = new Contact(
                "1001",
                "Jeff",
                "Roys",
                "2025550147",
                "123 Main Street");

        Contact secondContact = new Contact(
                "1001",
                "Maria",
                "Lopez",
                "2025550199",
                "789 Pine Road");

        service.addContact(firstContact);

        assertThrows(IllegalArgumentException.class, () -> {
            service.addContact(secondContact);
        });
    }

    @Test
    void testUpdateContact() {
        ContactService service = new ContactService();

        Contact contact = new Contact(
                "1001",
                "Jeff",
                "Roys",
                "2025550147",
                "123 Main Street");

        service.addContact(contact);

        service.updateContact(
                "1001",
                "John",
                "Smith",
                "2025550182",
                "456 Oak Avenue");

        Contact updatedContact = service.getContact("1001");

        assertEquals("John", updatedContact.getFirstName());
        assertEquals("Smith", updatedContact.getLastName());
        assertEquals("2025550182", updatedContact.getPhone());
        assertEquals("456 Oak Avenue", updatedContact.getAddress());
    }

    @Test
    void testDeleteContact() {
        ContactService service = new ContactService();

        Contact contact = new Contact(
                "1001",
                "Jeff",
                "Roys",
                "2025550147",
                "123 Main Street");

        service.addContact(contact);
        service.deleteContact("1001");

        assertNull(service.getContact("1001"));
    }

    @Test
    void testDeleteMissingContact() {
        ContactService service = new ContactService();

        assertThrows(IllegalArgumentException.class, () -> {
            service.deleteContact("9999");
        });
    }

    @Test
    void testUpdateMissingContact() {
        ContactService service = new ContactService();

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateContact(
                    "9999",
                    "John",
                    "Smith",
                    "2025550182",
                    "456 Oak Avenue");
        });
    }
}