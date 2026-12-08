module cl.duoc.tomasestudio.tomasestudio {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens cl.duoc.tomasestudio.tomasestudio to javafx.fxml;
    exports cl.duoc.tomasestudio.tomasestudio;
}