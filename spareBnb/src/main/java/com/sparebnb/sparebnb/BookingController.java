package com.sparebnb.sparebnb;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.Button;
import javafx.scene.control.Alert;
import java.util.ArrayList;
import java.util.List;

public class BookingController {
    @FXML private ComboBox<String> itemComo;
    @FXML private TextArea itemTextArea;
    @FXML private Button bookButton;

    private List<Accommodation> accommodations = new ArrayList<>();
    private User currentUser; // The user currently using the workstation

    @FXML
    public void initialize() {
        // 1. Setup a default user for this session
        currentUser = new User(1, "Workstation User", "user@sparebnb.com");

        // 2. Load the same data logic from your Phase 1 setup
        setupAccommodations();

        for (Accommodation acc : accommodations) {
            itemComo.getItems().add(acc.getName());
        }

        itemComo.setOnAction(e -> updateDetails(itemComo.getValue()));
    }

    @FXML
    private void handleBooking() {
        String selectedName = itemComo.getValue();
        if (selectedName == null) return;

        for (Accommodation acc : accommodations) {
            if (acc.getName().equals(selectedName)) {
                // 3. Call the logic from your User.java class
                boolean success = currentUser.bookAccommodation(acc);

                if (success) {
                    showMessage("Success!", "You have booked " + acc.getName() +
                            "\nLoyalty Points: " + currentUser.getLoyaltyPoints());
                } else {
                    showMessage("Error", "This property is already " + acc.getStatus());
                }
                updateDetails(selectedName); // Refresh text area
                break;
            }
        }
    }

    private void updateDetails(String name) {
        for (Accommodation acc : accommodations) {
            if (acc.getName().equals(name)) {
                String info = "Property: " + acc.getName() + "\n" +
                        "Status: " + acc.getStatus() + "\n" +
                        "Price: $" + acc.getPricePerNight();
                itemTextArea.setText(info);
            }
        }
    }

    private void showMessage(String title, String content) {
        Alert alert = new Alert(title.equals("Error") ? Alert.AlertType.ERROR : Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    private void setupAccommodations() {
        accommodations.add(new Flat("City Center Apartment", "Downtown", 120.0, 3));
        accommodations.add(new Hotel("Grand Plaza Hotel", "City Center", 200.0, 5));
        accommodations.add(new LuxuryVilla("Beachfront Paradise", "Coastline", 500.0, true));
    }
}