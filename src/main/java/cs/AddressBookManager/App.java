/*******************************************************************************

* Chandra Simon

* CITC 1311-C01 Programming II

* Dec 3, 2023

* Final Project

* Address Book Manager

***********************************************************************************/

package cs.AddressBookManager;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class App extends Application {
    // initialize addressbook and scene
    static AddressBook myAddressBook;
    private static Scene scene;

    @Override // set scene to load via FXML
    public void start(Stage stage) throws IOException {
        // initialize addressbook
        myAddressBook = new AddressBook();
        scene = new Scene(loadFXML("mainMenu"));
        stage.setScene(scene);
        stage.setResizable(false); // keep values from fxml
        stage.setTitle("R E West Address Book Manager");
        // show mainmenu
        stage.show();
    }

    static void setEditRoot(AddressRecord r, int i) throws IOException {
        String fxml = "editMenu";
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("FxmlFiles/" + fxml + ".fxml"));

        Parent p = (Parent) fxmlLoader.load();
        EditController controller = fxmlLoader.<EditController>getController();

        controller.setRecordToEdit(r, i);

        scene.setRoot(p);
    }

    static void refreshEditItem(AddressRecord r, int i) throws IOException {
        String fxml = "displayFile";
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("FxmlFiles/" + fxml + ".fxml"));

        Parent p = (Parent) fxmlLoader.load();
        DisplayFileController controller = fxmlLoader.<DisplayFileController>getController();

        controller.refreshEditedRecord(r, i);

        scene.setRoot(p);
    }

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("FxmlFiles/" + fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void generateHelpWindow(String anchor) throws IOException {
        String fxml = "help";
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("FxmlFiles/" + fxml + ".fxml"));

        Parent p = (Parent) fxmlLoader.load();
        HelpController controller = fxmlLoader.<HelpController>getController();
        controller.setAnchor(anchor);
        Stage stage = new Stage();
        stage.setScene(new Scene(p));
        stage.setResizable(false);
        stage.setTitle("Address Book Manager - Help");
        stage.setX(App.scene.getWindow().getX() + 25 + 800);
        stage.setY(App.scene.getWindow().getY());
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

    protected static Scene getScene() {
        return App.scene;
    }

}