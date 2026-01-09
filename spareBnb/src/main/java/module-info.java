module com.sparebnb.sparebnb {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.sparebnb.sparebnb to javafx.fxml;
    exports com.sparebnb.sparebnb;
}