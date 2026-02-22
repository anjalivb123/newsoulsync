package com.meshminds.View; // Make sure this matches your project's package structure

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.firebase.cloud.FirestoreClient;
import com.google.common.util.concurrent.MoreExecutors;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.util.List;
import java.util.concurrent.ExecutionException;

public class OrgAdmission {

    private Scene orgScene;
    private Stage orgStage;

    // --- Instance variables for UI and Data ---
    private FlowPane cardContainer;
    private List<QueryDocumentSnapshot> admissionDataList;

    /**
     * A simple data class to hold the information for one admission.
     * This makes the code cleaner and easier to manage.
     */
    public static class AdmissionData {
        private final String candidateName;
        private final String address;
        private final String contactNo;
        private final String healthIssue;
        private final String doctorContact;
        private final String familyContact;
        private final String bloodGroup;

        public AdmissionData(String candidateName, String address, String contactNo, String healthIssue,
                String doctorContact, String familyContact, String bloodGroup) {
            this.candidateName = candidateName;
            this.address = address;
            this.contactNo = contactNo;
            this.healthIssue = healthIssue;
            this.doctorContact = doctorContact;
            this.familyContact = familyContact;
            this.bloodGroup = bloodGroup;
        }
    }

    public void setOrgScene(Scene orgScene) {
        this.orgScene = orgScene;
    }

    public void setOrgStage(Stage orgStage) {
        this.orgStage = orgStage;
    }

    /**
     * Creates the entire UI for the organization's admission review page.
     *
     * @param backAction A Runnable that defines what happens when the back button
     *                   is clicked.
     * @return A ScrollPane containing the fully constructed UI.
     */
    public ScrollPane createView(Runnable backAction) {
        VBox mainLayout = new VBox(20);
        mainLayout.setPadding(new Insets(20));
        mainLayout.setStyle("-fx-background-color: #f4f4f9;");
        mainLayout.setAlignment(Pos.TOP_CENTER);

        HBox headerBox = new HBox(20);
        headerBox.setAlignment(Pos.CENTER_LEFT);

        Button backButton = new Button("← Back");
        backButton.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        backButton.setStyle("-fx-background-color: transparent; -fx-text-fill: rgb(250,169,169);");
        backButton.setOnAction(e -> backAction.run());

        Label titleLabel = new Label("Admission Applications");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 32));
        titleLabel.setTextFill(Color.web("#333"));
        HBox titleContainer = new HBox(titleLabel);
        titleContainer.setAlignment(Pos.CENTER);
        HBox.setHgrow(titleContainer, Priority.ALWAYS);
        headerBox.getChildren().addAll(backButton, titleContainer);

        // Initialize the card container as an instance variable
        cardContainer = new FlowPane(25, 25);
        cardContainer.setPadding(new Insets(10));
        cardContainer.setAlignment(Pos.CENTER);

        mainLayout.getChildren().addAll(headerBox, cardContainer);

        // --- Initial Data Fetch ---
        fetchAdmissionData();

        ScrollPane scrollPane = new ScrollPane(mainLayout);
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setStyle("-fx-background-color: transparent;");

        return scrollPane;
    }

    /**
     * Fetches admission data from Firestore and triggers the UI update.
     */
    public void fetchAdmissionData() {
        // NOTE: Ensure Firebase is initialized elsewhere in your app before this is
        // called.
        Firestore db = FirestoreClient.getFirestore();
        ApiFuture<QuerySnapshot> future = db.collection("Admission").get();

        future.addListener(() -> {
            try {
                // Store the fetched documents in the instance variable
                admissionDataList = future.get().getDocuments();

                // Update the UI on the JavaFX Application Thread
                Platform.runLater(this::displayAdmissionCards);

            } catch (InterruptedException | ExecutionException e) {
                e.printStackTrace();
                // Optionally display an error message in the UI
                Platform.runLater(() -> {
                    cardContainer.getChildren().clear();
                    Label errorLabel = new Label("Error fetching data: " + e.getMessage());
                    cardContainer.getChildren().add(errorLabel);
                });
            }
        }, MoreExecutors.directExecutor());
    }

    /**
     * Clears and repopulates the UI with admission cards based on the fetched data.
     * This method follows the exact format you requested.
     */
    private void displayAdmissionCards() {
        cardContainer.getChildren().clear();

        if (admissionDataList == null || admissionDataList.isEmpty()) {
            Label noDataLabel = new Label("No Admission Applications found.");
            noDataLabel.setFont(Font.font("Arial", 18));
            noDataLabel.setTextFill(Color.GRAY);
            cardContainer.getChildren().add(noDataLabel);
            return;
        }

        boolean cardsAdded = false;
        for (QueryDocumentSnapshot doc : admissionDataList) {
            // Extract data using the keys from your Firestore document
            AdmissionData data = new AdmissionData(
                    doc.getString("Candidate Name"),
                    doc.getString("Address"),
                    doc.getString("Contact No"),
                    doc.getString("Health Issue"),
                    doc.getString("Doctor Contact"),
                    doc.getString("Guardian Contact"),
                    doc.getString("Blood Group"));

            // Create a UI card with the fetched data
            Node admissionCard = createAdmissionCard(data);
            cardContainer.getChildren().add(admissionCard);
            cardsAdded = true;
        }

        if (!cardsAdded) {
            Label noFilteredDataLabel = new Label("No applications match the current filter.");
            noFilteredDataLabel.setFont(Font.font("Arial", 16));
            noFilteredDataLabel.setTextFill(Color.GRAY);
            cardContainer.getChildren().add(noFilteredDataLabel);
        }
    }

    /**
     * Creates a single, styled UI card using data from an AdmissionData object.
     *
     * @param data The AdmissionData object containing the information to display.
     * @return A VBox node representing the card.
     */
    private Node createAdmissionCard(AdmissionData data) {
        VBox card = new VBox(15);
        card.setPadding(new Insets(20));
        card.setPrefWidth(380);
        card.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 12;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 15, 0, 0, 4);");

        Label nameLabel = new Label(data.candidateName);
        nameLabel.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        nameLabel.setTextFill(Color.web("#2c3e50"));

        VBox detailsBox = new VBox(10);
        detailsBox.getChildren().addAll(
                createInfoRow("Address:", data.address),
                createInfoRow("Contact No:", data.contactNo),
                createInfoRow("Health Issue:", data.healthIssue),
                createInfoRow("Doctor's Contact:", data.doctorContact),
                createInfoRow("Family Contact:", data.familyContact),
                createInfoRow("Blood Group:", data.bloodGroup));

        Button acceptButton = new Button("Accept");
        acceptButton.setStyle(
                "-fx-background-color: #2ecc71; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 5;");
        acceptButton.setPrefWidth(100);
        acceptButton.setOnAction(e -> {

        });
        // TODO: Add an action to the accept button (e.g., update status in Firestore)
        // acceptButton.setOnAction(e -> handleAccept(doc.getId()));

        HBox actionBox = new HBox(10, acceptButton);
        actionBox.setAlignment(Pos.CENTER_RIGHT);

        card.getChildren().addAll(nameLabel, new Separator(), detailsBox, actionBox);
        return card;
    }

    /**
     * Helper method to create a styled row for displaying a piece of information.
     */
    private Node createInfoRow(String title, String value) {
        HBox row = new HBox(5);
        row.setAlignment(Pos.CENTER_LEFT);

        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        titleLabel.setTextFill(Color.web("#555"));
        titleLabel.setPrefWidth(140);

        String displayValue = (value != null && !value.isEmpty()) ? value : "N/A";
        Label valueLabel = new Label(displayValue);
        valueLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
        valueLabel.setTextFill(Color.web("#333"));
        valueLabel.setWrapText(true);

        row.getChildren().addAll(titleLabel, valueLabel);
        return row;
    }
}