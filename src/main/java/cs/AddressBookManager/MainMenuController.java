package cs.AddressBookManager;


import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class MainMenuController implements Initializable {

    private AddressBook openedAddressBook = new AddressBook();

    private final FileChooser fileChooser = new FileChooser();
    HelpController newFileHelpController = new HelpController();
    HelpController openFileHelpController = new HelpController();
    @FXML
    Button createNewFile = new Button();
    @FXML
    Button openFile = new Button();
    @FXML
    Button aboutButton = new Button();
    @FXML
    Button newFileHelp = new Button();
    @FXML
    Button exitButton = new Button();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
    }

    @FXML
    private void handleCreateNewFile() throws IOException {
        // fwd to displayFile page
        App.setRoot("displayFile");

    }

    @FXML
    private void handleOpenFile() throws IOException {
        // pop up with browser menu thing
        Stage openFileStage = new Stage();
        String currentPath = Paths.get(".").toAbsolutePath().normalize().toString();
        fileChooser.setInitialDirectory(new File(currentPath));
        File openFile = fileChooser.showOpenDialog(openFileStage);

        try {
            if (openFile.exists()) {
                BufferedReader inFile = Files.newBufferedReader(Path.of(openFile.getPath()));

                String line;
                String[] addA;

                inFile.readLine(); // burn the first line (header)

                while ((line = inFile.readLine()) != null) {
                    addA = line.split("\\t");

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
                    this.openedAddressBook
                            .Add(new AddressRecord(firstName, lastName, recordType, searchKey, eMail, phoneNumber));
                }
                inFile.close();
                this.openedAddressBook.SetFileName(openFile.getName());
                App.myAddressBook = AddressBook.MakeDeepCopy(openedAddressBook);
                System.out.print(App.myAddressBook.toString(true));
                openedAddressBook.addressRecords.clear(); // need this? not sure.
                App.setRoot("displayFile"); // fwd to display menu

            } else {
                System.out.printf("File %s does not exist.\n", openFile.getName());
            }

        } catch (Exception e) {
            System.out.println("Invalid Path: " + e);
        }
    }

    @FXML
    private void handleHelpNewFile() throws IOException {
        App.generateHelpWindow("create");
    }

    @FXML
    private void handleHelpOpenFile() throws IOException {
        App.generateHelpWindow("open");
    }

    @FXML
    private void handleHelpMainMenu() throws IOException {
        App.generateHelpWindow("");
    }

    @FXML
    private void handleExitButton() {
        Stage stage = (Stage) exitButton.getScene().getWindow();
        stage.close();
    }
    @FXML
    private void handleAboutButton() throws IOException{
        App.setRoot("About");
    }
}
