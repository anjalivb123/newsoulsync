package com.meshminds.View;

import java.util.List;
import javafx.application.Platform;
import javafx.scene.image.Image;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.meshminds.Configuration.Initialization;
import com.meshminds.Controller.Dataservice;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Events {
    

    Navbar nav = new Navbar();
    Scene EventScene, BookingScene, BookingFormScene;
    Stage Eventstage;
    List<QueryDocumentSnapshot> geteventcardlist;
    Dataservice dl = new Dataservice();

    public void setEventScene(Scene eventScene) {
        EventScene = eventScene;
    }

    public void setEventstage(Stage eventstage) {
        Eventstage = eventstage;
    }

    public ScrollPane createScene(Runnable back) {
        HBox navBar = nav.createNavbar();
        nav.setNavBar_Stage(Eventstage);
        HBox footer1 = HomePage.createFooter();

        // --- Section 1: "Upcoming Events" (Horizontal Scroll) ---
        Text title = new Text(" Upcoming Events");
        title.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 24));

        HBox horizontalCardsBox = new HBox(20);
        horizontalCardsBox.setPadding(new Insets(20));
        horizontalCardsBox.setAlignment(Pos.CENTER_LEFT);

        // Load events asynchronously
        loadEvents(horizontalCardsBox);

        ScrollPane horizontPane = new ScrollPane(horizontalCardsBox);
        horizontPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        horizontPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        horizontPane.setFitToHeight(true);
        horizontPane.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");
        VBox.setMargin(horizontPane, new Insets(0, 0, 20, 0));

        // --- Section 2: "Where You Can Share Your Happiness" (Grid) ---
        Label event1 = new Label(" Where You Can Share Your Happiness");
        event1.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 24));
        event1.setTextFill(Color.web("#333333"));

        GridPane cardsGrid = new GridPane();
        cardsGrid.setHgap(50);
        cardsGrid.setVgap(20);
        cardsGrid.setAlignment(Pos.CENTER);
        cardsGrid.setPadding(new Insets(20));

        // Static event cards
        cardsGrid.add(createEventCardWithImage(
                "assets/Images/Homepage/Birthday.jpg",
                "Birthday With Orphans",
                "Celebrate birthdays with children who need love and care"
        ), 0, 0);

        cardsGrid.add(createEventCardWithImage(
                "assets\\Images\\Homepage\\Take-Part.png",
                "Spend Your Time With Elders",
                "Share Time  and create meaningful connections with elders"
        ), 0, 1);

        cardsGrid.add(createEventCardWithImage(
                "assets\\Images\\Homepage\\music.jpg",
                "Music Therapy Session",
                "Bring joy through music at retirement homes"
        ), 1, 0);

        cardsGrid.add(createEventCardWithImage(
                "assets\\Images\\Homepage\\Time.jpg",
                "Art Workshop",
                "Creative activities for seniors and volunteers"
        ), 1, 1);

        // Main VBox containing all UI sections
        VBox vb = new VBox(10, navBar, title, horizontPane, event1, cardsGrid, footer1);
        vb.setAlignment(Pos.TOP_CENTER);

        ScrollPane vbp = new ScrollPane(vb);
        vbp.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        vbp.setVbarPolicy(ScrollPane.ScrollBarPolicy.ALWAYS);
        vbp.setFitToWidth(true);
        vbp.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");

        return vbp;
    }

    private void loadEvents(HBox container) {
        new Thread(() -> {
            try {
                List<QueryDocumentSnapshot> events = dl.getAllData("Events");
                
                Platform.runLater(() -> {
                    container.getChildren().clear();
                    
                    if (events == null || events.isEmpty()) {
                        Label noEventsLabel = new Label("No upcoming events found.");
                        noEventsLabel.setFont(Font.font("Arial", 18));
                        noEventsLabel.setTextFill(Color.GRAY);
                        container.getChildren().add(noEventsLabel);
                        return;
                    }

                    for (QueryDocumentSnapshot doc : events) {
                        String category = doc.getString("category");
                        
                        String date = doc.getString("date");
                        String entryFee = doc.getString("enteryFees");
                        String location = doc.getString("location");
                        String orphTitle = doc.getString("organizationName");
                        String time = doc.getString("time");
                        String organizerText = doc.getString("desc");
                        String imageUrl = doc.getString("imageUrl");

                        if (organizerText == null || organizerText.isEmpty()) {
                            organizerText = "Community Event";
                        }

                        if (imageUrl == null || imageUrl.isEmpty()) {
                            imageUrl = "assets/Images/Homepage/Eventsartcarft.jpg";
                        }

                        VBox eventCard = createEventCard(
                                imageUrl, category, orphTitle, 
                                location, date, time, 
                                entryFee, organizerText
                        );
                        container.getChildren().add(eventCard);
                    }
                });
            } catch (Exception e) {
                Platform.runLater(() -> {
                    Label errorLabel = new Label("Error loading events. Please try again.");
                    errorLabel.setFont(Font.font("Arial", 18));
                    errorLabel.setTextFill(Color.RED);
                    container.getChildren().add(errorLabel);
                });
                e.printStackTrace();
            }
        }).start();
    }

    private VBox createEventCard(String imageUrl, String category, String titleText,
            String locationText, String Date, String StringTime, String priceText, String organizerText) {

        VBox card = new VBox(10);
        card.setPadding(new Insets(15));
        card.setStyle("-fx-background-color: white; -fx-background-radius: 12; " +
                     "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 10, 0, 2, 4);");
        card.setPrefWidth(350);
        card.setAlignment(Pos.TOP_LEFT);

        // Event image with loading indicator
        StackPane imageContainer = new StackPane();
        imageContainer.setPrefSize(320, 200);
        imageContainer.setStyle("-fx-background-color: #f5f5f5; -fx-background-radius: 8;");

        ImageView eventImage = new ImageView();
        eventImage.setFitWidth(320);
        eventImage.setFitHeight(200);
        eventImage.setPreserveRatio(false);

        // Loading indicator
        Label loadingLabel = new Label("Loading image...");
        loadingLabel.setTextFill(Color.GRAY);
        
        imageContainer.getChildren().addAll(eventImage, loadingLabel);

        // Load image asynchronously
        new Thread(() -> {
            try {
                Image img = new Image(imageUrl, true);
                img.progressProperty().addListener((obs, oldVal, newVal) -> {
                    if (newVal.doubleValue() == 1.0) {
                        Platform.runLater(() -> {
                            eventImage.setImage(img);
                            imageContainer.getChildren().remove(loadingLabel);
                        });
                    }
                });
            } catch (Exception e) {
                Platform.runLater(() -> {
                    eventImage.setImage(new Image("assets/Images/placeholder.jpg"));
                    imageContainer.getChildren().remove(loadingLabel);
                });
            }
        }).start();

        // Category Label
        Label categoryLabel = new Label(category);
        categoryLabel.setStyle("-fx-background-color: rgba(250, 169, 169, 1); " +
                              "-fx-text-fill: black; -fx-background-radius: 4; -fx-padding: 2 8;");
        categoryLabel.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 12));

        // Title
        Label title = new Label(titleText);
        title.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        title.setWrapText(true);
        title.setMaxWidth(320);
        title.setTextFill(Color.web("#333333"));

        // Details
        Label location = new Label("Location: " + locationText);
        location.setTextFill(Color.GRAY);
        Label dateTime = new Label("Date: " + Date);
        dateTime.setTextFill(Color.GRAY);
        Label time = new Label("Time: " + StringTime);
        time.setTextFill(Color.GRAY);
        Label price = new Label("Entry Fee: " + (priceText != null ? priceText : "Free"));
        price.setTextFill(Color.GRAY);
        Label organizer = new Label("- " + organizerText);
        organizer.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        organizer.setTextFill(Color.web("#333333"));

        // Button
        Button buyBtn = new Button("Buy Tickets");
        buyBtn.setOnAction(e -> {
            initialize1();
            Eventstage.setScene(BookingFormScene);
        });
        buyBtn.setStyle("-fx-background-color: rgb(250,169,169); " +
                       "-fx-text-fill: black; -fx-background-radius: 6; " +
                       "-fx-padding: 6 16; -fx-font-size: 13px; -fx-cursor: hand;");

        HBox buttonBox = new HBox(buyBtn);
        buttonBox.setAlignment(Pos.CENTER_LEFT);

        // Add all to card
        card.getChildren().addAll(
                imageContainer,
                categoryLabel,
                title,
                location,
                dateTime,
                time,
                price,
                organizer,
                buttonBox);

        return card;
    }

    private VBox createEventCardWithImage(String imageUrl, String title, String description) {
        VBox card = new VBox(10);
        card.setPrefWidth(700);
        card.setPadding(new Insets(20));
        card.setStyle("-fx-background-color: white; " +
                     "-fx-border-radius: 15; -fx-background-radius: 15; " +
                     "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 5);");
        card.setAlignment(Pos.TOP_LEFT);

        // Image with loading
        StackPane imageContainer = new StackPane();
        imageContainer.setPrefSize(650, 200);
        imageContainer.setStyle("-fx-background-color: #f5f5f5; -fx-background-radius: 8;");

        ImageView imageView = new ImageView();
        imageView.setFitWidth(650);
        imageView.setFitHeight(200);
        imageView.setPreserveRatio(false);

        Label loadingLabel = new Label("Loading image...");
        loadingLabel.setTextFill(Color.GRAY);
        
        imageContainer.getChildren().addAll(imageView, loadingLabel);

        // Load image async
        new Thread(() -> {
            try {
                Image image = new Image(imageUrl, true);
                image.progressProperty().addListener((obs, oldVal, newVal) -> {
                    if (newVal.doubleValue() == 1.0) {
                        Platform.runLater(() -> {
                            imageView.setImage(image);
                            imageContainer.getChildren().remove(loadingLabel);
                        });
                    }
                });
            } catch (Exception e) {
                Platform.runLater(() -> {
                    imageView.setImage(new Image("assets/Images/placeholder.jpg"));
                    imageContainer.getChildren().remove(loadingLabel);
                });
            }
        }).start();

        // Title
        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Inter", FontWeight.BOLD, 18));
        titleLabel.setWrapText(true);
        titleLabel.setTextFill(Color.web("#333333"));
        titleLabel.setMaxWidth(650);

        // Description
        Label descriptionLabel = new Label(description);
        descriptionLabel.setFont(Font.font("Inter", FontWeight.NORMAL, 14));
        descriptionLabel.setWrapText(true);
        descriptionLabel.setTextFill(Color.web("#666666"));
        descriptionLabel.setMaxWidth(650);

        // Button
        Button bookButton = new Button("Book Now");
        bookButton.setFont(Font.font("Inter", FontWeight.BOLD, 14));
        bookButton.setTextFill(Color.BLACK);
        bookButton.setBackground(new Background(
                new BackgroundFill(Color.web("rgba(250, 169, 169, 1)"), 
                new CornerRadii(8), Insets.EMPTY)));
        bookButton.setPrefWidth(Double.MAX_VALUE);
        bookButton.setPadding(new Insets(8, 0, 8, 0));
        bookButton.setStyle("-fx-cursor: hand;");
        bookButton.setOnAction(e -> initializeBookingScene());

        card.getChildren().addAll(imageContainer, titleLabel, descriptionLabel, bookButton);
        return card;
    }

    private void initializeBookingScene() {
        BookingFormUI bookNow = new BookingFormUI();
        bookNow.setBookingStage(Eventstage);
        BookingScene = new Scene(bookNow.createUI(this::handleback), 500, 500); 
        bookNow.setBookingScene(BookingScene);
        Eventstage.setScene(BookingScene);
    }

    private void initialize1() {
        BookingForm bookform = new BookingForm();
        bookform.setBookingFormStage(Eventstage);
        BookingFormScene = new Scene(bookform.createUI(this::handleback), 500, 500);
        bookform.setBookingFormScene(BookingFormScene);
    }

    private void handleback() {
        Eventstage.setScene(EventScene);
    }
}