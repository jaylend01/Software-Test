import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ContactServiceTest {

    private ContactService service;

    @BeforeEach
    void setUp() {
        service = new ContactService();
        service.addContact(new Contact("1", "John", "Doe", "1234567890", "123 Main Street"));
    }

    @Test
    void testAddContact() {
        service.addContact(new Contact("2", "Jane", "Smith", "0987654321", "456 Oak Ave"));
        assertNotNull(service.getContact("2"));
        assertEquals("Jane", service.getContact("2").getFirstName());
    }

    @Test
    void testAddDuplicateIdThrows() {
        assertThrows(IllegalArgumentException.class, () ->
                service.addContact(new Contact("1", "Dup", "Licate", "1112223333", "Somewhere")));
    }

    @Test
    void testAddNullThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.addContact(null));
    }

    @Test
    void testDeleteContact() {
        service.deleteContact("1");
        assertNull(service.getContact("1"));
    }

    @Test
    void testDeleteMissingThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("999"));
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact(null));
    }

    @Test
    void testUpdateFields() {
        service.updateFirstName("1", "Jim");
        service.updateLastName("1", "Beam");
        service.updatePhone("1", "5555555555");
        service.updateAddress("1", "789 Pine Rd");
        Contact c = service.getContact("1");
        assertEquals("Jim", c.getFirstName());
        assertEquals("Beam", c.getLastName());
        assertEquals("5555555555", c.getPhone());
        assertEquals("789 Pine Rd", c.getAddress());
    }

    @Test
    void testUpdateMissingContactThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("999", "Jim"));
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("999", "Beam"));
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("999", "5555555555"));
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("999", "Addr"));
    }

    @Test
    void testUpdateInvalidValueThrowsAndKeepsOldValue() {
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("1", "123"));
        assertEquals("1234567890", service.getContact("1").getPhone());
    }
}
