package com.sparebnb.sparebnb;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class HomeController {

    @FXML
    private void handleStartBooking(ActionEvent event) {
        try {
            // Load the booking page
            FXMLLoader loader = new FXMLLoader(getClass().getResource("bookingpage.fxml"));
            Parent root = loader.load();

            // Transition to the new scene
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


}