package com.meshminds.View;

import com.meshminds.Controller.Dataservice; // Assuming Dataservice is available and has data fetching methods
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.concurrent.Task;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.stage.Stage;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import com.google.cloud.firestore.DocumentSnapshot; // Import DocumentSnapshot

public class OldAgeHome1 {

    Stage oldAgeHome1_Stage;
    Scene oldAgeHome1_Scene, admissionForm_Scene, fundraisescene, EventScene;

    // Data service instance
    private Dataservice dataservice = new Dataservice();

    // Observable lists to hold fetched data for UI updates
    private Map<String, Object> currentOldAgeHomeDetails = new HashMap<>();
    private ObservableList<Map<String, Object>> facilitiesList = FXCollections.observableArrayList();
    private ObservableList<String> galleryImagesList = FXCollections.observableArrayList();
    private ObservableList<Map<String, Object>> reviewsList = FXCollections.observableArrayList();
    private ObservableList<Map<String, Object>> eventsList = FXCollections.observableArrayList(); // Keep for data loading, but not used in UI

    // UI elements that will be dynamically updated
    private VBox mainContentVBox;
    private VBox loadingIndicatorBox;

    // New field to store the ID of the organization to load
    private String organizationIdToLoad;

    public void setOldAgeHome1_Stage(Stage oldAgeHome1_Stage) {
        this.oldAgeHome1_Stage = oldAgeHome1_Stage;
    }

    public void setOldAgeHome1_Scene(Scene oldAgeHome1_Scene) {
        this.oldAgeHome1_Scene = oldAgeHome1_Scene;
    }

    public void setAdmissionForm_Scene(Scene admissionForm_Scene) {
        this.admissionForm_Scene = admissionForm_Scene;
    }

    public void setFundraisescene(Scene fundraisescene) {
        this.fundraisescene = fundraisescene;
    }

    public void setEventScene(Scene eventScene) {
        EventScene = eventScene;
    }

    /**
     * Sets the ID of the organization whose details should be loaded.
     * This method must be called before getOldAgeHome1Page().
     * @param organizationIdToLoad The document ID of the organization in Firestore.
     */
    public void setOrganizationIdToLoad(String organizationIdToLoad) {
        this.organizationIdToLoad = organizationIdToLoad;
    }

    /**
     * Creates and returns the main ScrollPane for the Old Age Home 1 page.
     * This method initializes the UI and triggers data loading.
     *
     * @param back A Runnable to execute when the back button is pressed.
     * @return A ScrollPane containing the Old Age Home 1 UI.
     */
    public ScrollPane getOldAgeHome1Page(Runnable back) {
        // Initialize loading indicator
        ProgressIndicator progress = new ProgressIndicator();
        progress.setMaxSize(50, 50);
        Label loadingLabel = new Label("Loading data...");
        loadingLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: gray;");
        loadingIndicatorBox = new VBox(10, progress, loadingLabel);
        loadingIndicatorBox.setAlignment(Pos.CENTER);
        loadingIndicatorBox.setPrefSize(Region.USE_COMPUTED_SIZE, 600); // Give it some height

        // Main content VBox, initially empty or showing loading indicator
        mainContentVBox = new VBox(20);
       // mainContentVBox.setPadding(new Insets(10));
        mainContentVBox.setAlignment(Pos.TOP_CENTER); // Center content horizontally

        // Initially show loading indicator
        mainContentVBox.getChildren().add(loadingIndicatorBox);

        // Load data in the background
        loadData();

        ScrollPane sp = new ScrollPane(mainContentVBox);
        sp.setFitToWidth(true);
        sp.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        sp.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        sp.setStyle("-fx-background-color: transparent;");

        return sp;
    }

    /**
     * Asynchronously loads all necessary data from Firestore.
     */
    private void loadData() {
        // Ensure organizationIdToLoad is set before attempting to load data
        if (organizationIdToLoad == null || organizationIdToLoad.isEmpty()) {
            Platform.runLater(() -> {
                showAlert("Error", "No organization selected to load details.");
                mainContentVBox.getChildren().setAll(new Label("Error: No organization selected."));
            });
            return;
        }

        // Use CompletableFuture for parallel asynchronous loading
        CompletableFuture<Void> detailsFuture = CompletableFuture.runAsync(() -> {
            try {
                // Use the dynamically set organizationIdToLoad
                DocumentSnapshot documentSnapshot = dataservice.getDocument("OldAge Details", organizationIdToLoad); // Fetch DocumentSnapshot
                Platform.runLater(() -> {
                    if (documentSnapshot != null && documentSnapshot.exists()) { // Check if document exists
                        currentOldAgeHomeDetails.clear();
                        currentOldAgeHomeDetails.putAll(documentSnapshot.getData()); // Get data as Map
                    } else {
                        showAlert("Info", "Details for '" + organizationIdToLoad + "' not found in 'OldAge Details' collection.");
                        currentOldAgeHomeDetails.clear(); // Clear any previous data
                    }
                });
            } catch (Exception e) {
                Platform.runLater(() -> showAlert("Error", "Failed to load Old Age Home details for " + organizationIdToLoad + ": " + e.getMessage()));
                e.printStackTrace();
            }
        });

        CompletableFuture<Void> facilitiesFuture = CompletableFuture.runAsync(() -> {
            try {
                // Fetch from subcollection: OldAge Details/{organizationIdToLoad}/facilities
                List<Map<String, Object>> facilities = dataservice.getDocumentsFromSubcollection("OldAge Details", organizationIdToLoad, "facilities");
                Platform.runLater(() -> {
                    facilitiesList.clear();
                    if (facilities != null) {
                        facilitiesList.addAll(facilities);
                    }
                });
            } catch (Exception e) {
                Platform.runLater(() -> showAlert("Error", "Failed to load facilities: " + e.getMessage()));
                e.printStackTrace();
            }
        });

        CompletableFuture<Void> galleryFuture = CompletableFuture.runAsync(() -> {
            try {
                // Fetch from subcollection: OldAge Details/{organizationIdToLoad}/gallery
                List<Map<String, Object>> galleryDocs = dataservice.getDocumentsFromSubcollection("OldAge Details", organizationIdToLoad, "gallery");
                Platform.runLater(() -> {
                    galleryImagesList.clear();
                    if (galleryDocs != null) {
                        for (Map<String, Object> doc : galleryDocs) {
                            if (doc.containsKey("imageUrl") && doc.get("imageUrl") instanceof String) {
                                galleryImagesList.add((String) doc.get("imageUrl"));
                            }
                        }
                    }
                });
            } catch (Exception e) {
                Platform.runLater(() -> showAlert("Error", "Failed to load gallery images: " + e.getMessage()));
                e.printStackTrace();
            }
        });

        CompletableFuture<Void> reviewsFuture = CompletableFuture.runAsync(() -> {
            try {
                // Fetch from subcollection: OldAge Details/{organizationIdToLoad}/reviews
                List<Map<String, Object>> reviews = dataservice.getDocumentsFromSubcollection("OldAge Details", organizationIdToLoad, "reviews");
                Platform.runLater(() -> {
                    reviewsList.clear();
                    if (reviews != null) {
                        reviewsList.addAll(reviews);
                    }
                });
            } catch (Exception e) {
                Platform.runLater(() -> showAlert("Error", "Failed to load reviews: " + e.getMessage()));
                e.printStackTrace();
            }
        });

        // The eventsFuture is kept for data loading, but the UI display part will be removed.
        CompletableFuture<Void> eventsFuture = CompletableFuture.runAsync(() -> {
            try {
                // Fetch from subcollection: OldAge Details/{organizationIdToLoad}/events
                List<Map<String, Object>> events = dataservice.getDocumentsFromSubcollection("OldAge Details", organizationIdToLoad, "events");
                Platform.runLater(() -> {
                    eventsList.clear();
                    if (events != null) {
                        eventsList.addAll(events);
                    }
                });
            } catch (Exception e) {
                Platform.runLater(() -> showAlert("Error", "Failed to load events: " + e.getMessage()));
                e.printStackTrace();
            }
        });

        // When all futures complete, update the UI
        CompletableFuture.allOf(detailsFuture, facilitiesFuture, galleryFuture, reviewsFuture, eventsFuture)
                .thenRunAsync(() -> {
                    // Update UI on JavaFX Application Thread
                    Platform.runLater(this::updateUIWithData);
                });
    }

    /**
     * Updates the UI elements with the fetched data. This method is called on the JavaFX Application Thread.
     */
    private void updateUIWithData() {
        mainContentVBox.getChildren().clear(); // Clear loading indicator

        // Navbar (static, always present)
        Navbar navbar = new Navbar();
        HBox navBar = navbar.createNavbar();
        mainContentVBox.getChildren().add(navBar);

        // Old Age Home Card
        String name = (String) currentOldAgeHomeDetails.getOrDefault("organizationName", organizationIdToLoad); // Use ID if name not found
        String description = (String) currentOldAgeHomeDetails.getOrDefault("description", "No description available.");
        String mission = (String) currentOldAgeHomeDetails.getOrDefault("mission", "No mission statement available.");
        String imageUrl = (String) currentOldAgeHomeDetails.getOrDefault("imageUrl", "https://placehold.co/600x374/cccccc/333333?text=No+Image");

        mainContentVBox.getChildren().add(createOldAgeHomeCard(name, description, mission, imageUrl));

        // Facilities Section
        Label facilitiesLabel = new Label("What we provide?");
        facilitiesLabel.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-font-family: 'Candara'; -fx-text-alignment: center;");
        mainContentVBox.getChildren().add(facilitiesLabel);

        GridPane facilitiesGp = new GridPane();
        facilitiesGp.setHgap(150);
        facilitiesGp.setVgap(30);
        facilitiesGp.setPadding(new Insets(10));
        facilitiesGp.setAlignment(Pos.CENTER);

        int col = 0;
        int row = 0;
        if (facilitiesList.isEmpty()) {
            facilitiesGp.add(new Label("No facilities found for this organization."), 0, 0, 3, 1);
        } else {
            for (Map<String, Object> facility : facilitiesList) {
                String facilityName = (String) facility.getOrDefault("facilityName", "N/A");
                String facilityImageUrl = (String) facility.getOrDefault("imageUrl", "https://placehold.co/250x150/cccccc/333333?text=No+Image");
                facilitiesGp.add(createFacility(facilityImageUrl, facilityName), col, row);
                col++;
                if (col % 3 == 0) { // 3 facilities per row
                    col = 0;
                    row++;
                }
            }
        }
        mainContentVBox.getChildren().add(facilitiesGp);

        // Gallery Section
        Label galleryLabel = new Label("Our Gallery");
        galleryLabel.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-font-family: 'Candara'; -fx-text-alignment: center;");
        mainContentVBox.getChildren().add(galleryLabel);
        mainContentVBox.getChildren().add(createGallerySection());

        // Reviews Section
        Text reviewHeading = new Text("Our Testimonials");
        reviewHeading.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-font-family: 'Candara'; -fx-text-alignment: center;");
        Text reviewTag = new Text("Heartfelt reflections from our extended family");
        reviewTag.setStyle("-fx-font-size: 18px; -fx-font-family: 'Candara'; -fx-text-alignment: center;");
        mainContentVBox.getChildren().addAll(reviewHeading, reviewTag);

        HBox reviewHb = new HBox(25);
        reviewHb.setAlignment(Pos.CENTER);
        if (reviewsList.isEmpty()) {
            reviewHb.getChildren().add(new Label("No reviews found for this organization."));
        } else {
            for (Map<String, Object> review : reviewsList) {
                String reviewerName = (String) review.getOrDefault("reviewerName", "Anonymous");
                String reviewMsg = (String) review.getOrDefault("reviewMsg", "No review message.");
                String reviewerImageUrl = (String) review.getOrDefault("imageUrl", "https://placehold.co/100x100/cccccc/333333?text=User");
                reviewHb.getChildren().add(createReviewCard(reviewerImageUrl, reviewerName, reviewMsg));
            }
        }
        mainContentVBox.getChildren().add(reviewHb);

        // Removed: Events Section (New section to display fetched events)
        // Label eventsLabel = new Label("Upcoming Events");
        // eventsLabel.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-font-family: 'Candara'; -fx-text-alignment: center;");
        // mainContentVBox.getChildren().add(eventsLabel);

        // VBox eventsDisplayBox = new VBox(15);
        // eventsDisplayBox.setPadding(new Insets(10));
        // eventsDisplayBox.setAlignment(Pos.CENTER);

        // if (eventsList.isEmpty()) {
        //     eventsDisplayBox.getChildren().add(new Label("No upcoming events found for this organization."));
        // } else {
        //     for (Map<String, Object> event : eventsList) {
        //         String category = (String) event.getOrDefault("category", "N/A");
        //         String date = (String) event.getOrDefault("date", "N/A");
        //         String time = (String) event.getOrDefault("time", "N/A");
        //         String location = (String) event.getOrDefault("location", "N/A");
        //         String entryFees = (String) event.getOrDefault("entryFees", "N/A");
        //         String oldAgeTitle = (String) event.getOrDefault("oldAgeTitle", "N/A");
        //         String eventImageUrl = (String) event.getOrDefault("imageUrl", "https://placehold.co/200x150/cccccc/333333?text=Event+Image");

        //         eventsDisplayBox.getChildren().add(createEventCard(category, date, time, location, entryFees, oldAgeTitle, eventImageUrl));
        //     }
        // }
        // mainContentVBox.getChildren().add(eventsDisplayBox);


        // Call to action buttons (Fundraise, Organize Event)
        VBox button_nav = new VBox(20);
        button_nav.setAlignment(Pos.CENTER);
        button_nav.setPadding(new Insets(20));
        button_nav.setStyle("-fx-background-color: linear-gradient(to right, #71ebefff, #04145aff);");

        Text slogan = new Text("Your Support Matters");
        slogan.setFill(Color.WHITE);
        slogan.setFont(Font.font("Candara", FontWeight.BOLD, 28));

        Text slogan2 = new Text("Be a part of this family");
        slogan2.setFill(Color.WHITE);
        slogan2.setFont(Font.font("Candara", FontWeight.BOLD, 20));

        Button fundBtn = new Button("Raise Fund");
        Button eventBtn = new Button("Organise Event");

        fundBtn.setPrefHeight(40);
        fundBtn.setPrefWidth(150);
        fundBtn.setStyle("-fx-background-color: rgba(250,169,169,1); -fx-text-fill:black; -fx-background-radius: 22; -fx-font-size: 14px;");
        fundBtn.setOnAction(event -> {
            initFundRaise();
            oldAgeHome1_Stage.setScene(fundraisescene);
        });

        eventBtn.setPrefHeight(40);
        eventBtn.setPrefWidth(150);
        eventBtn.setStyle("-fx-background-color: rgba(250,169,169,1); -fx-text-fill: black; -fx-background-radius: 22; -fx-font-size: 14px;");
        eventBtn.setOnAction(event -> {
            initEvents();
            oldAgeHome1_Stage.setScene(EventScene);
        });

        HBox btns = new HBox(30, fundBtn, eventBtn);
        btns.setAlignment(Pos.CENTER);

        button_nav.getChildren().addAll(slogan, slogan2, btns);
        mainContentVBox.getChildren().add(button_nav);
    }

    /**
     * Creates a VBox for displaying a single facility.
     *
     * @param imageUrl The URL of the facility image.
     * @param title    The name of the facility.
     * @return A VBox representing a facility card.
     */
    VBox createFacility(String imageUrl, String title) {
        ImageView imageView = createImageViewFromUrl(imageUrl, 250, 150, false); // Fit width/height, not preserve ratio

        Text label = new Text(title);
        label.setFont(Font.font("Candara", FontWeight.BOLD, 20));

        VBox box = new VBox(15, imageView, label);
        box.setPadding(new Insets(13));
        box.setPrefHeight(200);
        box.setMaxWidth(250);
        box.setStyle("-fx-border-color: lightgray; -fx-border-width: 1px;");
        box.setAlignment(Pos.CENTER); // Center content within the facility box
        return box;
    }

    /**
     * Creates an HBox for displaying the main Old Age Home details card.
     *
     * @param name      The organization name.
     * @param info      The organization description.
     * @param mission   The organization mission.
     * @param imagePath The URL of the organization's main image.
     * @return An HBox representing the main organization card.
     */
    HBox createOldAgeHomeCard(String name, String info, String mission, String imagePath) {
        ImageView imageView = createRoundedImage(imagePath, 600, 400);

        HBox img_info_Hb = new HBox(30);
        img_info_Hb.setPadding(new Insets(10, 10, 10, 0));
        img_info_Hb.setAlignment(Pos.TOP_LEFT); // Center the image and details box

        VBox details_Vb = new VBox(20);
        details_Vb.setStyle("-fx-background-radius: 23; -fx-background-color: rgb(255, 255, 255);");
        details_Vb.setPadding(new Insets(20));
        details_Vb.setPrefWidth(900); // Give it a preferred width

        // Display organization name
        Text nameText = new Text(name);
        nameText.setFont(Font.font("Candara", FontWeight.BOLD, 20));

        // Display establishment year and resident count if available
        String estYear = (String) currentOldAgeHomeDetails.getOrDefault("establishmentYear", "N/A");
        String residentCount = (String) currentOldAgeHomeDetails.getOrDefault("numberOfResidents", "N/A");
        Text estYearText = new Text("Established Year - " + estYear);
        estYearText.setFont(Font.font("Candara", FontWeight.BOLD, 20));
        Text countText = new Text("Residents: " + residentCount);
        countText.setFont(Font.font("Candara", FontWeight.BOLD, 20));

        VBox topDetails = new VBox(5, nameText, estYearText, countText);


        Text infoText = new Text(info);
        infoText.setFont(Font.font("Candara", 16));
        TextFlow infoFlow = new TextFlow(infoText);
        infoFlow.setLineSpacing(5);

        Text mission_heading = new Text("Mission");
        mission_heading.setFont(Font.font("Candara", FontWeight.BOLD, 20));

        Text missionText = new Text(mission);
        missionText.setFont(Font.font("Candara", 16));
        TextFlow missionFlow = new TextFlow(missionText);
        missionFlow.setLineSpacing(5);

        HBox buttons_Hb = new HBox(20);
        buttons_Hb.setAlignment(Pos.CENTER_LEFT);

        Button admitBtn = new Button("Admit Now");
        admitBtn.setPrefHeight(40);
        admitBtn.setPrefWidth(150);
        admitBtn.setStyle("-fx-background-color: rgba(250,169,169,1); -fx-text-fill:black; -fx-background-radius: 22; -fx-font-size: 14px;");
        admitBtn.setOnAction(e -> {
            this.oldAgeHome1_Scene = oldAgeHome1_Stage.getScene();
            initAdmitForm();
            oldAgeHome1_Stage.setScene(admissionForm_Scene);
        });

        buttons_Hb.getChildren().addAll(admitBtn);

        details_Vb.getChildren().addAll(topDetails, infoFlow, mission_heading, missionFlow, buttons_Hb);
        img_info_Hb.getChildren().addAll(imageView, details_Vb);

        return img_info_Hb;
    }

    /**
     * Creates a ScrollPane containing the gallery images.
     * Images are loaded dynamically from `galleryImagesList`.
     *
     * @return A ScrollPane for the gallery.
     */
    private ScrollPane createGallerySection() {
        HBox galleryBox = new HBox(10);
        galleryBox.setPrefHeight(280);
        galleryBox.setAlignment(Pos.CENTER_LEFT);
        galleryBox.setPadding(new Insets(0));

        if (galleryImagesList.isEmpty()) {
            galleryBox.getChildren().add(new Label("No gallery images available."));
        } else {
            for (String imageUrl : galleryImagesList) {
                // Assuming fixed sizes for gallery images for now, adjust as needed
                galleryBox.getChildren().add(createGalleryImage(imageUrl, 270, 270));
            }
        }

        ScrollPane galleryScroll = new ScrollPane(galleryBox);
        galleryScroll.setPrefHeight(280);
        galleryScroll.setFitToHeight(false);
        galleryScroll.setFitToWidth(false);
        galleryScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        galleryScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        galleryScroll.setPannable(false);

        return galleryScroll;
    }

    /**
     * Creates a VBox for displaying a single review card.
     *
     * @param imageUrl      The URL of the reviewer's image.
     * @param name          The reviewer's name.
     * @param messageLines The review message.
     * @return A VBox representing a review card.
     */
    VBox createReviewCard(String imageUrl, String name, String messageLines) {
        ImageView imageView = createImageViewFromUrl(imageUrl, 100, 100, false);
        imageView.setClip(new Circle(50, 50, 50)); // Clip to a circle for profile picture

        HBox imageBox = new HBox(imageView);
        imageBox.setAlignment(Pos.CENTER);

        Text nameText = new Text(name);
        nameText.setStyle(
                "-fx-font-size: 18px; -fx-font-weight: bold; -fx-font-family: 'Candara'; -fx-text-alignment: center;");
        HBox nameBox = new HBox(nameText);
        nameBox.setAlignment(Pos.CENTER);

        Text msgText = new Text(messageLines);
        msgText.setFont(Font.font("Candara", 16));
        TextFlow msgFlow = new TextFlow(msgText);
        msgFlow.setLineSpacing(5);

        VBox card = new VBox(20, imageBox, nameBox, msgFlow);
        card.setPadding(new Insets(10));
        card.setMaxHeight(250); // Max height to keep cards consistent
        card.setMaxWidth(300);  // Max width
        card.setStyle("-fx-border-color: lightgray; -fx-border-width: 3px; -fx-border-radius: 20;");
        card.setAlignment(Pos.TOP_CENTER); // Align content within the card
        return card;
    }

    /**
     * Creates an ImageView with rounded corners from a given image URL.
     *
     * @param imageUrl The URL of the image.
     * @param fitWidth The desired width.
     * @param fitHeight The desired height.
     * @return A rounded ImageView.
     */
    private ImageView createRoundedImage(String imageUrl, double fitWidth, double fitHeight) {
        ImageView imageView = createImageViewFromUrl(imageUrl, fitWidth, fitHeight, false);

        Rectangle clip = new Rectangle(fitWidth, fitHeight);
        clip.setArcWidth(40);
        clip.setArcHeight(40);
        imageView.setClip(clip);

        return imageView;
    }

    /**
     * Creates a standard ImageView from a given image URL.
     *
     * @param url The URL of the image.
     * @param width The desired width.
     * @param height The desired height.
     * @return An ImageView.
     */
    ImageView createGalleryImage(String url, double width, double height) {
        return createImageViewFromUrl(url, width, height, false);
    }

    /**
     * Generic helper to create an ImageView from a URL, handling potential loading errors.
     *
     * @param imageUrl The URL of the image.
     * @param fitWidth The desired fit width.
     * @param fitHeight The desired fit height.
     * @param preserveRatio Whether to preserve the aspect ratio.
     * @return An ImageView.
     */
    private ImageView createImageViewFromUrl(String imageUrl, double fitWidth, double fitHeight, boolean preserveRatio) {
        Image image = null;
        try {
            image = new Image(imageUrl, true); // Load in background
        } catch (IllegalArgumentException e) {
            System.err.println("Invalid image URL: " + imageUrl + " - " + e.getMessage());
            // Fallback to a placeholder image if the URL is invalid
            image = new Image("https://placehold.co/" + (int)fitWidth + "x" + (int)fitHeight + "/cccccc/333333?text=Error");
        }

        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(fitWidth);
        imageView.setFitHeight(fitHeight);
        imageView.setPreserveRatio(preserveRatio);

        // Handle image loading errors
        image.errorProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal) {
                System.err.println("Failed to load image from URL: " + imageUrl);
                // Replace with a placeholder if loading fails
                imageView.setImage(new Image("https://placehold.co/" + (int)fitWidth + "x" + (int)fitHeight + "/cccccc/333333?text=Failed+Load"));
            }
        });

        return imageView;
    }

    /**
     * Creates a VBox for displaying a single event card.
     *
     * @param category The event category.
     * @param date The event date.
     * @param time The event time.
     * @param location The event location.
     * @param entryFees The event entry fees.
     * @param oldAgeTitle The associated old age home title.
     * @param imageUrl The URL of the event image.
     * @return A VBox representing an event card.
     */
    private VBox createEventCard(String category, String date, String time, String location, String entryFees, String oldAgeTitle, String imageUrl) {
        VBox eventCard = new VBox(10);
        eventCard.setPadding(new Insets(15));
        eventCard.setStyle("-fx-background-color: white; -fx-border-color: lightgray; -fx-border-radius: 10; -fx-background-radius: 10;");
        eventCard.setPrefWidth(450); // Adjust width as needed
        eventCard.setAlignment(Pos.TOP_LEFT);

        ImageView eventImageView = createImageViewFromUrl(imageUrl, 200, 150, false);
        eventImageView.setClip(new Rectangle(200, 150) {{ setArcWidth(10); setArcHeight(10); }}); // Rounded corners for image

        Label titleLabel = new Label(oldAgeTitle);
        titleLabel.setFont(Font.font("Candara", FontWeight.BOLD, 18));

        Label categoryLabel = new Label("Category: " + category);
        Label dateTimeLabel = new Label("Date: " + date + " | Time: " + time);
        Label locationLabel = new Label("Location: " + location);
        Label feesLabel = new Label("Entry Fees: " + entryFees);

        eventCard.getChildren().addAll(eventImageView, titleLabel, categoryLabel, dateTimeLabel, locationLabel, feesLabel);
        return eventCard;
    }


    private void initAdmitForm() {
        AdmissionForm admitFormObj = new AdmissionForm();
        admitFormObj.setAdmissionForm_Stage(oldAgeHome1_Stage);
        admissionForm_Scene = new Scene(admitFormObj.createscene(this::handleBackButton), 1000, 800);
        admitFormObj.setAdmissionForm_Scene(admissionForm_Scene);
    }

    public void initFundRaise(){
        FundRaise fundRaise = new FundRaise();
        fundRaise.setFundraisestage(oldAgeHome1_Stage);
        fundraisescene = new Scene(fundRaise.createscene(this::handleBackButton), 1000, 800);
        fundRaise.setFundraisescene(fundraisescene);
    }

    public void initEvents(){
        Events event = new Events();
        event.setEventstage(oldAgeHome1_Stage);
        EventScene = new Scene(event.createScene(this::handleBackButton), 1000, 800);
        event.setEventScene(EventScene);
    }

    private void handleBackButton() {
        oldAgeHome1_Stage.setScene(oldAgeHome1_Scene);
    }

    /**
     * Displays an informational alert dialog to the user.
     *
     * @param title   The title of the alert dialog.
     * @param message The content message of the alert dialog.
     */
    private void showAlert(String title, String message) {
        Platform.runLater(() -> { // Ensure alert is shown on JavaFX Application Thread
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle(title);
            alert.setHeaderText(null); // No header text
            alert.setContentText(message);
            alert.showAndWait(); // Show the alert and wait for user to close it
        });
    }
}
