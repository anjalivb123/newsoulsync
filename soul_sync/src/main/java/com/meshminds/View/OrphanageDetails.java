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
import java.util.function.Consumer;

import com.meshminds.Controller.Dataservice;

import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class OrphanageDetails {

    private final String bucket = "apibinding-80db1.firebasestorage.app";
    private static final String STORAGE_BASE_PATH = "Orphanage/";

    // ✅ FIX: 'nameField' is promoted to an instance variable.
    // This is the essential change to allow the Gallery section to know the
    // organization's name.
    private TextField nameField;
    private String additionalImageUrl;

    Stage orphanDetails_Stage;
    Scene orphanDetails_Scene;

    public void setOrphanDetails_Stage(Stage orphanDetails_Stage) {
        this.orphanDetails_Stage = orphanDetails_Stage;
    }

    public void setOrphanDetails_Scene(Scene orphanDetails_Scene) {
        this.orphanDetails_Scene = orphanDetails_Scene;
    }

    public ScrollPane getOrphanageDetailsContent(Runnable back) {
        VBox main = new VBox(20);
        main.setPadding(new Insets(20));
        main.setAlignment(Pos.CENTER);
        main.setStyle("-fx-background-color: rgba(250, 242, 242, 1);");

        Button backButton = new Button("← Back");
        backButton.setStyle(
                "-fx-background-color: transparent; -fx-text-fill: #C12269; -fx-font-size: 14; -fx-font-weight: bold;");
        backButton.setOnAction(e -> back.run());

        main.getChildren().addAll(
                backButton,
                createAdditionalDetailsSection(),
                //createFacilitiesSection(),
                createGallerySection(),
                createEventsSection());

        ScrollPane scrollPane = new ScrollPane(main);
        scrollPane.setFitToWidth(true);
        return scrollPane;
    }

    private VBox createAdditionalDetailsSection() {
        VBox section = createSectionBox("Additional Organization Details");
        section.setMaxWidth(1000);
        GridPane grid = new GridPane();
        grid.setHgap(20);
        grid.setVgap(15);
        grid.setPadding(new Insets(10));

        // ✅ FIX: Initializing the instance variable 'nameField'.
        nameField = new TextField();
        nameField.setPromptText("Enter organization name");
        // ... (rest of the fields are created locally as in your original code)
        TextField estYearField = new TextField();
        estYearField.setPrefWidth(900);
        estYearField.setPrefHeight(50);

        TextField residentCountField = new TextField();
        residentCountField.setPrefWidth(900);
        residentCountField.setPrefHeight(50);

        TextArea orgDescArea = new TextArea();
        orgDescArea.setPrefWidth(900);
        orgDescArea.setPrefHeight(80);

        TextArea missionArea = new TextArea();
        missionArea.setPrefWidth(900);
        missionArea.setPrefHeight(80);

        nameField.setPrefWidth(900);
        nameField.setPrefHeight(50);

        // --- UI Layout (Unchanged) ---
        VBox nameBox = new VBox(5, new Label("Organization Name"), nameField);
        grid.add(nameBox, 0, 0, 2, 1);
        VBox estYearBox = new VBox(5, new Label("Establishment Year"), estYearField);
        grid.add(estYearBox, 0, 1);
        VBox residentCountBox = new VBox(5, new Label("Number of Residents"), residentCountField);
        grid.add(residentCountBox, 1, 1);
        VBox orgDescBox = new VBox(5, new Label("Organization Description"), orgDescArea);
        grid.add(orgDescBox, 0, 2, 2, 1);
        VBox missionBox = new VBox(5, new Label("Organization Mission"), missionArea);
        grid.add(missionBox, 0, 3, 2, 1);

        grid.setAlignment(Pos.CENTER);

        Button uploadImageBtn = new Button("Upload Image");
        uploadImageBtn.setStyle("-fx-background-color: rgb(250,169,169)");
        uploadImageBtn.setOnAction(event -> handleImageUpload(
                url -> additionalImageUrl = url,
                "additional/"));

        Button submitBtn = new Button("Submit Details");
        submitBtn.setStyle("-fx-background-color: rgb(250,169,169)");
        submitBtn.setOnAction(e -> {
            String orgKey = nameField.getText();
            if (orgKey == null || orgKey.trim().isEmpty()) {
                showAlert("Validation Error", "Organization name cannot be empty");
                return;
            }
            Map<String, Object> addDetails = new HashMap<>();
            addDetails.put("Name", nameField.getText());
            addDetails.put("EstYear", estYearField.getText());
            addDetails.put("Count", residentCountField.getText());
            addDetails.put("description", orgDescArea.getText());
            addDetails.put("mission", missionArea.getText());
            addDetails.put("imageUrl", additionalImageUrl);

            try {
                new Dataservice().adddata1("Orphanage Details", orgKey, addDetails);
                showAlert("Success", "Additional details added successfully!");
            } catch (Exception e1) {
                e1.printStackTrace();
                showAlert("Error", "Failed to add additional details: " + e1.getMessage());
            }
        });

        HBox btnBox = new HBox(10, uploadImageBtn, submitBtn);
        btnBox.setAlignment(Pos.CENTER_RIGHT);
        section.getChildren().addAll(grid, btnBox);
        return section;
    }

    // private VBox createFacilitiesSection() {
    // // --- UI and Logic (Unchanged) ---
    // VBox section = createSectionBox("Add Facilities (Up to 6)");
    // section.setMaxWidth(1000);
    // FlowPane facilityGrid = new FlowPane(20, 20);
    // facilityGrid.setPadding(new Insets(10));
    // for (int i = 0; i < 2; i++) {
    // VBox facilityCard = new VBox(10);
    // facilityCard.setPrefSize(200, 250);
    // facilityCard.setAlignment(Pos.TOP_CENTER);
    // StackPane placeholder = new StackPane(new Label("Facility Image"));
    // VBox nameBox = new VBox(5, new Label("Facility Name"), new TextField());
    // Button uploadBtn = new Button("Upload Image");
    // facilityCard.getChildren().addAll(placeholder, nameBox, uploadBtn);
    // facilityGrid.getChildren().add(facilityCard);
    // }
    // Button addFacilityBtn = new Button("+ Add Facility");
    // section.getChildren().addAll(facilityGrid, new HBox(addFacilityBtn));
    // return section;
    // }

    private VBox createGallerySection() {
        // --- UI (Unchanged) ---
        VBox section = createSectionBox("Gallery (Up to 6 Images)");
        section.setMaxWidth(1000);
        section.setAlignment(Pos.CENTER_LEFT);
        TilePane galleryContainer = new TilePane();
        galleryContainer.setHgap(15);
        galleryContainer.setVgap(15);
        galleryContainer.setPadding(new Insets(10));
        for (int i = 0; i < 3; i++) {
            VBox wrapper = new VBox(5);
            Label imageLabel = new Label("Gallery Image " + (i + 1));
            StackPane card = new StackPane(new Label("Image"));
            card.setPrefSize(180, 220);
            wrapper.getChildren().addAll(imageLabel, card);
            galleryContainer.getChildren().add(wrapper);
        }
        Button uploadGalleryBtn = new Button("+ Upload Image");
        uploadGalleryBtn.setStyle(
                "-fx-background-color: rgba(193,34,105,1); -fx-text-fill: white; -fx-font-weight: bold; -fx-border-radius: 10; -fx-background-radius: 10;");

        // ✅ FIX: Logic is added to the upload button while keeping the original UI.
        uploadGalleryBtn.setOnAction(event -> {
            String parentOrgId = nameField.getText();
            if (parentOrgId == null || parentOrgId.trim().isEmpty()) {
                showAlert("Validation Error",
                        "Please enter the 'Organization Name' in the section above before adding to the gallery.");
                return;
            }
            String subfolder = parentOrgId + "/gallery/";
            Consumer<String> saveUrlToFirestore = downloadUrl -> {
                Dataservice ds = new Dataservice();
                String imageDocId = UUID.randomUUID().toString();
                Map<String, Object> galleryData = new HashMap<>();
                galleryData.put("url", downloadUrl);
                galleryData.put("uploadedAt", System.currentTimeMillis());
                try {
                    ds.addDocumentToSubcollection1("Orphanage Details", parentOrgId, "gallery", imageDocId,
                            galleryData);
                    System.out.println("Gallery image saved to Firestore for " + parentOrgId);
                } catch (Exception e) {
                    e.printStackTrace();
                    showAlert("Firestore Error", "Failed to save gallery image URL to the database.");
                }
            };
            handleImageUpload(saveUrlToFirestore, subfolder);
        });

        HBox uploadBtnContainer = new HBox(uploadGalleryBtn);
        uploadBtnContainer.setAlignment(Pos.CENTER_LEFT);
        section.getChildren().addAll(galleryContainer, uploadBtnContainer);
        return section;
    }

    private VBox createEventsSection() {
        // --- UI and Logic (Unchanged as per your request) ---
        VBox section = createSectionBox("Add Upcoming Events");
        section.setMaxWidth(1000);
        section.setAlignment(Pos.CENTER_LEFT);
        GridPane formGrid = new GridPane();
        formGrid.setHgap(20);
        formGrid.setVgap(15);
        formGrid.setPadding(new Insets(10));
        TextField orphanageTitleField = new TextField();
        orphanageTitleField.setPrefWidth(900);
        orphanageTitleField.setPrefHeight(50);

        TextField categoryField = new TextField();
        categoryField.setPrefWidth(900);
        categoryField.setPrefHeight(50);

        TextField locationField = new TextField();
        locationField.setPrefWidth(900);
        locationField.setPrefHeight(50);

        TextField feeField = new TextField();
        feeField.setPrefWidth(900);
        feeField.setPrefHeight(50);

        DatePicker datePicker = new DatePicker();
        datePicker.setPrefWidth(900);
        datePicker.setPrefHeight(50);

        TextField timeField = new TextField();
        timeField.setPrefWidth(900);
        timeField.setPrefHeight(50);

        formGrid.add(new VBox(5, new Label("Orphanage Title"), orphanageTitleField), 0, 0);
        formGrid.add(new VBox(5, new Label("Event Category"), categoryField), 1, 0);
        formGrid.add(new VBox(5, new Label("Location"), locationField), 0, 1);
        formGrid.add(new VBox(5, new Label("Entry Fees"), feeField), 1, 1);
        formGrid.add(new VBox(5, new Label("Event Date"), datePicker), 0, 2);
        formGrid.add(new VBox(5, new Label("Event Time"), timeField), 1, 2);
        Button addEventBtn = new Button("Add Event");
        addEventBtn.setStyle("-fx-background-color: rgb(250,169,169)");
        
        formGrid.add(new HBox(10, addEventBtn), 0, 3, 2, 1);

        TextArea descArea = new TextArea();
        formGrid.add(new VBox(5, new Label("Event Description"), descArea), 0, 4, 2, 1);
        descArea.setPrefWidth(900);
        descArea.setPrefHeight(80);
        Button uploadImageBtn = new Button("Upload Event Image");
        uploadImageBtn.setStyle("-fx-background-color: rgb(250,169,169)");
        addEventBtn.setOnAction(event -> {
            Dataservice eventObj = new Dataservice();
            String orphName = orphanageTitleField.getText();
            Map<String, Object> orphDetails = new HashMap<>();
            orphDetails.put("orphTitle", orphName);
            orphDetails.put("category", categoryField.getText());
            orphDetails.put("location", locationField.getText());
            orphDetails.put("enteryFess", feeField.getText());
            orphDetails.put("date", datePicker.getValue() != null ? datePicker.getValue().toString() : "");
            orphDetails.put("time", timeField.getText());
            orphDetails.put("desc", descArea.getText());
            if (orphName != null && !orphName.trim().isEmpty()) {
                try {
                    eventObj.adddata("Events", orphName, orphDetails);
                    System.out.println("Event added successfully");
                } catch (Exception e1) {
                    e1.printStackTrace();
                }
            }
        });
        section.getChildren().addAll(formGrid, new HBox(uploadImageBtn));
        return section;
    }

    private void handleImageUpload(Consumer<String> onUploadComplete, String subfolder) {
        // This generic upload method remains the same
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Select Image");
        chooser.getExtensionFilters()
                .add(new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg", "*.gif"));
        File file = chooser.showOpenDialog(orphanDetails_Stage);
        if (file == null)
            return;

        ProgressIndicator progressIndicator = new ProgressIndicator();
        Alert progressAlert = new Alert(Alert.AlertType.INFORMATION);
        progressAlert.setTitle("Uploading Image");
        progressAlert.setHeaderText("Please wait...");
        progressAlert.setGraphic(progressIndicator);
        progressAlert.getDialogPane().lookupButton(ButtonType.OK).setVisible(false);

        Task<String> uploadTask = new Task<>() {
            @Override
            protected String call() throws Exception {
                String fileName = UUID.randomUUID().toString();
                String pathInStorage = STORAGE_BASE_PATH + subfolder + fileName;
                String uploadUrl = "https://firebasestorage.googleapis.com/v0/b/" + bucket + "/o?uploadType=media&name="
                        +
                        URLEncoder.encode(pathInStorage, "UTF-8");
                HttpURLConnection conn = (HttpURLConnection) new URL(uploadUrl).openConnection();
                conn.setDoOutput(true);
                conn.setRequestMethod("POST");
                conn.setRequestProperty("Content-Type", "image/png");
                try (OutputStream out = conn.getOutputStream(); FileInputStream in = new FileInputStream(file)) {
                    byte[] buffer = new byte[4096];
                    int bytesRead;
                    long totalBytesRead = 0;
                    long fileSize = file.length();
                    while ((bytesRead = in.read(buffer)) != -1) {
                        out.write(buffer, 0, bytesRead);
                        totalBytesRead += bytesRead;
                        updateProgress(totalBytesRead, fileSize);
                    }
                }
                if (conn.getResponseCode() == 200) {
                    return "https://firebasestorage.googleapis.com/v0/b/" + bucket + "/o/" +
                            URLEncoder.encode(pathInStorage, "UTF-8") + "?alt=media";
                } else {
                    throw new Exception("Failed to upload image. Response code: " + conn.getResponseCode() + " "
                            + conn.getResponseMessage());
                }
            }
        };

        progressIndicator.progressProperty().bind(uploadTask.progressProperty());
        uploadTask.setOnSucceeded(e -> {
            Platform.runLater(() -> {
                progressAlert.close();
                String downloadUrl = uploadTask.getValue();
                onUploadComplete.accept(downloadUrl);
                showAlert("Success", "Image uploaded successfully!");
            });
        });
        uploadTask.setOnFailed(e -> {
            Platform.runLater(() -> {
                progressAlert.close();
                Throwable cause = uploadTask.getException();
                showAlert("Error", "Failed to upload image: " + (cause != null ? cause.getMessage() : "Unknown error"));
                if (cause != null)
                    cause.printStackTrace();
            });
        });
        new Thread(uploadTask).start();
        progressAlert.show();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private VBox createSectionBox(String title) {
        VBox box = new VBox(10);
        box.setPadding(new Insets(20));
        box.setStyle("-fx-background-color: white; -fx-border-color: lightgray; -fx-border-radius: 6;");
        Label heading = new Label(title);
        heading.setFont(Font.font("Candara", FontWeight.BOLD, 18));
        box.getChildren().add(heading);
        return box;
    }
}