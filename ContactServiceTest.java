import static org.junit.jupiter.api.Assertions.*;
 
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
 
public class ContactServiceTest {
    private ContactService service;
 
    @BeforeEach
    void setUp() {
        service = new ContactService();
        service.addContact(new Contact("1", "John", "Smith", "5551234567", "123 Main Street"));
    }
 
    // ---- Add / get ----
 
    @Test
    void testAddContact() {
        Contact newContact = new Contact("2", "Amy", "Lee", "5559876543", "9 Elm St");
        service.addContact(newContact);
        assertSame(newContact, service.getContact("2"));
    }
 
    @Test
    void testAddNullContactRejected() {
        assertThrows(IllegalArgumentException.class, () -> service.addContact(null));
    }
 
    @Test
    void testAddDuplicateIdRejected() {
        Contact original = service.getContact("1");
        assertThrows(IllegalArgumentException.class,
            () -> service.addContact(new Contact("1", "Amy", "Lee", "5559876543", "9 Elm St")));
        // The original contact is still the one stored
        assertSame(original, service.getContact("1"));
    }
 
    @Test
    void testGetUnknownIdReturnsNull() {
        assertNull(service.getContact("99"));
    }
 
    // ---- Delete ----
 
    @Test
    void testDeleteContact() {
        service.deleteContact("1");
        assertNull(service.getContact("1"));
    }
 
    @Test
    void testDeleteUnknownIdRejected() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("99"));
    }
 
    // ---- Update first name ----
 
    @Test
    void testUpdateFirstNameOnly() {
        service.updateFirstName("1", "Jane");
        Contact updated = service.getContact("1");
        assertEquals("Jane", updated.getFirstName());
        // The other fields are not affected
        assertEquals("Smith", updated.getLastName());
        assertEquals("5551234567", updated.getPhone());
        assertEquals("123 Main Street", updated.getAddress());
    }
 
    @Test
    void testUpdateFirstNameNullRejected() {
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("1", null));
        assertEquals("John", service.getContact("1").getFirstName());
    }
 
    @Test
    void testUpdateFirstNameElevenCharactersRejected() {
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("1", "F".repeat(11)));
        assertEquals("John", service.getContact("1").getFirstName());
    }
 
    @Test
    void testUpdateFirstNameUnknownIdRejected() {
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("99", "Jane"));
    }
 
    // ---- Update last name ----
 
    @Test
    void testUpdateLastNameOnly() {
        service.updateLastName("1", "Doe");
        Contact updated = service.getContact("1");
        assertEquals("John", updated.getFirstName());
        assertEquals("Doe", updated.getLastName());
        assertEquals("5551234567", updated.getPhone());
        assertEquals("123 Main Street", updated.getAddress());
    }
 
    @Test
    void testUpdateLastNameNullRejected() {
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("1", null));
        assertEquals("Smith", service.getContact("1").getLastName());
    }
 
    @Test
    void testUpdateLastNameElevenCharactersRejected() {
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("1", "L".repeat(11)));
        assertEquals("Smith", service.getContact("1").getLastName());
    }
 
    @Test
    void testUpdateLastNameUnknownIdRejected() {
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("99", "Doe"));
    }
 
    // ---- Update phone ----
 
    @Test
    void testUpdatePhoneOnly() {
        service.updatePhone("1", "1112223333");
        Contact updated = service.getContact("1");
        assertEquals("John", updated.getFirstName());
        assertEquals("Smith", updated.getLastName());
        assertEquals("1112223333", updated.getPhone());
        assertEquals("123 Main Street", updated.getAddress());
    }
 
    @Test
    void testUpdatePhoneNullRejected() {
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("1", null));
        assertEquals("5551234567", service.getContact("1").getPhone());
    }
 
    @Test
    void testUpdatePhoneInvalidRejected() {
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("1", "123"));
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("1", "12345abcde"));
        assertEquals("5551234567", service.getContact("1").getPhone());
    }
 
    @Test
    void testUpdatePhoneUnknownIdRejected() {
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("99", "1112223333"));
    }
 
    // ---- Update address ----
 
    @Test
    void testUpdateAddressOnly() {
        service.updateAddress("1", "456 Oak Ave");
        Contact updated = service.getContact("1");
        assertEquals("John", updated.getFirstName());
        assertEquals("Smith", updated.getLastName());
        assertEquals("5551234567", updated.getPhone());
        assertEquals("456 Oak Ave", updated.getAddress());
    }
 
    @Test
    void testUpdateAddressNullRejected() {
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("1", null));
        assertEquals("123 Main Street", service.getContact("1").getAddress());
    }
 
    @Test
    void testUpdateAddressThirtyOneCharactersRejected() {
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("1", "A".repeat(31)));
        assertEquals("123 Main Street", service.getContact("1").getAddress());
    }
 
    @Test
    void testUpdateAddressUnknownIdRejected() {
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("99", "456 Oak Ave"));
    }
}

