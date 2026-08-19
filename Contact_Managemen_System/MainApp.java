import java.util.ArrayList;
import java.util.Scanner;

// ======================================================
// 1. ABSTRACT CLASS - PERSON
// ======================================================

abstract class Person {

    // Encapsulation
    private String name;
    private int age;

    // Static variable
    static String applicationName;

    // Static block
    static {
        applicationName = "Contact Management System";
        System.out.println("Static block in Person executed.");
    }

    // Constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Setter for name
    public void setName(String name) {
        this.name = name;
    }

    // Getter for age
    public int getAge() {
        return age;
    }

    // Setter for age
    public void setAge(int age) {
        this.age = age;
    }

    // Abstract method
    public abstract String getDetails();
}

// ======================================================
// 2. ADDRESS CLASS
// Composition will be used with Contact
// ======================================================

class Address {

    private String city;
    private String state;
    private String pincode;

    // Constructor
    public Address(String city, String state, String pincode) {
        this.city = city;
        this.state = state;
        this.pincode = pincode;
    }

    // Getters and Setters

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    // toString()
    @Override
    public String toString() {
        return city + ", " + state + " - " + pincode;
    }
}

// ======================================================
// 3. CONTACT CLASS
// ======================================================

class Contact extends Person {

    private String phoneNumber;
    private String email;
    private Address address;

    // ==================================================
    // INNER CLASS
    // ==================================================

    class PhoneDetails {

        private String phoneType;

        public PhoneDetails(String phoneType) {
            this.phoneType = phoneType;
        }

        public String getPhoneType() {
            return phoneType;
        }

        public void setPhoneType(String phoneType) {
            this.phoneType = phoneType;
        }

        @Override
        public String toString() {
            return "Phone Type: " + phoneType;
        }
    }

    // ==================================================
    // CONSTRUCTOR
    // ==================================================

    public Contact(
            String name,
            int age,
            String phoneNumber,
            String email,
            Address address) {

        // Calling parent class constructor
        super(name, age);

        this.phoneNumber = phoneNumber;
        this.email = email;
        this.address = address;
    }

    // ==================================================
    // COPY CONSTRUCTOR
    // ==================================================

    public Contact(Contact c) {

        super(c.getName(), c.getAge());

        this.phoneNumber = c.phoneNumber;
        this.email = c.email;
        this.address = c.address;
    }

    // ==================================================
    // GETTERS AND SETTERS
    // ==================================================

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    // ==================================================
    // METHOD OVERRIDING
    // ==================================================

    @Override
    public String getDetails() {

        return "Name: " + getName()
                + ", Age: " + getAge()
                + ", Phone: " + phoneNumber
                + ", Email: " + email
                + ", Address: " + address;
    }

    // ==================================================
    // toString()
    // ==================================================

    @Override
    public String toString() {
        return getDetails();
    }

    // ==================================================
    // equals()
    // ==================================================

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Contact)) {
            return false;
        }

        Contact c = (Contact) obj;

        return phoneNumber.equals(c.phoneNumber);
    }
}

// ======================================================
// 4. PERSONAL CONTACT
// INHERITANCE
// ======================================================

class PersonalContact extends Contact {

    private String relationship;

    public PersonalContact(
            String name,
            int age,
            String phoneNumber,
            String email,
            Address address,
            String relationship) {

        super(
                name,
                age,
                phoneNumber,
                email,
                address);

        this.relationship = relationship;
    }

    public String getRelationship() {
        return relationship;
    }

    public void setRelationship(String relationship) {
        this.relationship = relationship;
    }

    // Method overriding
    @Override
    public String getDetails() {

        return super.getDetails()
                + ", Relationship: " + relationship;
    }
}

// ======================================================
// 5. BUSINESS CONTACT
// INHERITANCE
// ======================================================

class BusinessContact extends Contact {

    private String companyName;
    private String designation;

    public BusinessContact(
            String name,
            int age,
            String phoneNumber,
            String email,
            Address address,
            String companyName,
            String designation) {

        super(
                name,
                age,
                phoneNumber,
                email,
                address);

        this.companyName = companyName;
        this.designation = designation;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    // Method overriding
    @Override
    public String getDetails() {

        return super.getDetails()
                + ", Company: " + companyName
                + ", Designation: " + designation;
    }
}

// ======================================================
// 6. CONTACT OPERATIONS INTERFACE
// ======================================================

interface ContactOperations {

    void addContact(Contact c)
            throws InvalidContactException;

    void updateContact(Contact c);

    void deleteContact(String phoneNumber);

    Contact fetchContact(String phoneNumber);

    void displayContacts();
}

// ======================================================
// 7. SOCIAL ACTIVITIES INTERFACE
// ======================================================

interface SocialActivities {

    void callContact();

    void sendMessage();

    // Default interface method
    default void log(String message) {

        System.out.println("LOG: " + message);
    }
}

// ======================================================
// 8. CONTACT MANAGER
// ======================================================

class ContactManager
        implements ContactOperations, SocialActivities {

    // Static counter
    private static int contactCount = 0;

    // Final constant
    public static final String APPLICATION_NAME = "CONTACT MANAGER";

    // ArrayList to store contacts
    private ArrayList<Contact> contacts;

    // Constructor
    public ContactManager() {

        contacts = new ArrayList<>();
    }

    // ==================================================
    // METHOD OVERLOADING - VERSION 1
    // ==================================================

    public void addContact(
            String name,
            int age,
            String phoneNumber,
            String email,
            Address address)
            throws InvalidContactException {

        Contact c = new Contact(
                name,
                age,
                phoneNumber,
                email,
                address);

        addContact(c);
    }

    // ==================================================
    // METHOD OVERLOADING - VERSION 2
    // ==================================================

    @Override
    public void addContact(Contact c)
            throws InvalidContactException {

        // Check null
        if (c == null) {

            throw new InvalidContactException(
                    "Contact cannot be null.");
        }

        // Check name
        if (c.getName() == null
                || c.getName().trim().isEmpty()) {

            throw new InvalidContactException(
                    "Name cannot be empty.");
        }

        // Check phone number
        if (c.getPhoneNumber() == null
                || c.getPhoneNumber().length() != 10) {

            throw new InvalidContactException(
                    "Phone number must contain 10 digits.");
        }

        // Check duplicate phone number
        if (fetchContact(c.getPhoneNumber()) != null) {

            throw new InvalidContactException(
                    "Phone number already exists.");
        }

        // Add contact
        contacts.add(c);

        // Increase counter
        contactCount++;

        // Log message
        log("Contact inserted: " + c.getName());
    }

    // ==================================================
    // UPDATE CONTACT
    // ==================================================

    @Override
    public void updateContact(Contact c) {

        Contact existing = fetchContact(c.getPhoneNumber());

        if (existing != null) {

            existing.setEmail(c.getEmail());

            log("Contact updated: "
                    + existing.getName());

        } else {

            System.out.println(
                    "Contact not found.");
        }
    }

    // ==================================================
    // DELETE CONTACT
    // ==================================================

    @Override
    public void deleteContact(String phoneNumber) {

        Contact existing = fetchContact(phoneNumber);

        if (existing != null) {

            contacts.remove(existing);

            contactCount--;

            log("Contact deleted: "
                    + existing.getName());

        } else {

            System.out.println(
                    "Contact not found.");
        }
    }

    // ==================================================
    // SEARCH / FETCH CONTACT
    // ==================================================

    @Override
    public Contact fetchContact(String phoneNumber) {

        for (Contact c : contacts) {

            if (c.getPhoneNumber()
                    .equals(phoneNumber)) {

                return c;
            }
        }

        return null;
    }

    // ==================================================
    // DISPLAY ALL CONTACTS
    // ==================================================

    @Override
    public void displayContacts() {

        if (contacts.isEmpty()) {

            System.out.println(
                    "No contacts available.");

            return;
        }

        System.out.println(
                "\n========== CONTACT LIST ==========");

        for (Contact c : contacts) {

            System.out.println(c);

            System.out.println(
                    "--------------------------------");
        }
    }

    // ==================================================
    // STATIC METHOD
    // ==================================================

    public static int getContactCount() {

        return contactCount;
    }

    // ==================================================
    // SOCIAL ACTIVITIES
    // ==================================================

    @Override
    public void callContact() {

        System.out.println(
                "Calling contact...");
    }

    @Override
    public void sendMessage() {

        System.out.println(
                "Sending message...");
    }
}

// ======================================================
// 9. CUSTOM EXCEPTION
// ======================================================

class InvalidContactException extends Exception {

    public InvalidContactException(String message) {

        super(message);
    }
}

// ======================================================
// 10. MAIN CLASS
// ======================================================

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ContactManager manager = new ContactManager();

        while (true) {

            System.out.println(
                    "\n================================");

            System.out.println(
                    "     CONTACT MANAGEMENT SYSTEM");

            System.out.println(
                    "================================");

            System.out.println(
                    "1. Add Personal Contact");

            System.out.println(
                    "2. Add Business Contact");

            System.out.println(
                    "3. Display All Contacts");

            System.out.println(
                    "4. Search Contact");

            System.out.println(
                    "5. Update Contact Email");

            System.out.println(
                    "6. Delete Contact");

            System.out.println(
                    "7. Contact Count");

            System.out.println(
                    "8. Call Contact");

            System.out.println(
                    "9. Send Message");

            System.out.println(
                    "10. Exit");

            System.out.print(
                    "Enter your choice: ");

            int choice = sc.nextInt();

            sc.nextLine();

            try {

                switch (choice) {

                    // ==================================
                    // ADD PERSONAL CONTACT
                    // ==================================

                    case 1:

                        System.out.print(
                                "Enter name: ");

                        String name = sc.nextLine();

                        System.out.print(
                                "Enter age: ");

                        int age = sc.nextInt();

                        sc.nextLine();

                        System.out.print(
                                "Enter phone number: ");

                        String phone = sc.nextLine();

                        System.out.print(
                                "Enter email: ");

                        String email = sc.nextLine();

                        System.out.print(
                                "Enter city: ");

                        String city = sc.nextLine();

                        System.out.print(
                                "Enter state: ");

                        String state = sc.nextLine();

                        System.out.print(
                                "Enter pincode: ");

                        String pincode = sc.nextLine();

                        System.out.print(
                                "Enter relationship: ");

                        String relationship = sc.nextLine();

                        Address address = new Address(
                                city,
                                state,
                                pincode);

                        PersonalContact pc = new PersonalContact(
                                name,
                                age,
                                phone,
                                email,
                                address,
                                relationship);

                        manager.addContact(pc);

                        System.out.println(
                                "Personal contact added successfully.");

                        break;

                    // ==================================
                    // ADD BUSINESS CONTACT
                    // ==================================

                    case 2:

                        System.out.print(
                                "Enter name: ");

                        name = sc.nextLine();

                        System.out.print(
                                "Enter age: ");

                        age = sc.nextInt();

                        sc.nextLine();

                        System.out.print(
                                "Enter phone number: ");

                        phone = sc.nextLine();

                        System.out.print(
                                "Enter email: ");

                        email = sc.nextLine();

                        System.out.print(
                                "Enter city: ");

                        city = sc.nextLine();

                        System.out.print(
                                "Enter state: ");

                        state = sc.nextLine();

                        System.out.print(
                                "Enter pincode: ");

                        pincode = sc.nextLine();

                        System.out.print(
                                "Enter company name: ");

                        String company = sc.nextLine();

                        System.out.print(
                                "Enter designation: ");

                        String designation = sc.nextLine();

                        address = new Address(
                                city,
                                state,
                                pincode);

                        BusinessContact bc = new BusinessContact(
                                name,
                                age,
                                phone,
                                email,
                                address,
                                company,
                                designation);

                        manager.addContact(bc);

                        System.out.println(
                                "Business contact added successfully.");

                        break;

                    // ==================================
                    // DISPLAY CONTACTS
                    // ==================================

                    case 3:

                        manager.displayContacts();

                        break;

                    // ==================================
                    // SEARCH CONTACT
                    // ==================================

                    case 4:

                        System.out.print(
                                "Enter phone number: ");

                        phone = sc.nextLine();

                        Contact found = manager.fetchContact(phone);

                        if (found != null) {

                            System.out.println(
                                    "\nContact Found:");

                            System.out.println(found);

                        } else {

                            System.out.println(
                                    "Contact not found.");
                        }

                        break;

                    // ==================================
                    // UPDATE CONTACT
                    // ==================================

                    case 5:

                        System.out.print(
                                "Enter phone number: ");

                        phone = sc.nextLine();

                        Contact existing = manager.fetchContact(phone);

                        if (existing != null) {

                            System.out.print(
                                    "Enter new email: ");

                            String newEmail = sc.nextLine();

                            existing.setEmail(newEmail);

                            manager.updateContact(existing);

                        } else {

                            System.out.println(
                                    "Contact not found.");
                        }

                        break;

                    // ==================================
                    // DELETE CONTACT
                    // ==================================

                    case 6:

                        System.out.print(
                                "Enter phone number: ");

                        phone = sc.nextLine();

                        manager.deleteContact(phone);

                        break;

                    // ==================================
                    // CONTACT COUNT
                    // ==================================

                    case 7:

                        System.out.println(
                                "Total Contacts: "
                                        + ContactManager
                                                .getContactCount());

                        break;

                    // ==================================
                    // CALL CONTACT
                    // ==================================

                    case 8:

                        manager.callContact();

                        break;

                    // ==================================
                    // SEND MESSAGE
                    // ==================================

                    case 9:

                        manager.sendMessage();

                        break;

                    // ==================================
                    // EXIT
                    // ==================================

                    case 10:

                        System.out.println(
                                "Thank you for using "
                                        + "Contact Management System.");

                        sc.close();

                        return;

                    // ==================================
                    // INVALID CHOICE
                    // ==================================

                    default:

                        System.out.println(
                                "Invalid choice.");
                }

            } catch (InvalidContactException e) {

                System.out.println(
                        "ERROR: " + e.getMessage());
            }
        }
    }
}