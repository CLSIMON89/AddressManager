package cs.AddressBookManager;


import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;

public class EditController implements Initializable {
    HelpController editHelpController = new HelpController();
    DisplayFileController displayFileController = new DisplayFileController();
    private AddressBook editAddressBook = new AddressBook();
    private AddressRecord editRecord;
    private int editIndex;

    @FXML
    TextField fnameBox = new TextField();
    @FXML
    TextField lnameBox = new TextField();
    @FXML
    TextField emailBox = new TextField();
    @FXML
    TextField phnumberBox = new TextField();
    @FXML
    Button addButton = new Button();
    @FXML
    Button doneButton = new Button();
    @FXML
    Button cancelButton = new Button();
    @FXML
    Button editHelpMenuItem = new Button();
    @FXML
    RadioButton radioFax = new RadioButton();
    @FXML
    RadioButton radioPhone = new RadioButton();

    ToggleGroup group = new ToggleGroup();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // set radio buttons
        radioFax.setToggleGroup(group);
        radioPhone.setToggleGroup(group);

        Platform.runLater(() -> {
            fnameBox.setText(editRecord.getFirstName());
            lnameBox.setText(editRecord.getLastName());
            emailBox.setText(editRecord.getEmailAddress());
            phnumberBox.setText(editRecord.getPhoneNumber());

        });

    }

    // setters
    public void setEditAddressBook(AddressBook editAddressBook) {
        this.editAddressBook = editAddressBook;
    }

    public void setEditRecord(AddressRecord editRecord) {
        this.editRecord = editRecord;
        fnameBox.setText(editRecord.getFirstName());
        lnameBox.setText(editRecord.getLastName());
        emailBox.setText(editRecord.getEmailAddress());
        phnumberBox.setText(editRecord.getPhoneNumber());
    }

    @FXML
    private void handleHelpEdit() throws IOException {
        // help button
        App.generateHelpWindow("edit");
    }

    @FXML
    private void handleAddButton() throws IOException { // accept changes
        editRecord.SetFirstName(fnameBox.getText());
        editRecord.SetLastName(lnameBox.getText());
        editRecord.SetEmailAddress(emailBox.getText());
        editRecord.SetPhoneNumber(phnumberBox.getText());

        if (radioFax.isSelected()) {
            editRecord.recordType = "fax";
        } else {
            editRecord.recordType = "phone";
        }
        editAddressBook.Add(editRecord);
        displayFileController.refreshEditedRecord(editRecord, displayFileController.getTableRecords().indexOf(editRecord));
        App.setRoot("displayFile");
    }

    @FXML
    private void handleCancelButton() throws IOException {
        // clear changes, return to display
        editAddressBook.addressRecords.clear();
        App.setRoot("displayFile");
    }

    public void setRecordToEdit(AddressRecord r, int i) {
        this.editRecord = r;
        this.editIndex = i;
    }
}
