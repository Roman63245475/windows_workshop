module easv.workshop_sco {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires com.microsoft.sqlserver.jdbc;


    opens easv.workshop_sco to javafx.fxml;
    exports easv.workshop_sco;
    exports easv.workshop_sco.gui;
    opens easv.workshop_sco.gui to javafx.fxml;
}