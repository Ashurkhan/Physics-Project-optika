module com.devtiro.physicsproject2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.devtiro.physicsproject2 to javafx.fxml;
    exports com.devtiro.physicsproject2;
}