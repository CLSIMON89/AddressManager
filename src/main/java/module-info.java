module cs.AddressBookManager {
    requires transitive javafx.graphics;
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;
    requires java.base;


    opens cs.AddressBookManager to javafx.fxml;
    exports cs.AddressBookManager;
}
