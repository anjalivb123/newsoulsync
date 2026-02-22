package com.meshminds.View;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutionException;

import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.meshminds.Configuration.Initialization;
import com.meshminds.Controller.Dataservice;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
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

public class OldAgeHomeList {

    Stage OldAgeHomeList_Stage;
    Scene OldAgeHomeList_Scene, OldAgeHome1_Scene;
    List<QueryDocumentSnapshot> oldagecardsData; // Stores fetched organization data
    Dataservice dl = new Dataservice();

    // --- Make cardsBox an instance variable ---
    private VBox cardsBox; // Declared as instance variable here

    // --- Current filter state (for future filtering by Location/Facilities) ---
    private String currentSearchText = "";
    private String currentFilterType = "OldAge"; 

    public void setOldAgeHomeList_Stage(Stage oldAgeHomeList_Stage) {
        this.OldAgeHomeList_Stage = oldAgeHomeList_Stage;
    }

    public void setOldAgeHomeList_Scene(Scene oldAgeHomeList_Scene) {
        this.OldAgeHomeList_Scene = oldAgeHomeList_Scene;
    }

    public void setOldAgeHome1_Scene(Scene oldAgeHome1_Scene) {
        this.OldAgeHome1_Scene = oldAgeHome1_Scene;
    }

    public ScrollPane getOldAgeHomeListPane() {
        // --- Fetch data from Firestore ---
        try {
            oldagecardsData = dl.getAllData("Organization"); 
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Error fetching organization data for Old Age Home list: " + e.getMessage());
        }

        Navbar nav = new Navbar();
        nav.setNavBar_Stage(OldAgeHomeList_Stage);
        HBox navBar = nav.createNavbar();

        // Search and Filter Row
        TextField searchBar = new TextField();
        searchBar.setPromptText("Search...");
        searchBar.setPrefWidth(700);
        searchBar.setPrefHeight(40);
        searchBar.setStyle(
                "-fx-background-color: white; -fx-background-radius: 10; -fx-border-radius: 10; -fx-border-width: 1; -fx-border-color: lightgray; -fx-prompt-text-fill: darkgray;");
        
        // Add listener for search to trigger display refresh
        searchBar.textProperty().addListener((obs, oldVal, newVal) -> {
            currentSearchText = newVal.toLowerCase();
            displayOldAgeHomeCards(); // Call without argument
        });

        Label searchIcon = new Label("\uD83D\uDD0D");
        searchIcon.setTextFill(Color.DARKGRAY);
        searchIcon.setFont(Font.font(18));
        StackPane searchBox = new StackPane(searchBar, searchIcon);
        StackPane.setAlignment(searchIcon, Pos.CENTER_RIGHT);
        StackPane.setMargin(searchIcon, new Insets(0, 15, 0, 0));

        ComboBox<String> filterBox = new ComboBox<>();
        filterBox.setPromptText("Filter by");
        filterBox.getItems().addAll("All", "Orphanage", "OldAge");
        filterBox.setValue("OldAge"); // Set default selected value in ComboBox
        filterBox.setPrefWidth(100);
        filterBox.setPrefHeight(40);
        filterBox.setStyle(
                "-fx-background-color: white; -fx-background-radius: 10; -fx-border-radius: 10; -fx-border-width: 1; -fx-border-color: lightgray; -fx-prompt-text-fill: darkgray;");
        
        filterBox.valueProperty().addListener((obs, oldVal, newVal) -> {
            currentFilterType = (newVal != null) ? newVal : "All";
            displayOldAgeHomeCards(); // Call without argument
        });


        HBox searchFilterRow = new HBox(30, searchBox, filterBox);
        searchFilterRow.setPrefWidth(700);
        searchFilterRow.setAlignment(Pos.CENTER);
        VBox.setMargin(searchFilterRow, new Insets(20, 0, 20, 0));

        // Cards Container - Initialize the instance variable here
        cardsBox = new VBox(15); 
        cardsBox.setAlignment(Pos.TOP_CENTER);

        // Initial display of cards when the pane is created
        displayOldAgeHomeCards(); // Call without argument

        VBox main = new VBox(20, navBar, searchFilterRow, cardsBox);
        //main.setPadding(new Insets(20));
        main.setAlignment(Pos.TOP_CENTER);

        ScrollPane sp = new ScrollPane(main);
        sp.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        sp.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        sp.setFitToWidth(true);
        sp.setStyle("-fx-background-color: #f8f8f8; -fx-border-color: transparent;");

        return sp;
    }

    // --- Method to dynamically display/filter cards (now takes no VBox parameter) ---
    private void displayOldAgeHomeCards() { // Parameter removed
        cardsBox.getChildren().clear(); // Clear existing cards on the instance variable

        if (oldagecardsData == null || oldagecardsData.isEmpty()) {
            Label noDataLabel = new Label("No Old Age Homes found.");
            noDataLabel.setFont(Font.font("Arial", 18));
            noDataLabel.setTextFill(Color.GRAY);
            cardsBox.getChildren().add(noDataLabel);
            return;
        }

        boolean cardsAdded = false;
        for (QueryDocumentSnapshot doc : oldagecardsData) {
            String orgName = doc.getString("Orgname");
            String city = doc.getString("City");
            String organizationTypeInFirestore = doc.getString("Organazation Type"); 
            String infoDescription = doc.getString("Info"); 
            String imageUrl = doc.getString("imageUrl"); // Fetch imageUrl from Firestore
            if (infoDescription == null || infoDescription.isEmpty()) {
                infoDescription = "A care home providing dedicated support for residents."; // Default description
            }
            // Provide a default image URL if none is found in Firestore
            if (imageUrl == null || imageUrl.isEmpty()) {
                imageUrl = "https://placehold.co/300x150/cccccc/333333?text=No+Image"; 
            }
            
            boolean matchesSearch = true;
            if (!currentSearchText.isEmpty()) {
                if ((orgName == null || !orgName.toLowerCase().contains(currentSearchText)) &&
                    (city == null || !city.toLowerCase().contains(currentSearchText)) &&
                    (infoDescription == null || !infoDescription.toLowerCase().contains(currentSearchText))) {
                    matchesSearch = false;
                }
            }

            boolean matchesType = true;
            if (!"All".equals(currentFilterType)) {
                if (!currentFilterType.equalsIgnoreCase(organizationTypeInFirestore)) {
                    matchesType = false;
                }
            }
            
            // Only display if it's an "Old Age Home" and matches search/filter
            if (matchesSearch && matchesType && "OldAge".equalsIgnoreCase(organizationTypeInFirestore)) { 
                String[] facilities = {"Doctor Visits", "Meals", "24/7 Care", "Activities"}; // Default facilities (consider fetching from Firestore)
                
                HBox card = createOldAgeHomeCard(
                    orgName, 
                    "Location : " + city, 
                    facilities, 
                    infoDescription, 
                    imageUrl // Pass the fetched image URL
                );
                cardsBox.getChildren().add(card);
                cardsAdded = true;
            }
        }

        if (!cardsAdded) {
            Label noFilteredDataLabel = new Label("No Old Age Homes matching your search/filters.");
            noFilteredDataLabel.setFont(Font.font("Arial", 16));
            noFilteredDataLabel.setTextFill(Color.GRAY);
            cardsBox.getChildren().add(noFilteredDataLabel);
        }
    }


    // --- Original createOldAgeHomeCard method (UI structure and styling preserved) ---
    private HBox createOldAgeHomeCard(String name, String location, String[] facilities, String description,
                                     String imagePath) {
        ImageView imageView = createRoundedImage(imagePath);

        HBox card = new HBox(50);
        card.setPadding(new Insets(20));
        card.setStyle(
                "-fx-background-color: rgb(255,255,255); -fx-border-color: lightgray; -fx-border-radius: 20; -fx-background-radius: 20;");
        card.setAlignment(Pos.CENTER_LEFT);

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
        TextFlow descFlow = new TextFlow(descText);
        descFlow.setLineSpacing(5);
        descFlow.setPrefWidth(1000);
        descText.setWrappingWidth(900);
        VBox.setMargin(descFlow, new Insets(5, 0, 10, 0));

        HBox locBtnBox = new HBox();
        locBtnBox.setAlignment(Pos.CENTER_LEFT);
        locBtnBox.setPrefWidth(700);

        HBox locationBox = new HBox(600);
        Text locationText = new Text(location);
        locationText.setFont(Font.font("Candara", FontWeight.BOLD, 17));
        locationBox.getChildren().add(locationText);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button viewDetails = new Button("View Details");
        viewDetails.setTextFill(Color.WHITE);
        viewDetails.setPrefWidth(150);
        viewDetails.setPrefHeight(40);
        viewDetails.setStyle("-fx-background-color: rgba(250, 169, 169, 1); -fx-background-radius: 20; -fx-cursor: hand;");

        // Action to view details of this specific Old Age Home
        viewDetails.setOnAction(event -> {
            initOldAgeHome1(name); // Pass the organization name (document ID)
            OldAgeHomeList_Stage.setScene(OldAgeHome1_Scene);
        });

        locBtnBox.getChildren().addAll(locationBox, spacer, viewDetails);

        detailsBox.getChildren().addAll(nameText, facilitiesBox, descFlow, locBtnBox);
        card.getChildren().addAll(imageView, detailsBox);
        return card;
    }

    private ImageView createRoundedImage(String imagePath) {
        ImageView imageView = new ImageView();
        try {
            // Check if imagePath is a URL or a local path
            if (imagePath != null && (imagePath.startsWith("http://") || imagePath.startsWith("https://"))) {
                Image image = new Image(imagePath, true); // Load from URL asynchronously
                imageView.setImage(image);
                // Handle image loading errors for URL images
                image.errorProperty().addListener((obs, oldVal, newVal) -> {
                    if (newVal) {
                        System.err.println("Failed to load image from URL: " + imagePath + " - " + image.exceptionProperty().get().getMessage());
                        imageView.setImage(new Image("https://placehold.co/300x150?text=Image+Not+Found"));
                    }
                });
            } else {
                // Assume local path
                Image image = new Image("file:" + imagePath);
                imageView.setImage(image);
            }
        } catch (Exception e) {
            System.err.println("Failed to load image for card: " + imagePath + " - " + e.getMessage());
            imageView.setImage(new Image("https://placehold.co/300x150?text=Image+Not+Found")); 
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

    /**
     * Initializes the OldAgeHome1 page with details for a specific organization.
     * @param organizationDocumentId The document ID of the organization to load.
     */
    public void initOldAgeHome1(String organizationDocumentId) {
        OldAgeHome1 oldAgeHome1 = new OldAgeHome1();
        oldAgeHome1.setOldAgeHome1_Stage(OldAgeHomeList_Stage);
        oldAgeHome1.setOldAgeHome1_Scene(OldAgeHome1_Scene);
        oldAgeHome1.setOrganizationIdToLoad(organizationDocumentId); // Set the ID here
        OldAgeHome1_Scene = new Scene(oldAgeHome1.getOldAgeHome1Page(this::handleBackButton), 1000, 800);
    }

    private void handleBackButton() {
        OldAgeHomeList_Stage.setScene(OldAgeHomeList_Scene);
    }
}
