package com.meshminds.View;

import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Consumer; // Import for the callback

import com.meshminds.Configuration.Initialization; // Assuming these are correctly imported
import com.meshminds.Controller.Dataservice; // Assuming these are correctly imported

import javafx.application.Platform; // Required for UI updates from background threads
import javafx.concurrent.Task; // Required for running tasks in background threads
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class OldAgeDetails {
    // Class variables to store the URLs of uploaded images for different sections
    private String eventImageUrl;
    private String additionalImageUrl; // Renamed for clarity
    private String galleryImageUrl;    // Renamed for clarity
    private String facilityImageUrl;   // Renamed for clarity
    private String reviewImageUrl;     // Renamed for clarity

    private Stage oldAgeDetailsStage;
    private Scene oldAgeDetailsScene;
    private final String bucket = "apibinding-80db1.firebasestorage.app";
    private static final String STORAGE_BASE_PATH = "Oldage/"; // Base path for all uploads in Firebase Storage

    // New field to store the ID of the current organization being edited/added
    private String currentOrganizationId;

    /**
     * Sets the primary stage for the OldAgeDetails view.
     * @param oldAgeDetailsStage The JavaFX Stage.
     */
    public void setOldAgeDetailsStage(Stage oldAgeDetailsStage) {
        this.oldAgeDetailsStage = oldAgeDetailsStage;
    }

    /**
     * Sets the scene for the OldAgeDetails view.
     * @param oldAgeDetailsScene The JavaFX Scene.
     */
    public void setOldAgeDetailsScene(Scene oldAgeDetailsScene) {
        this.oldAgeDetailsScene = oldAgeDetailsScene;
    }

    /**
     * Sets the ID of the organization currently being edited.
     * This should be called if you are editing an existing organization.
     * @param organizationId The document ID of the organization.
     */
    public void setCurrentOrganizationId(String organizationId) {
        this.currentOrganizationId = organizationId;
    }

    /**
     * Creates and returns the main ScrollPane containing all the UI sections for Old Age Home details.
     *
     * @param back A Runnable to execute when the back button is pressed.
     * @return A ScrollPane containing the Old Age Details UI.
     */
    public ScrollPane getOldAgeDetailsPane(Runnable back) {
        // Back Button setup
        Button backButton = new Button("← Back");
        backButton.setStyle(
                "-fx-background-color: transparent; -fx-text-fill: rgb(250,169,169); -fx-font-size: 14; -fx-font-weight: bold;");
        backButton.setOnAction(e -> back.run());

        HBox backBox = new HBox(backButton);
        backBox.setAlignment(Pos.TOP_LEFT);
        backBox.setPadding(new Insets(10, 0, 0, 20));

        // Main content VBox to hold all sections
        VBox main = new VBox(20); // Spacing between sections
        main.setPadding(new Insets(20));
        main.setStyle("-fx-background-color: rgba(255,255,255,1);");

        // Add all distinct sections to the main content area
        main.getChildren().addAll(
                createAdditionalDetailsSection(),
                //createFacilitiesSection(),
                createGallerySection(),
                createReviewSection(),
                createEventsSection());

        HBox mainHb = new HBox(main);
        mainHb.setAlignment(Pos.TOP_CENTER); // Center the main content horizontally

        // Combine back button and main content into a single VBox
        VBox combinedContent = new VBox(10, backBox, mainHb);

        // Create a ScrollPane to allow scrolling if content exceeds screen height
        ScrollPane scrollPane = new ScrollPane(combinedContent);
        scrollPane.setFitToWidth(true); // Ensures content width adjusts to ScrollPane width
        scrollPane.setPannable(false); // Disable panning with mouse drag
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER); // Hide horizontal scrollbar
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED); // Show vertical scrollbar only when needed

        return scrollPane;
    }

    /**
     * Creates the UI section for additional organization details, including name, year, residents, description,
     * mission, and an image upload for the organization.
     *
     * @return A VBox containing the additional details section.
     */
    private VBox createAdditionalDetailsSection() {
        VBox section = createSectionBox("Additional Organization Details");
        section.setAlignment(Pos.CENTER_LEFT);

        GridPane grid = new GridPane();
        grid.setHgap(20); // Horizontal gap between columns
        grid.setVgap(15); // Vertical gap between rows
        grid.setPadding(new Insets(10));

        // Define column constraints for responsive layout
        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPercentWidth(50);
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setPercentWidth(50);
        grid.getColumnConstraints().addAll(col1, col2);

        // Organization Name field
        VBox nameBox = new VBox(5);
        Label nameLabel = new Label("Organization Name");
        nameLabel.setStyle("-fx-font-size: 13; -fx-font-weight: bold;");
        TextField nameField = new TextField();
        nameField.setPromptText("Enter organization name");
        nameField.setPrefHeight(40);
        nameField.setStyle("-fx-border-radius: 10; -fx-background-radius: 10");
        nameBox.getChildren().addAll(nameLabel, nameField);
        grid.add(nameBox, 0, 0, 2, 1); // Span 2 columns

        // Establishment Year field
        VBox estYearBox = new VBox(5);
        Label estYearLabel = new Label("Establishment Year");
        estYearLabel.setStyle("-fx-font-size: 13; -fx-font-weight: bold;");
        TextField estYearField = new TextField();
        estYearField.setPromptText("Enter establishment year");
        estYearField.setPrefHeight(40);
        estYearField.setStyle("-fx-border-radius: 10; -fx-background-radius: 10");
        estYearBox.getChildren().addAll(estYearLabel, estYearField);

        // Number of Residents field
        VBox residentCountBox = new VBox(5);
        Label residentCountLabel = new Label("Number of Residents");
        residentCountLabel.setStyle("-fx-font-size: 13; -fx-font-weight: bold;");
        TextField residentCountField = new TextField();
        residentCountField.setPromptText("Number of residents");
        residentCountField.setStyle("-fx-border-radius: 10; -fx-background-radius: 10");
        residentCountField.setPrefHeight(40);
        residentCountBox.getChildren().addAll(residentCountLabel, residentCountField);

        grid.add(estYearBox, 0, 1);
        grid.add(residentCountBox, 1, 1);

        // Organization Description textarea
        VBox orgDescBox = new VBox(5);
        Label orgDescLabel = new Label("Organization Description");
        orgDescLabel.setStyle("-fx-font-size: 13; -fx-font-weight: bold;");
        TextArea orgDescArea = new TextArea();
        orgDescArea.setPromptText("Describe your organization...");
        orgDescArea.setPrefRowCount(3);
        orgDescArea.setStyle("-fx-border-radius: 10; -fx-background-radius: 10; -fx-border-color: lightgray;");
        orgDescBox.getChildren().addAll(orgDescLabel, orgDescArea);
        grid.add(orgDescBox, 0, 2, 2, 1); // Span 2 columns

        // Mission textarea
        VBox missionBox = new VBox(5);
        Label missionLabel = new Label("Organization Mission");
        missionLabel.setStyle("-fx-font-size: 13; -fx-font-weight: bold;");
        TextArea missionArea = new TextArea();
        missionArea.setPromptText("Enter your organization's mission...");
        missionArea.setStyle("-fx-border-radius: 10; -fx-background-radius: 10; -fx-border-color: lightgray;");
        missionArea.setPrefRowCount(3);
        missionBox.getChildren().addAll(missionLabel, missionArea);
        grid.add(missionBox, 0, 3, 2, 1); // Span 2 columns

        // Upload image button for this section
        HBox uploadImgBox = new HBox();
        Button uploadImageBtn = new Button("Upload Image");
        uploadImageBtn.setStyle(
                "-fx-background-color: rgb(250,169,169); " +
                        "-fx-text-fill: black; -fx-font-weight: bold; " +
                        "-fx-border-radius: 10; -fx-background-radius: 10;");
        uploadImageBtn.setMaxWidth(120);
        uploadImageBtn.setPrefHeight(40);
        // Use the generic handleImageUpload method with a specific subfolder and callback
        uploadImageBtn.setOnAction(event -> handleImageUpload(
                url -> additionalImageUrl = url, // Callback to set the additionalImageUrl
                "additional/" // Subfolder for additional details images
        ));

        uploadImgBox.setAlignment(Pos.CENTER_LEFT);
        uploadImgBox.getChildren().add(uploadImageBtn);

        // Submit and Edit buttons
        Button submitBtn = new Button("Submit Details");
        Button editBtn = new Button("Edit");
        submitBtn.setMaxWidth(120);
        submitBtn.setPrefHeight(40);
        editBtn.setPrefWidth(120);
        editBtn.setPrefHeight(40);
        // Apply consistent styling for buttons
        String buttonStyle = "-fx-background-color: rgb(250,169,169); -fx-text-fill: black; -fx-font-weight: bold; -fx-border-radius: 10; -fx-background-radius: 10;";
        submitBtn.setStyle(buttonStyle);
        editBtn.setStyle(buttonStyle);

        HBox btnBox = new HBox(10, editBtn, submitBtn); // Spacing between buttons
        btnBox.setAlignment(Pos.CENTER_RIGHT);
        btnBox.setPadding(new Insets(10, 0, 0, 0));

        // Action for submitting additional details
        submitBtn.setOnAction(e -> {
            Dataservice obj = new Dataservice();
            String name = nameField.getText(); // Use 'name' for the document ID

            Map<String, Object> additionalData = new HashMap<>(); // Renamed to avoid conflict with class variable
            additionalData.put("organizationName", nameField.getText());
            additionalData.put("establishmentYear", estYearField.getText());
            additionalData.put("numberOfResidents", residentCountField.getText());
            additionalData.put("description", orgDescArea.getText());
            additionalData.put("mission", missionArea.getText());
            additionalData.put("imageUrl", additionalImageUrl); // Use the stored image URL

            if (name != null && !name.trim().isEmpty()) {
                try {
                    // Save to the top-level "OldAge Details" collection
                    obj.adddata1("OldAge Details", name, additionalData);
                    // Set the current organization ID for subsequent subcollection saves
                    currentOrganizationId = name;
                    showAlert("Success", "Additional details added successfully! Organization ID set to: " + currentOrganizationId);

                    // Clear fields after successful submission
                    nameField.clear();
                    estYearField.clear();
                    residentCountField.clear();
                    orgDescArea.clear();
                    missionArea.clear();
                    additionalImageUrl = null; // Clear the stored URL after use
                } catch (Exception e1) {
                    e1.printStackTrace();
                    showAlert("Error", "Failed to add additional details: " + e1.getMessage());
                }
            } else {
                showAlert("Validation Error", "Organization name cannot be empty");
            }
        });

        // Final addition of components to the section VBox
        section.getChildren().addAll(grid, uploadImgBox, btnBox);
        return section;
    }

    /**
     * Creates the UI section for facilities, allowing up to 6 facility cards with image uploads.
     *
     * @return A VBox containing the facilities section.
     */
    private VBox createFacilitiesSection() {
        VBox section = createSectionBox("Facilities (Up to 6)");

        FlowPane facilityGrid = new FlowPane();
        facilityGrid.setHgap(20); // Horizontal gap between facility cards
        facilityGrid.setVgap(20); // Vertical gap between facility cards
        facilityGrid.setPadding(new Insets(10));

        String placeholderStyle = "-fx-background-color: rgba(217, 220, 225, 1); -fx-border-radius: 10; -fx-background-radius: 10;";

        // For demonstration, these text fields and buttons are created inside the loop.
        // In a real application, you might dynamically add/remove these based on user interaction.
        TextField facilityNameField1 = new TextField();
        TextField facilityNameField2 = new TextField();

        Button uploadBtn1 = new Button("Upload Image");
        Button uploadBtn2 = new Button("Upload Image");

        for (int i = 0; i < 2; i++) {
            VBox facilityCard = new VBox(10); // Spacing within the card
            facilityCard.setPrefSize(200, 250); // Preferred size for each card
            facilityCard.setStyle(
                    "-fx-background-color: white; -fx-border-color: rgba(224, 224, 224, 1); -fx-border-radius: 10; -fx-background-radius: 10;");
            facilityCard.setPadding(new Insets(10));
            facilityCard.setAlignment(Pos.TOP_CENTER);

            // Placeholder for facility image
            StackPane placeholder = new StackPane();
            placeholder.setPrefSize(180, 100);
            placeholder.setStyle(placeholderStyle);
            Label placeholderLabel = new Label("Facility Image");
            placeholderLabel.setStyle("-fx-text-fill: rgba(255, 255, 255, 0.8);");
            placeholder.getChildren().add(placeholderLabel);

            // Facility Name field
            VBox nameBox = new VBox(5);
            Label nameLabel = new Label("Facility Name");
            nameLabel.setStyle("-fx-font-size: 13; -fx-font-weight: bold;");
            TextField facilityName = (i == 0) ? facilityNameField1 : facilityNameField2; // Use specific text field
            facilityName.setPrefHeight(40);
            facilityName.setStyle("-fx-border-radius: 10; -fx-background-radius: 10");
            facilityName.setPromptText("Facility Name");
            nameBox.getChildren().addAll(nameLabel, facilityName);

            // Upload button for facility image
            Button uploadBtn = (i == 0) ? uploadBtn1 : uploadBtn2; // Use specific upload button
            uploadBtn.setStyle(
                    "-fx-background-color: rgb(250,169,169); -fx-text-fill: black; -fx-font-weight: bold; -fx-border-radius: 10; -fx-background-radius: 10;");
            uploadBtn.setMaxWidth(120);
            uploadBtn.setPrefHeight(40);
            // Use the generic handleImageUpload method for facility images
            uploadBtn.setOnAction(event -> handleImageUpload(
                    url -> facilityImageUrl = url, // Callback to set the facilityImageUrl
                    "facility/" // Subfolder for facility images
            ));

            facilityCard.getChildren().addAll(placeholder, nameBox, uploadBtn);
            facilityGrid.getChildren().add(facilityCard);
        }

        // Button to add more facilities (functionality not fully implemented here, just UI)
        Button addFacilityBtn = new Button("+ Add Facility");
        addFacilityBtn.setStyle(
                "-fx-background-color: rgb(250,169,169); -fx-text-fill: black; -fx-font-weight: bold; -fx-border-radius: 10; -fx-background-radius: 10;");
        addFacilityBtn.setMaxWidth(120);
        addFacilityBtn.setPrefHeight(40);

        // Action for adding a facility
        addFacilityBtn.setOnAction(e -> {
            if (currentOrganizationId == null || currentOrganizationId.trim().isEmpty()) {
                showAlert("Validation Error", "Please submit 'Additional Organization Details' first to set the organization name.");
                return;
            }

            Dataservice obj = new Dataservice();
            // For simplicity, we'll just save the first facility's data here.
            // In a real app, you'd manage a list of facilities and iterate.
            String facilityName = facilityNameField1.getText(); // Get name from the first field

            Map<String, Object> facilityData = new HashMap<>();
            facilityData.put("facilityName", facilityName);
            facilityData.put("imageUrl", facilityImageUrl); // Use the stored image URL for the facility
            facilityData.put("organizationName", currentOrganizationId); // Link to parent organization

            if (facilityName != null && !facilityName.trim().isEmpty()) {
                try {
                    // Save to subcollection: OldAge Details/{currentOrganizationId}/facilities/{facilityName}
                    obj.addDocumentToSubcollection1("OldAge Details", currentOrganizationId, "facilities", facilityName, facilityData);
                    showAlert("Success", "Facility added successfully!");

                    // Clear fields after successful submission
                    facilityNameField1.clear();
                    facilityImageUrl = null; // Clear the stored URL after use
                } catch (Exception e1) {
                    e1.printStackTrace();
                    showAlert("Error", "Failed to add facility: " + e1.getMessage());
                }
            } else {
                showAlert("Validation Error", "Facility name cannot be empty");
            }
        });

        HBox btnRow = new HBox(addFacilityBtn);
        btnRow.setAlignment(Pos.CENTER_LEFT);
        btnRow.setPadding(new Insets(10, 0, 0, 0));

        section.getChildren().addAll(facilityGrid, btnRow);
        return section;
    }

    /**
     * Creates the UI section for the gallery, allowing up to 6 images to be uploaded.
     *
     * @return A VBox containing the gallery section.
     */
    private VBox createGallerySection() {
        VBox section = createSectionBox("Gallery (Up to 6 Images)");
        section.setAlignment(Pos.CENTER_LEFT);

        TilePane galleryContainer = new TilePane();
        galleryContainer.setHgap(15); // Horizontal gap between gallery image cards
        galleryContainer.setVgap(15); // Vertical gap between gallery image cards
        galleryContainer.setPrefColumns(3); // Display 3 columns of images
        galleryContainer.setPadding(new Insets(10));

        String placeholderStyle = "-fx-background-color: rgba(217, 220, 225, 1); -fx-border-radius: 10; -fx-background-radius: 10;";

        // Loop to create 3 placeholder gallery image cards
        for (int i = 0; i < 3; i++) {
            VBox wrapper = new VBox(5); // Spacing within the card
            Label imageLabel = new Label("Gallery Image " + (i + 1));
            imageLabel.setStyle("-fx-font-size: 13; -fx-font-weight: bold;");
            StackPane card = new StackPane();
            card.setPrefSize(180, 220); // Preferred size for each image card
            card.setStyle(placeholderStyle);

            Label placeholder = new Label("Image");
            placeholder.setStyle("-fx-text-fill: rgba(255, 255, 255, 0.8);");
            placeholder.setFont(Font.font("Arial", FontWeight.NORMAL, 14));

            card.getChildren().add(placeholder);
            wrapper.getChildren().addAll(imageLabel, card);
            galleryContainer.getChildren().add(wrapper);
        }

        // Button to upload gallery images
        Button uploadGalleryBtn = new Button("+ Upload Image");
        uploadGalleryBtn.setStyle(
                "-fx-background-color: rgb(250,169,169); -fx-text-fill: black; -fx-font-weight: bold; -fx-border-radius: 10; -fx-background-radius: 10;");
        uploadGalleryBtn.setMaxWidth(120);
        uploadGalleryBtn.setPrefHeight(40);
        // Use the generic handleImageUpload method for gallery images
        uploadGalleryBtn.setOnAction(event -> handleImageUpload(
                url -> {
                    galleryImageUrl = url; // Callback to set the galleryImageUrl
                    // Immediately save to Firestore after upload
                    if (currentOrganizationId == null || currentOrganizationId.trim().isEmpty()) {
                        showAlert("Validation Error", "Please submit 'Additional Organization Details' first to set the organization name.");
                        return;
                    }
                    Dataservice obj = new Dataservice();
                    Map<String, Object> galleryData = new HashMap<>();
                    galleryData.put("imageUrl", galleryImageUrl);
                    galleryData.put("organizationName", currentOrganizationId); // Link to parent organization
                    try {
                        // Save to subcollection: OldAge Details/{currentOrganizationId}/gallery/{uniqueID}
                        obj.addDocumentToSubcollection1("OldAge Details", currentOrganizationId, "gallery", UUID.randomUUID().toString(), galleryData);
                        showAlert("Success", "Gallery image saved successfully!");
                    } catch (Exception e) {
                        e.printStackTrace();
                        showAlert("Error", "Failed to save gallery image URL: " + e.getMessage());
                    }
                },
                "gallery/" // Subfolder for gallery images
        ));

        HBox uploadBtnContainer = new HBox(uploadGalleryBtn);
        uploadBtnContainer.setAlignment(Pos.CENTER_LEFT);
        uploadBtnContainer.setPadding(new Insets(10, 0, 0, 0));

        section.getChildren().addAll(galleryContainer, uploadBtnContainer);
        return section;
    }

    /**
     * Creates the UI section for user reviews, allowing submission of reviewer name, message, and an image.
     *
     * @return A VBox containing the review section.
     */
    private VBox createReviewSection() {
        VBox section = createSectionBox("User Reviews");
        section.setAlignment(Pos.CENTER_LEFT);

        GridPane reviewForm = new GridPane();
        reviewForm.setHgap(20);
        reviewForm.setVgap(15);
        reviewForm.setPadding(new Insets(10));

        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPercentWidth(50);
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setPercentWidth(50);
        reviewForm.getColumnConstraints().addAll(col1, col2);

        // Reviewer Name field
        VBox nameBox = new VBox(5);
        Label nameLabel = new Label("Reviewer Name");
        nameLabel.setStyle("-fx-font-size: 13; -fx-font-weight: bold;");
        TextField nameField = new TextField();
        nameField.setPrefHeight(40);
        nameField.setStyle("-fx-border-radius: 10; -fx-background-radius: 10");
        nameField.setPromptText("Enter reviewer name");
        nameBox.getChildren().addAll(nameLabel, nameField);

        // Reviewer Image upload button
        VBox uploadBox = new VBox(5);
        Label uploadLabel = new Label("Reviewer Image");
        uploadLabel.setStyle("-fx-font-size: 13; -fx-font-weight: bold;");
        Button uploadBtn = new Button("Upload Image");
        uploadBtn.setStyle(
                "-fx-background-color: rgb(250,169,169); -fx-text-fill: black; -fx-font-weight: bold; -fx-border-radius: 10; -fx-background-radius: 10;");
        uploadBtn.setMaxWidth(120);
        uploadBtn.setPrefHeight(40);
        uploadBtn.setOnAction(event -> handleImageUpload(
                url -> reviewImageUrl = url, // Callback to set the reviewImageUrl
                "review/" // Subfolder for review images
        ));

        uploadBox.getChildren().addAll(uploadLabel, uploadBtn);

        reviewForm.add(nameBox, 0, 0);
        reviewForm.add(uploadBox, 1, 0);

        // Review Message textarea
        VBox messageBox = new VBox(5);
        Label messageLabel = new Label("Review Message");
        messageLabel.setStyle("-fx-font-size: 13; -fx-font-weight: bold;");
        TextArea messageArea = new TextArea();
        messageArea.setPromptText("Enter review message...");
        messageArea.setPrefRowCount(3);
        messageArea.setStyle("-fx-border-radius: 10; -fx-background-radius: 10; -fx-border-color: lightgray;");
        messageBox.getChildren().addAll(messageLabel, messageArea);

        reviewForm.add(messageBox, 0, 1, 2, 1);

        // Add Review button
        Button addReviewBtn = new Button("+ Add Review");
        addReviewBtn.setStyle(
                "-fx-background-color: rgb(250,169,169); -fx-text-fill: black; -fx-font-weight: bold; -fx-border-radius: 10; -fx-background-radius: 10;");
        addReviewBtn.setMaxWidth(120);
        addReviewBtn.setPrefHeight(40);

        // Action for adding a review
        addReviewBtn.setOnAction(event -> {
            if (currentOrganizationId == null || currentOrganizationId.trim().isEmpty()) {
                showAlert("Validation Error", "Please submit 'Additional Organization Details' first to set the organization name.");
                return;
            }

            Dataservice reviewObj = new Dataservice();
            String reviewerName = nameField.getText();
            Map<String, Object> reviewData = new HashMap<>();

            reviewData.put("reviewerName", nameField.getText());
            reviewData.put("reviewMsg", messageArea.getText());
            reviewData.put("imageUrl", reviewImageUrl); // Add the review image URL to the data
            reviewData.put("organizationName", currentOrganizationId); // Link to parent organization

            if (reviewerName != null && !reviewerName.trim().isEmpty()) {
                try {
                    // Save to subcollection: OldAge Details/{currentOrganizationId}/reviews/{reviewerName}
                    reviewObj.addDocumentToSubcollection1("OldAge Details", currentOrganizationId, "reviews", reviewerName, reviewData);
                    showAlert("Success", "Review added successfully!");
                    // Clear fields after successful submission
                    nameField.clear();
                    messageArea.clear();
                    reviewImageUrl = null; // Clear the stored URL after use
                } catch (Exception e) {
                    e.printStackTrace();
                    showAlert("Error", "Failed to add review: " + e.getMessage());
                }
            } else {
                showAlert("Validation Error", "Reviewer name cannot be empty");
            }
        });

        HBox buttonRow = new HBox(addReviewBtn);
        buttonRow.setAlignment(Pos.CENTER_LEFT);
        buttonRow.setPadding(new Insets(5, 0, 10, 0));

        section.getChildren().addAll(reviewForm, buttonRow);
        return section;
    }

    /**
     * Creates the UI section for upcoming events, allowing event details and an image to be added.
     *
     * @return A VBox containing the events section.
     */
    private VBox createEventsSection() {
        VBox section = createSectionBox("Upcoming Events");
        section.setAlignment(Pos.CENTER_LEFT);

        GridPane formGrid = new GridPane();
        formGrid.setHgap(20);
        formGrid.setVgap(15);
        formGrid.setPadding(new Insets(10));

        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPercentWidth(50);
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setPercentWidth(50);
        formGrid.getColumnConstraints().addAll(col1, col2);

        // Event Category field
        VBox eventCategoryBox = new VBox(5);
        Label eventNameLabel = new Label("Event Category");
        eventNameLabel.setStyle("-fx-font-size: 13; -fx-font-weight: bold;");
        TextField eventCategoryField = new TextField();
        eventCategoryField.setPrefHeight(40);
        eventCategoryField.setStyle("-fx-border-radius: 10; -fx-background-radius: 10");
        eventCategoryField.setPromptText("Enter event name");
        eventCategoryBox.getChildren().addAll(eventNameLabel, eventCategoryField);

        // Event Date picker
        VBox dateBox = new VBox(5);
        Label dateLabel = new Label("Event Date");
        dateLabel.setStyle("-fx-font-size: 13; -fx-font-weight: bold;");
        DatePicker datePicker = new DatePicker();
        datePicker.setPrefHeight(40);
        datePicker.setStyle("-fx-border-radius: 10; -fx-background-radius: 10");
        datePicker.setPromptText("dd-mm-yyyy");
        dateBox.getChildren().addAll(dateLabel, datePicker);

        formGrid.add(eventCategoryBox, 0, 0);
        formGrid.add(dateBox, 1, 0);

        // Event Time field
        VBox timeBox = new VBox(5);
        Label timeLabel = new Label("Event Time");
        timeLabel.setStyle("-fx-font-size: 13; -fx-font-weight: bold;");
        TextField timeField = new TextField();
        timeField.setPrefHeight(40);
        timeField.setStyle("-fx-border-radius: 10; -fx-background-radius: 10");
        timeField.setPromptText("--:--");
        timeBox.getChildren().addAll(timeLabel, timeField);

        // Location
        VBox locationBox = new VBox(5);
        Label locationLabel = new Label("Location");
        locationLabel.setStyle("-fx-font-size: 13; -fx-font-weight: bold;");
        TextField locationField = new TextField();
        locationField.setPrefHeight(40);
        locationField.setStyle(
                "-fx-border-radius: 10; -fx-background-radius: 10; -fx-border-color: lightgray;");
        locationField.setPromptText("Enter event location");
        locationBox.getChildren().addAll(locationLabel, locationField);

        formGrid.add(locationBox, 0, 2, 2, 1); // Span 2 columns

        // Entry Fees
        VBox feeBox = new VBox(5);
        Label feeLabel = new Label("Entry Fees");
        feeLabel.setStyle("-fx-font-size: 13; -fx-font-weight: bold;");
        TextField feeField = new TextField();
        feeField.setPrefHeight(40);
        feeField.setStyle("-fx-border-radius: 10; -fx-background-radius: 10; -fx-border-color: lightgray;");
        feeField.setPromptText("Enter amount");
        feeBox.getChildren().addAll(feeLabel, feeField);

        // Old Age Title field
        VBox titleBox = new VBox(5);
        Label titleLabel = new Label("Old Age Title");
        titleLabel.setStyle("-fx-font-size: 13; -fx-font-weight: bold;");
        TextField titleField = new TextField();
        titleField.setPrefHeight(40);
        titleField.setStyle("-fx-border-radius: 10; -fx-background-radius: 10; -fx-border-color: lightgray;");
        titleField.setPromptText("Enter old age home title");
        titleBox.getChildren().addAll(titleLabel, titleField);

        formGrid.add(feeBox, 0, 3);
        formGrid.add(titleBox, 1, 3);

        // Action Buttons for events
        HBox actionBtns = new HBox(10);
        Button addEventBtn = new Button("Add Event");
        Button deleteEventBtn = new Button("Delete Event");

        String eventBtnStyle = "-fx-background-color: rgb(250,169,169); -fx-text-fill: black; -fx-font-weight: bold; -fx-border-radius: 10; -fx-background-radius: 10;";
        addEventBtn.setStyle(eventBtnStyle);
        addEventBtn.setMaxWidth(120);
        addEventBtn.setPrefHeight(40);

        deleteEventBtn.setStyle(eventBtnStyle);
        deleteEventBtn.setMaxWidth(120);
        deleteEventBtn.setPrefHeight(40);

        actionBtns.getChildren().addAll(addEventBtn, deleteEventBtn);
        VBox actionBox = new VBox(5);
        actionBox.getChildren().add(actionBtns);

        formGrid.add(timeBox, 0, 1);
        formGrid.add(actionBox, 1, 1);

        // Upload Event Image Button
        HBox uploadEventImgBox = new HBox();
        Button uploadEventImgBtn = new Button("Upload Event Image");
        uploadEventImgBtn.setStyle(
                "-fx-background-color: rgb(250,169,169); -fx-text-fill: black; -fx-font-weight: bold; -fx-border-radius: 10; -fx-background-radius: 10;");
        uploadEventImgBtn.setMaxWidth(150);
        uploadEventImgBtn.setPrefHeight(40);
        uploadEventImgBox.setAlignment(Pos.CENTER_LEFT);
        uploadEventImgBox.setPadding(new Insets(10, 0, 0, 0));
        uploadEventImgBox.getChildren().add(uploadEventImgBtn);
        // Use the generic handleImageUpload method for event images
        uploadEventImgBtn.setOnAction(event -> handleImageUpload(
                url -> eventImageUrl = url, // Callback to set the eventImageUrl
                "events/" // Subfolder for event images
        ));

        // Action for adding an event
        addEventBtn.setOnAction(e -> {
            if (currentOrganizationId == null || currentOrganizationId.trim().isEmpty()) {
                showAlert("Validation Error", "Please submit 'Additional Organization Details' first to set the organization name.");
                return;
            }

            Dataservice obj = new Dataservice();
            String eventCategory = eventCategoryField.getText();

            Map<String, Object> eventDetails = new HashMap<>();
            eventDetails.put("category", eventCategoryField.getText());
            eventDetails.put("date", datePicker.getValue() != null ? datePicker.getValue().toString() : "");
            eventDetails.put("time", timeField.getText());
            eventDetails.put("location", locationField.getText());
            eventDetails.put("entryFees", feeField.getText());
            eventDetails.put("oldAgeTitle", titleField.getText());
            eventDetails.put("imageUrl", eventImageUrl); // Use the stored image URL
            eventDetails.put("organizationName", currentOrganizationId); // Link to parent organization

            // Use UUID for event document ID if category might not be unique
            String eventDocumentId = eventCategory; // Or UUID.randomUUID().toString() for unique events
            if (eventCategory == null || eventCategory.trim().isEmpty()) {
                eventDocumentId = UUID.randomUUID().toString(); // Fallback to UUID if category is empty
            }


            if (eventCategory != null && !eventCategory.trim().isEmpty()) {
                try {
                    // Save to subcollection: OldAge Details/{currentOrganizationId}/events/{eventDocumentId}
                    obj.adddata("Events", eventDocumentId, eventDetails);
                    showAlert("Success", "Event added successfully!");

                    // Clear fields after successful submission
                    eventCategoryField.clear();
                    datePicker.setValue(null);
                    timeField.clear();
                    locationField.clear();
                    feeField.clear();
                    titleField.clear();
                    eventImageUrl = null; // Clear the stored URL after use
                } catch (Exception e1) {
                    e1.printStackTrace();
                    showAlert("Error", "Failed to add event: " + e1.getMessage());
                }
            } else {
                showAlert("Validation Error", "Event category cannot be empty");
            }
        });

        // Final addition of components to the events section
        section.getChildren().addAll(formGrid, uploadEventImgBox);

        return section;
    }

    /**
     * Helper method to create a standardized VBox section with a title.
     *
     * @param title The title for the section.
     * @return A VBox styled as a section container.
     */
    private VBox createSectionBox(String title) {
        VBox box = new VBox(10); // Spacing within the section box
        box.setPadding(new Insets(20));
        box.setStyle("-fx-background-color: white; -fx-border-color: lightgray; -fx-border-radius: 6;");
        box.setPrefWidth(950); // Fixed preferred width
        box.setMaxWidth(950); // Fixed maximum width

        Label heading = new Label(title);
        heading.setFont(Font.font("Candara", FontWeight.BOLD, 18));
        heading.setStyle("-fx-text-fill: rgb(51, 51, 51);");

        box.getChildren().add(heading);
        return box;
    }

    /**
     * Generic method to handle image uploads to Firebase Storage in a background thread.
     * This prevents the UI from freezing during network operations.
     *
     * @param onUploadComplete A callback function that receives the download URL upon successful upload.
     * This callback is executed on the JavaFX Application Thread.
     * @param subfolder        The subfolder within the STORAGE_BASE_PATH where the image should be stored
     * (e.g., "events/", "gallery/", "additional/", "review/", "facility/").
     */
    private void handleImageUpload(Consumer<String> onUploadComplete, String subfolder) {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Select Image");
        chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Image Files", ".png", ".jpg", ".jpeg", ".gif"));

        File file = chooser.showOpenDialog(oldAgeDetailsStage);
        if (file == null) {
            // No file selected, exit
            return;
        }

        // Create and show a progress indicator to inform the user about the ongoing upload
        ProgressIndicator progressIndicator = new ProgressIndicator();
        progressIndicator.setMaxSize(30, 30); // Set size for the indicator

        // Create an Alert dialog to display the progress indicator and message
        Alert progressAlert = new Alert(Alert.AlertType.INFORMATION);
        progressAlert.setTitle("Uploading Image");
        progressAlert.setHeaderText("Please wait...");
        progressAlert.setContentText("Uploading " + file.getName() + "...");
        progressAlert.setGraphic(progressIndicator); // Set the graphic to the progress indicator
        // Hide the default OK button as this is a progress dialog
        progressAlert.getDialogPane().lookupButton(ButtonType.OK).setVisible(false);

        // Create a JavaFX Task to perform the file upload in a background thread
        Task<String> uploadTask = new Task<>() {
            @Override
            protected String call() throws Exception {
                // Generate a unique file name using UUID
                String fileName = UUID.randomUUID().toString();
                // Construct the full path in Firebase Storage
                String pathInStorage = STORAGE_BASE_PATH + subfolder + fileName;
                // Construct the upload URL for Firebase Storage
                String uploadUrl = "https://firebasestorage.googleapis.com/v0/b/" + bucket + "/o?uploadType=media&name=" +
                        URLEncoder.encode(pathInStorage, "UTF-8");

                HttpURLConnection conn = null;
                try {
                    // Open HTTP connection
                    conn = (HttpURLConnection) new URL(uploadUrl).openConnection();
                    conn.setDoOutput(true); // Allow sending data
                    conn.setRequestMethod("POST"); // Use POST method for upload
                    // Set Content-Type. This could be made dynamic based on file.getMimeType()
                    conn.setRequestProperty("Content-Type", "image/png");

                    // Write file content to the output stream of the connection
                    try (OutputStream out = conn.getOutputStream();
                         FileInputStream in = new FileInputStream(file)) {
                        byte[] buffer = new byte[4096]; // Buffer for reading file in chunks
                        int bytesRead;
                        long totalBytesRead = 0;
                        long fileSize = file.length();

                        while ((bytesRead = in.read(buffer)) != -1) {
                            out.write(buffer, 0, bytesRead);
                            totalBytesRead += bytesRead;
                            // Update the task's progress, which will update the ProgressIndicator
                            updateProgress(totalBytesRead, fileSize);
                        }
                    }

                    // Check the HTTP response code
                    if (conn.getResponseCode() == 200) {
                        // If successful, construct the public download URL
                        return "https://firebasestorage.googleapis.com/v0/b/" + bucket + "/o/" +
                                URLEncoder.encode(pathInStorage, "UTF-8") + "?alt=media";
                    } else {
                        // Throw an exception if upload failed with an error code
                        throw new Exception("Failed to upload image. Response code: " + conn.getResponseCode() + " " + conn.getResponseMessage());
                    }
                } finally {
                    // Ensure the connection is disconnected
                    if (conn != null) {
                        conn.disconnect();
                    }
                }
            }
        };

        // Bind the progress indicator's progress property to the task's progress property
        progressIndicator.progressProperty().bind(uploadTask.progressProperty());

        // Define what happens when the task succeeds (on the JavaFX Application Thread)
        uploadTask.setOnSucceeded(e -> {
            Platform.runLater(() -> {
                progressAlert.close(); // Close the progress alert
                String downloadUrl = uploadTask.getValue(); // Get the returned download URL
                onUploadComplete.accept(downloadUrl); // Execute the callback with the URL
                showAlert("Success", "Image uploaded successfully!");
            });
        });

        // Define what happens when the task fails (on the JavaFX Application Thread)
        uploadTask.setOnFailed(e -> {
            Platform.runLater(() -> {
                progressAlert.close(); // Close the progress alert
                Throwable cause = uploadTask.getException(); // Get the exception that caused the failure
                showAlert("Error", "Failed to upload image: " + (cause != null ? cause.getMessage() : "Unknown error"));
                cause.printStackTrace(); // Print stack trace for debugging
            });
        });

        // Start the task in a new background thread
        new Thread(uploadTask).start();
        progressAlert.show(); // Show the progress alert immediately
    }

    /**
     * Displays an informational alert dialog to the user.
     *
     * @param title   The title of the alert dialog.
     * @param message The content message of the alert dialog.
     */
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null); // No header text
        alert.setContentText(message);
        alert.showAndWait(); // Show the alert and wait for user to close i
    }
}