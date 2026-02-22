package com.meshminds.View;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.google.cloud.firestore.DocumentSnapshot;
import com.meshminds.Controller.Dataservice;

import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class OrphanInfo1 {

    Scene orphanInfo_Scene, admissionForm_Scene, fundraisescene, EventScene;
    Stage orphanInfo_Stage;

    // UI elements that will be updated with data
    private ImageView mainImageView;
    private Text nameText;
    private Text countText;
    private Text estYearText;
    private Text founderText;
    private VBox descriptionVBox;
    private VBox missionVBox;
    private HBox galleryHBox;

    private final String organizationId;

    public OrphanInfo1(String orgId) {
        this.organizationId = orgId;
    }

    public void setOrphanInfoStage(Stage orphanInfo_Stage) {
        this.orphanInfo_Stage = orphanInfo_Stage;
    }

    public void setOrphanInfoScene(Scene orphanInfo_Scene) {
        this.orphanInfo_Scene = orphanInfo_Scene;
    }

    public ScrollPane createOrphan1(Runnable back) {
        // Build the UI structure with "Loading..." placeholders.
        mainImageView = new ImageView();
        mainImageView.setFitHeight(374);
        mainImageView.setFitWidth(600);
        mainImageView.setPreserveRatio(false);
        Rectangle clip = new Rectangle(600, 374);
        clip.setArcWidth(40);
        clip.setArcHeight(40);
        mainImageView.setClip(clip);

        nameText = new Text("Loading...");
        nameText.setFont(Font.font("Candara", FontWeight.BOLD, 20));

        countText = new Text("Count - ...");
        countText.setFont(Font.font("Candara", FontWeight.BOLD, 20));

        estYearText = new Text("Established Year - ...");
        estYearText.setFont(Font.font("Candara", FontWeight.BOLD, 20));

        founderText = new Text(); // Initially empty
        founderText.setFont(Font.font("Candara", FontWeight.BOLD, 20));

        descriptionVBox = new VBox(10, new Text("Loading description..."));
        missionVBox = new VBox(10, new Text("Loading mission..."));

        Text missionTitle = new Text("Our Mission");
        missionTitle.setFont(Font.font("Candara", FontWeight.BOLD, 20));

        Button admitBtn = new Button("Admit now");
        admitBtn.setPrefHeight(40);
        admitBtn.setPrefWidth(150);
        admitBtn.setStyle(
                "-fx-background-color: rgba(250, 169, 169, 1); -fx-text-fill: white; -fx-background-radius: 22; -fx-font-size: 14px;");
        admitBtn.setOnAction(event -> {
            initAdmitForm();
            orphanInfo_Stage.setScene(admissionForm_Scene);
        });

        HBox nameCountBox = new HBox(400, nameText, countText);
        VBox detailsContentVBox = new VBox(20, nameCountBox, estYearText, founderText, descriptionVBox, missionTitle,
                missionVBox, new HBox(admitBtn));
        detailsContentVBox.setStyle("-fx-background-radius: 23; -fx-background-color: rgb(255, 255, 255);");
        detailsContentVBox.setPadding(new Insets(20));

        HBox topDetailsHBox = new HBox(30, mainImageView, detailsContentVBox);
        topDetailsHBox.setPadding(new Insets(10, 10, 10, 0));

        // --- Facilities Section (Hardcoded) ---
        Text facilityTitle = new Text("Facilities & Care Provided");
        facilityTitle.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-font-family: 'Candara';");
        HBox facilities = new HBox(50,
                createFacilityBox("🏥", "Medical Care"), createFacilityBox("🧑‍🤝‍🧑", "Social Activities"),
                createFacilityBox("🛏", "Comfortable Living"), createFacilityBox("💆", "Therapeutic Services"),
                createFacilityBox("🛎", "Daily Assistance"), createFacilityBox("⭐", "Nutritious Meals"));
        facilities.setAlignment(Pos.CENTER);

        // --- Gallery Section ---
        Label galleryTitle = new Label("Our Gallery");
        galleryTitle.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-font-family: 'Candara';");

        galleryHBox = new HBox(20);
        galleryHBox.setAlignment(Pos.CENTER_LEFT);
        galleryHBox.setPadding(new Insets(15));
        galleryHBox.getChildren().add(new Label("Loading gallery...")); // Placeholder

        ScrollPane galleryScrollPane = new ScrollPane(galleryHBox);
        galleryScrollPane.setPrefHeight(280);
        galleryScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        galleryScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        // --- Support Us Section (Hardcoded) ---
        VBox supportNav = new VBox(20);
        supportNav.setAlignment(Pos.CENTER);
        supportNav.setPadding(new Insets(20));
        supportNav.setStyle("-fx-background-color: linear-gradient(to right, #fae5ebff, #ffcaeaff);");
        Text slogan = new Text("Support Us");
        slogan.setFont(Font.font("Candara", FontWeight.BOLD, 28));
        Text slogan2 = new Text("Be a part of this family");
        slogan2.setFont(Font.font("Candara", FontWeight.BOLD, 20));
        Button fundBtn = new Button("Donate");
        Button eventBtn = new Button("Organise Event");
        fundBtn.setOnAction(new EventHandler<ActionEvent>() {

            @Override
            public void handle(ActionEvent arg0) {
                initFundRaise();
                orphanInfo_Stage.setScene(fundraisescene);
            }

        });
        eventBtn.setOnAction(new EventHandler<ActionEvent>() {

            @Override
            public void handle(ActionEvent arg0) {
                initEvents();
                orphanInfo_Stage.setScene(EventScene);
            }

        });
        HBox btns = new HBox(30, fundBtn, eventBtn);
        btns.setAlignment(Pos.CENTER);
        supportNav.getChildren().addAll(slogan, slogan2, btns);

        // --- Final Layout ---
        VBox mainLayout = new VBox(30, topDetailsHBox, facilityTitle, facilities, galleryTitle, galleryScrollPane,
                supportNav);
        mainLayout.setPadding(new Insets(10));

        ScrollPane scrollPane = new ScrollPane(mainLayout);
        scrollPane.setFitToWidth(true);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        // ScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        // Start loading the data now that the UI structure is defined
        loadOrphanageData();

        return scrollPane;
    }

    private void loadOrphanageData() {
        Task<Map<String, Object>> dataLoadingTask = new Task<>() {
            @Override
            protected Map<String, Object> call() throws Exception {
                // ✅ FIX: Added debugging to the console. CHECK YOUR CONSOLE OUTPUT.
                System.out.println("Attempting to fetch data for organization ID: '" + organizationId + "'");

                Dataservice ds = new Dataservice();
                Map<String, Object> results = new HashMap<>();

                // 1. Fetch the main document
                DocumentSnapshot doc = ds.getDocument("Orphanage Details", organizationId);
                if (doc != null && doc.exists()) {
                    System.out.println("SUCCESS: Found main document for '" + organizationId + "'");
                    results.put("details", doc.getData());
                } else {
                    System.out.println("ERROR: Main document NOT FOUND for ID: '" + organizationId + "'");
                    results.put("details", null); // Explicitly put null if not found
                }

                // 2. Fetch the gallery subcollection
                List<Map<String, Object>> gallery = ds.getDocumentsFromSubcollection1("Orphanage Details",
                        organizationId, "gallery");
                if (gallery != null && !gallery.isEmpty()) {
                    System.out.println("SUCCESS: Found " + gallery.size() + " images in gallery subcollection.");
                } else {
                    System.out.println(
                            "INFO: Gallery subcollection is empty or not found for ID: '" + organizationId + "'");
                }
                results.put("gallery", gallery);

                return results;
            }
        };

        dataLoadingTask.setOnSucceeded(event -> {
            Map<String, Object> results = dataLoadingTask.getValue();

            Platform.runLater(() -> {
                Map<String, Object> details = (Map<String, Object>) results.get("details");
                if (details != null) {
                    nameText.setText((String) details.getOrDefault("Name", "Name not found"));
                    countText.setText("Count - " + details.getOrDefault("Count", "N/A"));
                    estYearText.setText("Established Year - " + details.getOrDefault("EstYear", "N/A"));

                    descriptionVBox.getChildren().clear();
                    Text descText = new Text((String) details.getOrDefault("description", "No description available."));
                    descText.setWrappingWidth(800); // Adjust width based on your layout
                    descriptionVBox.getChildren().add(descText);

                    missionVBox.getChildren().clear();
                    Text missionText = new Text(
                            (String) details.getOrDefault("mission", "No mission statement available."));
                    missionText.setWrappingWidth(800); // Adjust width based on your layout
                    missionVBox.getChildren().add(missionText);

                    String imageUrl = (String) details.get("imageUrl");
                    if (imageUrl != null && !imageUrl.isEmpty()) {
                        mainImageView.setImage(new Image(imageUrl, true));
                    } else {
                        mainImageView.setImage(new Image("assets\\Images\\Orphanage\\orphan_2.jpg"));
                    }
                } else {
                    // ✅ FIX: Better UI feedback if the document was not found.
                    nameText.setText("Organization '" + organizationId + "' not found.");
                    countText.setText("");
                    estYearText.setText("");
                }

                List<Map<String, Object>> gallery = (List<Map<String, Object>>) results.get("gallery");
                galleryHBox.getChildren().clear();
                if (gallery != null && !gallery.isEmpty()) {
                    for (Map<String, Object> imageData : gallery) {
                        String imageUrl = (String) imageData.get("url");
                        if (imageUrl != null) {
                            ImageView galleryImageView = new ImageView(new Image(imageUrl, true));
                            galleryImageView.setFitHeight(250);
                            galleryImageView.setFitWidth(400);
                            galleryImageView.setPreserveRatio(false);
                            galleryHBox.getChildren().add(galleryImageView);
                        }
                    }
                } else {
                    galleryHBox.getChildren().add(new Label("No images found in gallery."));
                }
            });
        });

        dataLoadingTask.setOnFailed(event -> {
            dataLoadingTask.getException().printStackTrace();
            Platform.runLater(() -> nameText.setText("Error loading data. See console for details."));
        });

        new Thread(dataLoadingTask).start();
    }

    private VBox createFacilityBox(String icon, String title) {
        Label iconLabel = new Label(icon);
        iconLabel.setFont(Font.font(24));
        Text titleText = new Text(title);
        titleText.setFont(Font.font("Arial", FontWeight.MEDIUM, 14));
        VBox box = new VBox(iconLabel, titleText);
        box.setPadding(new Insets(20));
        box.setAlignment(Pos.CENTER);
        box.setStyle("-fx-border-color: rgba(250, 169, 169, 1); -fx-background-radius: 20;");
        return box;
    }

    // --- Navigation Initializer Methods ---
    private void initAdmitForm() {
        AdmissionForm admitFormObj = new AdmissionForm();
        admitFormObj.setAdmissionForm_Stage(orphanInfo_Stage);
        admissionForm_Scene = new Scene(admitFormObj.createscene(this::handleBackButton), 1000, 800);
        admitFormObj.setAdmissionForm_Scene(admissionForm_Scene);
    }

    public void initFundRaise() {
        FundRaise fundRaise = new FundRaise();
        fundRaise.setFundraisestage(orphanInfo_Stage);
        fundraisescene = new Scene(fundRaise.createscene(this::handleBackButton), 1000, 800);
        fundRaise.setFundraisescene(fundraisescene);
    }

    public void initEvents() {
        Events event = new Events();
        event.setEventstage(orphanInfo_Stage);
        EventScene = new Scene(event.createScene(this::handleBackButton), 1000, 800);
        event.setEventScene(EventScene);
    }

    private void handleBackButton() {
        orphanInfo_Stage.setScene(orphanInfo_Scene);
    }
}