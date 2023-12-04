package cs.AddressBookManager;


import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class AddressBook {
    public ArrayList<AddressRecord> addressRecords; // made this public temporarily for easy testing
    private String outputFileName; // Not Used yet

    public AddressBook() {
        addressRecords = new ArrayList<AddressRecord>();
    }

    public AddressBook(String inputFileName) {
            this.outputFileName = inputFileName;
            
            try {
                BufferedReader inFileReader = Files.newBufferedReader(Path.of(inputFileName));
                String line;
                String[] addA;

                // Burn the first line (header)
                inFileReader.readLine();

                // Loop through file records, populate list of AddressRecords
                while ((line = inFileReader.readLine()) != null) {
                    addA = line.split("\\t"); // split line on tab

                    // split [0] again for first name and last name
                    String firstName = addA[0].split(" ")[0];
                    String lastName = addA[0].split(" ")[1];
                    // set type as [1]
                    String recordType = addA[1];
                    // set searchkey to [2]
                    String searchKey = addA[2];
                    // set email to [8]
                    String eMail = addA[8];
                    // set phone number to [3]
                    String phoneNumber = addA[3];
                    //
                    this.addressRecords
                            .add(new AddressRecord(firstName, lastName, recordType, searchKey, eMail, phoneNumber));
                }
                inFileReader.close();

            } catch (IOException e) {
                System.out.printf("Error reading from file. Unable to open address book, %s.\n", inputFileName);
                System.out.printf("Exception Details: %s\n", e.toString());
            }
        }

    

    public Integer numberofAddresses() {
        return addressRecords.size();
    }

    public void Add(AddressRecord recordToAdd) {
        addressRecords.add(recordToAdd);
    }

    

    public void SetFileName(String fName) {
        this.outputFileName = fName;
    }

    public String GetFileName() {
        return this.outputFileName;
    }

    public static AddressBook MakeDeepCopy(AddressBook origin) {

        AddressBook temp = new AddressBook();

        temp.SetFileName(origin.GetFileName());

        for (int i = 0; i < origin.numberofAddresses(); i++) {
            temp.Add(origin.addressRecords.get(i));
        }

        return temp;
    }

    public String toString() {
        if(addressRecords.size() == 0)
        { 
            return String.format("\nAddress Book is Currently Empty.\n");
        }
        StringBuilder str = new StringBuilder();
        for (int i = 0; i < addressRecords.size(); i++) {
            str.append(String.format("%s", addressRecords.get(i).toString()));
        }
        return str.toString();
    }

    public String toString(Boolean useLineNumbers) {
        if(addressRecords.size() == 0)
        { 
            return String.format("\nAddress Book is Currently Empty.\n");
        }
        StringBuilder str = new StringBuilder();
        for (int i = 0; i < addressRecords.size(); i++) {
            str.append(String.format("%2d\t%s", i + 1, addressRecords.get(i).toString()));
        }
        return str.toString();
    }

    public Boolean toFile() {
        String fileHeader = "Abbreviated name	Destination type	Search key	Fax: Fax number	SIP Fax: Fax number	IP Address Fax: IP address	IP Address Fax: Port Number	Internet Fax: Internet Fax address	E-Mail: E-Mail Address	SMB: Host Address	SMB: File Path	SMB: User ID	SMB: Password	FTP: Host Address	FTP: File Path	FTP: Port Number	FTP: User ID	FTP: Password	WebDAV: Host Address	WebDAV: File Path	WebDAV: Port Number	WebDAV: User ID	WebDAV: Password	User box：User box Name\n";

        StringBuilder outputString = new StringBuilder(fileHeader);
        addressRecords.forEach((s) -> outputString.append(s.Serialize()));
        BufferedWriter outFileWriter;

        try {
            outFileWriter = Files.newBufferedWriter(Path.of(this.outputFileName));
            outFileWriter.write(outputString.toString());
            outFileWriter.close();
            return true;
        } catch (Exception e) {
            System.out.printf("Unable to Write AddressBook to File.\nException Details: %s\n", e.toString());
            return false;
        }
    }
}
