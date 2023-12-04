package cs.AddressBookManager;


import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class DisplayFileController implements Initializable {
    // initialize controller and current addressbook
    HelpController editHelpController = new HelpController();
    AddressBook displayedAddressBook = new AddressBook();
    // create OL for records to display
    public final ObservableList<AddressRecord> tableRecords = FXCollections.observableArrayList();
    // initialize FXML elements
    @FXML
    Button editHelpMenuItem = new Button();
    @FXML
    Button addButton = new Button();
    @FXML
    Button editButton = new Button();
    @FXML
    Button deleteButton = new Button();
    @FXML
    Button cancelButton = new Button();
    @FXML
    Button saveButton = new Button();
    @FXML
    TableView<AddressRecord> tableAddressBook = new TableView<>();
    AddressRecord selectedRecord;
    int selectedIndex;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // thinking outloud: if addressbook is blank, do nothing
        // otherwise, load the addressbook in the listview

        tableAddressBook.setRowFactory((TableView<AddressRecord> tv) -> {
            // if selection is not empty, set record to selected record
            TableRow<AddressRecord> row = new TableRow<>();
            row.setOnMouseClicked(clickEvent -> {
                if ((clickEvent.getClickCount() == 1) && (!row.isEmpty())) {
                    // single click to select
                    this.selectedRecord = row.getItem();
                    this.selectedIndex = tableRecords.indexOf(this.selectedRecord);
                } else if ((clickEvent.getClickCount() == 2) && (!row.isEmpty())) {
                    // double to select and open edit
                    this.selectedRecord = row.getItem();
                    this.selectedIndex = tableRecords.indexOf(this.selectedRecord);
                    handleEditButton();
                }
            });
            return row;
        });
        if (App.myAddressBook.addressRecords.size() > 0 && tableRecords.size() == 0) {
            System.out.println(App.myAddressBook.toString());
            App.myAddressBook.addressRecords.forEach((record) -> {
                tableRecords.add(record);
            });
        }
        Platform.runLater(() -> {
            tableAddressBook.refresh();
        });
    }

    @FXML
    private void handleAddButton() {
        try {
            // opens addmenu.fxml
            App.setRoot("addMenu");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleEditButton() {
        // if selection is not null, open edit with passed in values
        try {
            if (this.selectedRecord != null) {
                App.setEditRoot(this.selectedRecord, selectedIndex);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleDeleteButton() {
        // select from table then yeet
        if (selectedRecord != null) {
            tableRecords.remove(selectedRecord);
            tableAddressBook.refresh();
        }
    }

    @FXML
    private void handleCancelButton() throws IOException {
        // clear any changes, return to display
        displayedAddressBook.addressRecords.clear();
        App.setRoot("displayFile");
    }

    public ObservableList<AddressRecord> getTableRecords() {
        // getter
        return this.tableRecords;
    }

    @FXML
    private void handleEditHelp(Event e) throws IOException {
        App.generateHelpWindow("edit");
    }

    @FXML
    private void handleSaveButton() throws IOException {
        
        // to open file, initialize chooser
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save File");
        fileChooser.setInitialDirectory(new java.io.File("."));
        // set default name
        fileChooser.setInitialFileName("addressbook.txt");
        FileChooser.ExtensionFilter extFilter = new FileChooser.ExtensionFilter("Text files (*.txt)", "*.txt");
        fileChooser.getExtensionFilters().add(extFilter);
        Stage filePickerStage = new Stage();
        java.io.File selectedFile = fileChooser.showSaveDialog(filePickerStage);
        // if file is not empty, save to path
        if (selectedFile != null) {
            AddressBook temp = new AddressBook();
            
            tableRecords.forEach((r)-> temp.Add(r));
            
            App.myAddressBook = AddressBook.MakeDeepCopy(temp);
            String filePath = selectedFile.getAbsolutePath();
            // TO DO remove test string
            // System.out.println("Selected file: " + filePath);
            App.myAddressBook.SetFileName(filePath);
            App.myAddressBook.toFile();
            App.setRoot("mainMenu");

        }
    }

    @FXML
    private void handleExitButton() throws IOException {
        // TO DO not exactly sure if this is right
        // if displayed addressbook == OG address book, prompt are you sure
        if (App.myAddressBook.equals(tableAddressBook)) {
            App.setRoot("mainMenu");
        } else {
            showConfirmationDialog();
        }
    }

    private void showConfirmationDialog() throws IOException {
        // new dialog box
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Confirmation");
        dialog.setHeaderText("Unsaved Changes");
        dialog.setContentText("There are unsaved changes. Do you want to save before exiting?");
        ButtonType save = new ButtonType("Save");
        ButtonType discard = new ButtonType("Discard");
        ButtonType cancel = new ButtonType("Cancel");
        // add buttons to pane
        dialog.getDialogPane().getButtonTypes().setAll(save, discard, cancel);
        Stage stage = (Stage) dialog.getDialogPane().getScene().getWindow();
        // set to live on top
        stage.setAlwaysOnTop(true);
        // show and wait
        dialog.showAndWait().ifPresent(buttonType -> {
            if (buttonType == save) {
                // send to save menu
            } else if (buttonType == discard) {
                try {
                    App.setRoot("mainMenu");
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });

    }

public void refreshEditedRecord(AddressRecord r, int i) {
    if (i == -1) {
        // If the index is -1, add the record to the end of the list
        tableRecords.add(r);
    } else {
        // Otherwise, replace the record at the specified index
        tableRecords.remove(i);
        tableRecords.add(i, r);
    }
    tableAddressBook.refresh();
}



}