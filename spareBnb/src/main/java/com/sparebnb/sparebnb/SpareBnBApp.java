package com.sparebnb.sparebnb;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class SpareBnBApp extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        // Load the initial homepage
        FXMLLoader fxmlLoader = new FXMLLoader(SpareBnBApp.class.getResource("homepage.fxml"));

        // Setting up the scene (adjusting to your 600x400 FXML dimensions) [cite: 1]
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);

        stage.setTitle("SpareBnB Booking System");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}