package com.meshminds.View;

import java.util.List;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.meshminds.Controller.Dataservice;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.stage.Stage;

public class OrphanCards {

    // --- Instance variables ---
    Stage orphanCard_Stage;
    Scene orphanCard_Scene, orphanInfo_Scene;
    List<QueryDocumentSnapshot> orphanagecardsData;
    Dataservice dl = new Dataservice();

    // --- Filter states ---
    private String currentSearchText = "";
    private String currentFilterType = "Orphanage"; // Default for this page

    private VBox cardsBox;

    public void setOrphanCard_Stage(Stage orphanCard_Stage) {
        this.orphanCard_Stage = orphanCard_Stage;
    }

    public void setOrphanCard_Scene(Scene orphanCard_Scene) {
        this.orphanCard_Scene = orphanCard_Scene;
    }

    public ScrollPane getOrphanCardsPane() {
        try {
            // Fetch from "Orphanage Details" collection as per your database structure
            orphanagecardsData = dl.getAllData("Orphanage Details");
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Error fetching orphanage data from Firestore: " + e.getMessage());
        }

        Navbar nav = new Navbar();
        nav.setNavBar_Stage(orphanCard_Stage);
        HBox navBar = nav.createNavbar();

        // --- Search and Filter Row ---
        TextField searchBar = new TextField();
        searchBar.setPromptText("Search by name, city, or description...");
        searchBar.setPrefWidth(700);
        searchBar.textProperty().addListener((obs, oldVal, newVal) -> {
            currentSearchText = newVal.toLowerCase();
            displayOrphanCards();
        });
        // ... (styling is the same)

        // --- Cards Container ---
        cardsBox = new VBox(15);
        cardsBox.setAlignment(Pos.TOP_CENTER);

        displayOrphanCards(); // Initial display of cards

        VBox main = new VBox(20, navBar, searchBar, cardsBox);
        //main.setPadding(new Insets(20));
        main.setAlignment(Pos.TOP_CENTER);

        ScrollPane sp = new ScrollPane(main);
        sp.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        sp.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        sp.setFitToWidth(true);
        sp.setStyle("-fx-background-color: #f8f8f8; -fx-border-color: transparent;");

        return sp;
    }

    private void displayOrphanCards() {
        cardsBox.getChildren().clear();

        if (orphanagecardsData == null || orphanagecardsData.isEmpty()) {
            cardsBox.getChildren().add(new Label("No Orphanages found."));
            return;
        }

        boolean cardsAdded = false;
        for (QueryDocumentSnapshot doc : orphanagecardsData) {
            // ✅ FIX: Get the unique Document ID. This is the key to identifying the orphanage.
            String orgId = doc.getId();
            
            String orgName = doc.getString("Name");
            String city = doc.getString("City"); // Assuming you have a 'City' field
            String description = doc.getString("description");
            String imageUrl = doc.getString("imageUrl");

            // Basic filtering logic
            boolean matchesSearch = currentSearchText.isEmpty() ||
                                    (orgName != null && orgName.toLowerCase().contains(currentSearchText)) ||
                                    (city != null && city.toLowerCase().contains(currentSearchText));

            if (matchesSearch) {
                // Facilities are hardcoded for now as per the original structure
                String[] facilities = {"Education", "Nutritious Food", "Healthcare", "Recreational Activities"};
                
                HBox card = createOrphanageCard(
                    orgId, // ✅ FIX: Pass the unique ID to the card creation method.
                    orgName,
                    "Location : " + (city != null ? city : "N/A"),
                    facilities,
                    description,
                    imageUrl
                );
                cardsBox.getChildren().add(card);
                cardsAdded = true;
            }
        }

        if (!cardsAdded) {
            cardsBox.getChildren().add(new Label("No Orphanages matching your search."));
        }
    }

    // ✅ FIX: Renamed method for clarity and added 'orgId' parameter.
    private HBox createOrphanageCard(String orgId, String name, String location, String[] facilities, String description, String imagePath) {
        ImageView imageView = createRoundedImage(imagePath);

        HBox card = new HBox(50);
        card.setPadding(new Insets(20));
        card.setStyle("-fx-background-color: white; -fx-border-color: lightgray; -fx-border-radius: 20; -fx-background-radius: 20;");
        card.setAlignment(Pos.CENTER_LEFT);
        card.setEffect(new DropShadow(5, Color.rgb(200, 200, 200, 0.3)));
        card.setMaxWidth(1400);

        VBox detailsBox = new VBox(10);

        Text nameText = new Text(name);
        nameText.setFont(Font.font("Candara", FontWeight.BOLD, 25));

        HBox facilitiesBox = new HBox(15);
        for (String facility : facilities) {
            Text facilityText = new Text(facility);
            facilityText.setFont(Font.font("Candara", FontWeight.BOLD, 17));
            facilitiesBox.getChildren().add(facilityText);
        }

        Text descText = new Text(description);
        descText.setFont(Font.font("Candara", 15));
        descText.setWrappingWidth(500);

        HBox locBtnBox = new HBox();
        locBtnBox.setAlignment(Pos.CENTER_LEFT);

        Text locationTxt = new Text(location);
        locationTxt.setFont(Font.font("Candara", FontWeight.BOLD, 17));
        HBox locationBox = new HBox(5, new Label("📍"), locationTxt);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button viewDetails = new Button("View Details");
        viewDetails.setTextFill(Color.WHITE);
        viewDetails.setPrefWidth(150);
        viewDetails.setPrefHeight(40);
        viewDetails.setStyle("-fx-background-color: rgba(250, 169, 169, 1); -fx-background-radius: 20; -fx-cursor: hand;");

        // ✅ FIX: The button's action now uses the specific 'orgId' for the card.
        viewDetails.setOnAction(event -> {
            initOrphanInfo(orgId); // Pass the correct ID to the details page
            orphanCard_Stage.setScene(orphanInfo_Scene);
        });

        locBtnBox.getChildren().addAll(locationBox, spacer, viewDetails);
        detailsBox.getChildren().addAll(nameText, facilitiesBox, new TextFlow(descText), locBtnBox);
        card.getChildren().addAll(imageView, detailsBox);

        return card;
    }

    private ImageView createRoundedImage(String imagePath) {
        ImageView imageView = new ImageView();
        try {
            // Use a default image if the path from Firestore is null or empty
            String finalImagePath = (imagePath != null && !imagePath.isEmpty()) ? imagePath : "assets/Images/Orphanage/orphanage_default.jpg";
            Image image = new Image(finalImagePath, true); // true = background loading
            imageView.setImage(image);
        } catch (Exception e) {
            System.err.println("Failed to load image: " + imagePath);
            // Fallback placeholder image
            imageView.setImage(new Image("https://placehold.co/300x200/f0f0f0/999999?text=Image+Not+Found"));
        }
        imageView.setFitWidth(300);
        imageView.setFitHeight(200);
        imageView.setPreserveRatio(false);

        Rectangle clip = new Rectangle(300, 200);
        clip.setArcWidth(30);
        clip.setArcHeight(30);
        imageView.setClip(clip);

        return imageView;
    }

    // ✅ FIX: This method now accepts the specific organization ID.
    public void initOrphanInfo(String orgId) {
        // Create the details page with the specific ID
        OrphanInfo1 orphanInfo1 = new OrphanInfo1(orgId);
        orphanInfo1.setOrphanInfoStage(orphanCard_Stage);
        
        orphanInfo_Scene = new Scene(orphanInfo1.createOrphan1(this::handleReturnToOrphanCardsList), 1500, 800);
        orphanInfo1.setOrphanInfoScene(orphanInfo_Scene);
    }

    private void handleReturnToOrphanCardsList() {
        orphanCard_Stage.setScene(orphanCard_Scene);
    }
}