import static org.junit.jupiter.api.Assertions.*;
 
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
 
public class ContactTest {
    private Contact contact;
 
    @BeforeEach
    void setUp() {
        contact = new Contact("1", "John", "Smith", "5551234567", "123 Main");
    }
 
    // ---- Constructor: valid values and exact limits ----
 
    @Test
    void testValidContact() {
        Contact validContact = new Contact("1234567890", "John", "Smith", "5551234567", "123 Main Street");
        assertEquals("1234567890", validContact.getContactId());
        assertEquals("John", validContact.getFirstName());
        assertEquals("Smith", validContact.getLastName());
        assertEquals("5551234567", validContact.getPhone());
        assertEquals("123 Main Street", validContact.getAddress());
    }
 
    @Test
    void testFirstNameTenCharactersAccepted() {
        String ten = "F".repeat(10);
        assertEquals(ten, new Contact("1", ten, "Smith", "5551234567", "123 Main").getFirstName());
    }
 
    @Test
    void testLastNameTenCharactersAccepted() {
        String ten = "L".repeat(10);
        assertEquals(ten, new Contact("1", "John", ten, "5551234567", "123 Main").getLastName());
    }
 
    @Test
    void testAddressThirtyCharactersAccepted() {
        String thirty = "A".repeat(30);
        assertEquals(thirty, new Contact("1", "John", "Smith", "5551234567", thirty).getAddress());
    }
 
    // ---- Constructor: invalid values ----
 
    @Test
    void testContactIdNullRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Contact(null, "John", "Smith", "5551234567", "123 Main"));
    }
 
    @Test
    void testContactIdElevenCharactersRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("12345678901", "John", "Smith", "5551234567", "123 Main"));
    }
 
    @Test
    void testConstructorFirstNameNullRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", null, "Smith", "5551234567", "123 Main"));
    }
 
    @Test
    void testConstructorFirstNameElevenCharactersRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "F".repeat(11), "Smith", "5551234567", "123 Main"));
    }
 
    @Test
    void testConstructorLastNameNullRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "John", null, "5551234567", "123 Main"));
    }
 
    @Test
    void testConstructorLastNameElevenCharactersRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "John", "L".repeat(11), "5551234567", "123 Main"));
    }
 
    @Test
    void testConstructorPhoneNullRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "John", "Smith", null, "123 Main"));
    }
 
    @Test
    void testConstructorPhoneNineDigitsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "John", "Smith", "555123456", "123 Main"));
    }
 
    @Test
    void testConstructorPhoneElevenDigitsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "John", "Smith", "55512345678", "123 Main"));
    }
 
    @Test
    void testConstructorPhoneNonDigitRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "John", "Smith", "555123456a", "123 Main"));
    }
 
    @Test
    void testConstructorAddressNullRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "John", "Smith", "5551234567", null));
    }
 
    @Test
    void testConstructorAddressThirtyOneCharactersRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "John", "Smith", "5551234567", "A".repeat(31)));
    }
 
    // ---- Setters: valid values ----
 
    @Test
    void testSetFirstNameValid() {
        contact.setFirstName("Jane");
        assertEquals("Jane", contact.getFirstName());
    }
 
    @Test
    void testSetLastNameValid() {
        contact.setLastName("Doe");
        assertEquals("Doe", contact.getLastName());
    }
 
    @Test
    void testSetPhoneValid() {
        contact.setPhone("1112223333");
        assertEquals("1112223333", contact.getPhone());
    }
 
    @Test
    void testSetAddressValid() {
        contact.setAddress("456 Oak Ave");
        assertEquals("456 Oak Ave", contact.getAddress());
    }
 
    // ---- Setters: invalid values (original value must be unchanged) ----
 
    @Test
    void testSetFirstNameNullRejected() {
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(null));
        assertEquals("John", contact.getFirstName());
    }
 
    @Test
    void testSetFirstNameElevenCharactersRejected() {
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName("F".repeat(11)));
        assertEquals("John", contact.getFirstName());
    }
 
    @Test
    void testSetLastNameNullRejected() {
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName(null));
        assertEquals("Smith", contact.getLastName());
    }
 
    @Test
    void testSetLastNameElevenCharactersRejected() {
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName("L".repeat(11)));
        assertEquals("Smith", contact.getLastName());
    }
 
    @Test
    void testSetPhoneNullRejected() {
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone(null));
        assertEquals("5551234567", contact.getPhone());
    }
 
    @Test
    void testSetPhoneWrongLengthRejected() {
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("123456789"));
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("12345678901"));
        assertEquals("5551234567", contact.getPhone());
    }
 
    @Test
    void testSetPhoneNonDigitRejected() {
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("12345abcde"));
        assertEquals("5551234567", contact.getPhone());
    }
 
    @Test
    void testSetAddressNullRejected() {
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress(null));
        assertEquals("123 Main", contact.getAddress());
    }
 
    @Test
    void testSetAddressThirtyOneCharactersRejected() {
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress("A".repeat(31)));
        assertEquals("123 Main", contact.getAddress());
    }
}
