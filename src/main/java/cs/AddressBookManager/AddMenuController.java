package cs.AddressBookManager;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;

public class AddMenuController implements Initializable {

    HelpController editHelpController = new HelpController();
    DisplayFileController displayFileController = new DisplayFileController();
    AddressBook editAddressBook = new AddressBook();
    // initialize all FXML items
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
    RadioButton radioFax = new RadioButton();
    @FXML
    RadioButton radioPhone = new RadioButton();
    @FXML
    Button editMenuHelp = new Button();

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        ToggleGroup group = new ToggleGroup();
        // set toggle group for radio buttons
        radioFax.setToggleGroup(group);
        radioPhone.setToggleGroup(group);
        // set values
        fnameBox.setText("");
        lnameBox.setText("");
        emailBox.setText("");
        phnumberBox.setText("");
        editAddressBook = AddressBook.MakeDeepCopy(App.myAddressBook);
    }

    @FXML
    private void handleHelpEdit() throws IOException {
        // help button set to pull up Edit portion of help screen
        App.generateHelpWindow("edit");
    }

    @FXML
    private void handleAddButton() {
        if (!(fnameBox.getText().equals("")) && !(lnameBox.getText().equals("")) && !(emailBox.getText().equals(""))
                && !(phnumberBox.getText().equals(""))) {
            AddressRecord userRecord = new AddressRecord(fnameBox.getText(),
                    lnameBox.getText(), emailBox.getText(), phnumberBox.getText());
            // radioboxes
            if (radioFax.isSelected()) {
                userRecord.recordType = "fax";
            } else {
                userRecord.recordType = "phone";
            }

            // clear inputs for fresh entry
            fnameBox.setText("");
            lnameBox.setText("");
            emailBox.setText("");
            phnumberBox.setText("");
            // add record to addressbook
            editAddressBook.addressRecords.add(userRecord);
            displayFileController.refreshEditedRecord(userRecord, -1);
        }
    }

    @FXML
    private void handleDoneButton() throws IOException {
        // if editAddressBook != null, copy out to App.addressbook
        if (editAddressBook.addressRecords.size() > 0) {
            App.myAddressBook = AddressBook.MakeDeepCopy(editAddressBook);
            // send editAddressBook to the DisplayFileController to add to view
        }
        handleCancelButton(); // should be ok to call after we send info to view...maybe?
    }

    @FXML
    private void handleCancelButton() throws IOException {
        // clears anything in the array and returns to display
        editAddressBook.addressRecords.clear();
        App.setRoot("displayFile");
    }

}
