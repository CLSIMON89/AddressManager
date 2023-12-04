package cs.AddressBookManager;


import javafx.beans.property.SimpleStringProperty;

public class AddressRecord {

    public final SimpleStringProperty FirstName;
    public final SimpleStringProperty LastName;
    public final SimpleStringProperty EmailAddress;
    public final SimpleStringProperty PhoneNumber;

    public String getFirstName() {
        return FirstName.get();
    }

    public String getLastName() {
        return LastName.get();
    }

    public String getEmailAddress() {
        return EmailAddress.get();
    }

    public String getPhoneNumber() {
        return PhoneNumber.get();
    }

    public String firstName;
    public String lastName;
    public String emailAddress;
    public String phoneNumber;
    public String recordType;
    public String searchKey;

    public AddressRecord() {
        this.FirstName = new SimpleStringProperty();
        this.LastName = new SimpleStringProperty();
        this.EmailAddress = new SimpleStringProperty();
        this.PhoneNumber = new SimpleStringProperty();
    }

    public AddressRecord(String fn, String ln, String email, String phone) {
        this.firstName = fn;
        this.lastName = ln;
        this.emailAddress = email;
        this.phoneNumber = phone;
        this.recordType = "";

        this.FirstName = new SimpleStringProperty(fn);
        this.LastName = new SimpleStringProperty(ln);
        this.EmailAddress = new SimpleStringProperty(email);
        this.PhoneNumber = new SimpleStringProperty(phone);

    }

    public AddressRecord(String fn, String ln, String email, String phone, String rType) {
        this.firstName = fn;
        this.lastName = ln;
        this.emailAddress = email;
        this.phoneNumber = phone;
        this.recordType = rType;

        this.FirstName = new SimpleStringProperty(fn);
        this.LastName = new SimpleStringProperty(ln);
        this.EmailAddress = new SimpleStringProperty(email);
        this.PhoneNumber = new SimpleStringProperty(phone);
    }

    public AddressRecord(String fn, String ln, String rtype, String sKey, String email, String phone) {
        this.firstName = fn;
        this.lastName = ln;
        this.emailAddress = email;
        this.phoneNumber = phone;
        this.recordType = rtype;
        this.searchKey = sKey;

        this.FirstName = new SimpleStringProperty(fn);
        this.LastName = new SimpleStringProperty(ln);
        this.EmailAddress = new SimpleStringProperty(email);
        this.PhoneNumber = new SimpleStringProperty(phone);
    }

    public AddressRecord(String fn, String ln) {
        this.firstName = fn;
        this.lastName = ln;
        this.emailAddress = "";
        this.phoneNumber = "";
        this.recordType = "";

        this.FirstName = new SimpleStringProperty(fn);
        this.LastName = new SimpleStringProperty(ln);
        this.EmailAddress = new SimpleStringProperty();
        this.PhoneNumber = new SimpleStringProperty();
    }

    public void SetFirstName(String fname) {
        this.firstName = fname;
    }

    public void SetLastName(String lname) {
        this.lastName = lname;
    }

    public void SetEmailAddress(String email) {
        this.emailAddress = email;
    }

    public void SetPhoneNumber(String phone) {
        this.phoneNumber = phone;
    }

    public String toString() {
        return (String.format("%s, %-10s\tEmail: %25s \tPhone: %15s\n", this.lastName, this.firstName,
                this.emailAddress, this.phoneNumber));
    }

    public String Serialize() {
        return (String.format("%s\t%s\t%s\t%s\t\t\t\t\t%s\t\t\t\t\t\t\t\t\t\t\t\t\t\t\n",
                this.firstName + " " + this.lastName, this.recordType, "ABC", this.phoneNumber, this.emailAddress));
    }
}
