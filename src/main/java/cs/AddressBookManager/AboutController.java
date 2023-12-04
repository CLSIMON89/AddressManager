package cs.AddressBookManager;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class AboutController implements Initializable {

    @FXML
    private Label aboutText;
    @FXML
    private Button okButton;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
    }
    
    public void handleOkButton() throws IOException{
        App.setRoot("mainMenu");
    }
    
}

