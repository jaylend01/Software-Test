import java.util.HashMap;
import java.util.Map;

public class ContactService {
    private final Map<String, Contact> contacts = new HashMap<>();

    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact cannot be null");
        }
        if (contacts.containsKey(contact.getContactId())) {
            throw new IllegalArgumentException("Contact ID already exists");
        }
        contacts.put(contact.getContactId(), contact);
    }

    public void deleteContact(String contactId) {
        if (contactId == null || contacts.remove(contactId) == null) {
            throw new IllegalArgumentException("Contact not found");
        }
    }

    public Contact getContact(String contactId) {
        return contacts.get(contactId);
    }

    public void updateFirstName(String contactId, String firstName) {
        findOrThrow(contactId).setFirstName(firstName);
    }

    public void updateLastName(String contactId, String lastName) {
        findOrThrow(contactId).setLastName(lastName);
    }

    public void updatePhone(String contactId, String phone) {
        findOrThrow(contactId).setPhone(phone);
    }

    public void updateAddress(String contactId, String address) {
        findOrThrow(contactId).setAddress(address);
    }

    private Contact findOrThrow(String contactId) {
        Contact c = contactId == null ? null : contacts.get(contactId);
        if (c == null) {
            throw new IllegalArgumentException("Contact not found");
        }
        return c;
    }
}
