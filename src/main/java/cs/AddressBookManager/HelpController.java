package cs.AddressBookManager;


import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.web.WebView;
import javafx.stage.Stage;

public class HelpController implements Initializable {

  @FXML
  WebView webHelp = new WebView();

  public String url = this.getClass().getResource("HelpFiles/index.html").toExternalForm();
  private String anchor = "";

  public void start() throws IOException {

    Stage stage = new Stage();
    stage.setTitle("Help");
    Scene scene = new Scene(new FXMLLoader(App.class.getResource("help.fxml")).load());
    stage.setScene(scene);
    stage.show();
  }

  @Override
  public void initialize(URL location, ResourceBundle resources) {
    // this.url = url + "#edit";
    Platform.runLater(() -> {

      webHelp.getEngine().load(this.url + this.anchor);
      webHelp.autosize();
      System.out.println(this.url + this.anchor);

    });
  }

  public void setAnchor(String a) {
    this.anchor = "#" + a;
    System.out.println("in set anchor: " + this.anchor);
  }
}
