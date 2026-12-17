import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class ContactTest {

    private Contact valid() {
        return new Contact("1234567890", "John", "Doe", "1234567890", "123 Main Street");
    }

    @Test
    void testValidContactCreation() {
        Contact c = valid();
        assertEquals("1234567890", c.getContactId());
        assertEquals("John", c.getFirstName());
        assertEquals("Doe", c.getLastName());
        assertEquals("1234567890", c.getPhone());
        assertEquals("123 Main Street", c.getAddress());
    }

    @Test
    void testContactIdInvalid() {
        assertThrows(IllegalArgumentException.class, () -> new Contact(null, "John", "Doe", "1234567890", "Addr"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("12345678901", "John", "Doe", "1234567890", "Addr"));
    }

    @Test
    void testFirstNameInvalid() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", null, "Doe", "1234567890", "Addr"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "ElevenChars", "Doe", "1234567890", "Addr"));
    }

    @Test
    void testLastNameInvalid() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "John", null, "1234567890", "Addr"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "John", "ElevenChars", "1234567890", "Addr"));
    }

    @Test
    void testPhoneInvalid() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "John", "Doe", null, "Addr"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "John", "Doe", "123456789", "Addr"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "John", "Doe", "12345678901", "Addr"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "John", "Doe", "12345abcde", "Addr"));
    }

    @Test
    void testAddressInvalid() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "John", "Doe", "1234567890", null));
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("1", "John", "Doe", "1234567890", "1234567890123456789012345678901"));
    }

    @Test
    void testAddressMaxLengthAllowed() {
        assertDoesNotThrow(() -> new Contact("1", "John", "Doe", "1234567890", "123456789012345678901234567890"));
    }

    @Test
    void testSetters() {
        Contact c = valid();
        c.setFirstName("Jane");
        c.setLastName("Smith");
        c.setPhone("0987654321");
        c.setAddress("456 Oak Ave");
        assertEquals("Jane", c.getFirstName());
        assertEquals("Smith", c.getLastName());
        assertEquals("0987654321", c.getPhone());
        assertEquals("456 Oak Ave", c.getAddress());
    }

    @Test
    void testSettersRejectInvalid() {
        Contact c = valid();
        assertThrows(IllegalArgumentException.class, () -> c.setFirstName(null));
        assertThrows(IllegalArgumentException.class, () -> c.setLastName("ElevenChars"));
        assertThrows(IllegalArgumentException.class, () -> c.setPhone("abc"));
        assertThrows(IllegalArgumentException.class, () -> c.setAddress(null));
    }
}
