import java.util.HashMap;
import java.util.Map;
 
public class ContactService {
    private final Map<String, Contact> contacts = new HashMap<>();
 
    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact cannot be null");
        }
        if (contacts.containsKey(contact.getContactId())) {
            throw new IllegalArgumentException("Contact ID must be unique");
        }
        contacts.put(contact.getContactId(), contact);
    }
 
    public void deleteContact(String contactId) {
        if (contacts.remove(contactId) == null) {
            throw new IllegalArgumentException("Contact not found");
        }
    }
 
    public void updateFirstName(String contactId, String firstName) {
        findContact(contactId).setFirstName(firstName);
    }
 
    public void updateLastName(String contactId, String lastName) {
        findContact(contactId).setLastName(lastName);
    }
 
    public void updatePhone(String contactId, String phone) {
        findContact(contactId).setPhone(phone);
    }
 
    public void updateAddress(String contactId, String address) {
        findContact(contactId).setAddress(address);
    }
 
    // Returns null when the ID is unknown (callers can check for null)
    public Contact getContact(String contactId) {
        return contacts.get(contactId);
    }
 
    // Finds a contact for updating; unlike getContact, an unknown ID is an error
    private Contact findContact(String contactId) {
        Contact contact = contacts.get(contactId);
        if (contact == null) {
            throw new IllegalArgumentException("Contact not found");
        }
        return contact;
    }
}

