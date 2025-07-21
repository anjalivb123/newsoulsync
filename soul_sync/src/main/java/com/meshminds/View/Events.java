package com.meshminds.View;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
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
     Scene EventScene,BookingScene;
    Stage Eventstage;

    public void setEventScene(Scene eventScene) {
        EventScene = eventScene;
    }

    public void setEventstage(Stage eventstage) {
        Eventstage = eventstage;
    }

    public ScrollPane createScene(Runnable back) {
        HomePage hp = new HomePage();
        HBox nav = hp.createNavbar();
         HBox footer1= HomePage.createFooter();

        HBox cardContainer = new HBox(20);
        Text title = new Text(" Upcoming Events");
        title.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 24));

        VBox card1 = createEventCard("21", "4",
                "assets\\Images\\Homepage\\Eventsartcarft.jpg", "Art&Craft", "Orphanage Title", "Pune", "21/4/2024 ",
                "12.30-5.30pm",
                "50Rs", "Come &Visit to our Exhibition &Contribute");
        VBox card2 = createEventCard("21", "4",
                "assets\\Images\\Homepage\\images (3).jpeg", "Art&Craft", "Orphanage Title", "Pune", "21/4/2024 ",
                "12.30-5.30pm",
                "50Rs", "Come &Visit to our Exhibition &Contribute");
        VBox card3 = createEventCard("21", "4",
                "assets\\Images\\Homepage\\exibition.jpg", "Art&Craft", "Orphanage Title", "Pune", "21/4/2024 ",
                "12.30-5.30pm",
                "50Rs", "Come &Visit to our Exhibition &Contribute");
        VBox card4 = createEventCard("21", "4",
                "assets\\Images\\Homepage\\exibition.jpg", "Art&Craft", "Orphanage Title", "Pune", "21/4/2024 ",
                "12.30-5.30pm",
                "50Rs", "Come &Visit to our Exhibition &Contribute");
        cardContainer.getChildren().addAll(card1, card2, card3, card4);
        ScrollPane horizontPane = new ScrollPane(cardContainer);
        horizontPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER); // Allow horizontal scrolling only
        horizontPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        Label event1 = new Label(" Where You Can Share Your Happiness");
        event1.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 24));

    
         GridPane cardsGrid = new GridPane();
        cardsGrid.setHgap(50); // Horizontal gap between cards
        cardsGrid.setVgap(20); // Vertical gap between cards
        cardsGrid.setAlignment(Pos.CENTER); // Center the grid within the VBox
        cardsGrid.setPadding(new Insets(20)); // Padding for the grid container

        // Corrected call for the first card using createEventCardWithImage
        cardsGrid.add(createEventCardWithImage(
                "assets\\Images\\Homepage\\Birthday.jpg", // Example image URL
                "Birthday With Orphans",
                "Bringing joy through storytelling at the retirement home"
        ), 0, 0);

        // Corrected calls for the other cards using createSimpleEventCard
       cardsGrid.add(createEventCardWithImage(
                "assets\\Images\\Homepage\\old age.png", // Example image URL
                "Story Time for Seniors",
                "Bringing joy through storytelling at the retirement home"
        ), 0, 1);


      cardsGrid.add(createEventCardWithImage(
                "assets\\Images\\Homepage\\old age.png", // Example image URL
                "Story Time for Seniors",
                "Bringing joy through storytelling at the retirement home"
        ), 1, 0);

        cardsGrid.add(createEventCardWithImage(
                "assets\\Images\\Homepage\\old age.png", // Example image URL
                "Story Time for Seniors",
                "Bringing joy through storytelling at the retirement home"
        ), 1, 1);
       


        VBox vb = new VBox(10, nav, title, horizontPane, event1,cardsGrid,footer1);
        ScrollPane vbp = new ScrollPane(vb);
        vbp.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        vbp.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        vbp.setFitToWidth(true);
        return vbp;
    }

    private VBox createEventCard(String date, String month, String imageUrl, String category, String titleText,
            String locationText, String Date, String Time, String priceText, String organizerText) {

        VBox card = new VBox(10);
        card.setPadding(new Insets(15));
        card.setStyle(
                "-fx-background-color: white; -fx-background-radius: 12; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 10, 0, 2, 4);");
        card.setPrefWidth(350);
        card.setAlignment(Pos.TOP_CENTER);

        // Event image
        ImageView eventImage = new ImageView(new String(imageUrl));
        eventImage.setFitHeight(350);
        eventImage.setFitWidth(400);
        eventImage.setPreserveRatio(false);

        Label categoryLabel = new Label(category);
        categoryLabel.setStyle("-fx-background-color: rgba(187, 6, 130, 1); -fx-text-fill: rgba(255, 255, 255, 1);");
        categoryLabel.setPadding(new Insets(2, 8, 2, 8));
        categoryLabel.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 12));

        // Title
        Label title = new Label(titleText);
        title.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        title.setWrapText(true);

        // Details
        Label location = new Label("Location:  " + locationText);
        Label dateTime = new Label("Date:  " + Date);
        Label time = new Label("Time:  " + Time);
        Label price = new Label("Entry Fee:  " + priceText);
        Label organizer = new Label("-" + organizerText);
        organizer.setFont(Font.font("Arial", FontWeight.BOLD, 14));

        // Buttons
        Button buyBtn = new Button("Buy Tickets");
        Button detailsBtn = new Button("View Details");
        buyBtn.setStyle("-fx-background-color: rgb(187,6,130,1); -fx-text-fill: white;");
        detailsBtn.setStyle("-fx-background-color: rgb(187,6,130,1); -fx-text-fill: white;");
        HBox buttonBox = new HBox(20, buyBtn, detailsBtn);
        buttonBox.setAlignment(Pos.CENTER);

        // Add all to card
        card.getChildren().addAll(
                new StackPane(eventImage),

                categoryLabel,
                title,
                location,
                dateTime,
                time,
                price,
                organizer,
                buttonBox);
        card.setAlignment(Pos.CENTER_LEFT);
        card.setPadding(new Insets(20));

        return card;
    }

    private VBox createEventCardWithImage(String imageUrl, String title, String description) {
        VBox card = new VBox(10); // Spacing between elements inside the card
        card.setPrefWidth(700); // Fixed width for the card to match the image
        card.setPadding(new Insets(20));
        card.setStyle("-fx-background-color: white; " +
                      "-fx-border-radius: 15; " + // Rounded corners
                      "-fx-background-radius: 15; " +
                      "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 5);"); // Subtle shadow

        // Placeholder for image/icon
        StackPane imagePlaceholder = new StackPane();
        imagePlaceholder.setPrefSize(100, 100); // Size of the grey square
        imagePlaceholder.setBackground(new Background(new BackgroundFill(Color.web("#d3d3d3"), new CornerRadii(10), Insets.EMPTY))); // Grey background with rounded corners
        
        // Load and display the image from the URL
        try {
            Image image = new Image(imageUrl); // true for background loading
            ImageView imageView = new ImageView(image);
            imageView.setFitWidth(660);
            imageView.setFitHeight(200);
            //imageView.setPreserveRatio(true); // Do not preserve ratio to fill the square
            imagePlaceholder.getChildren().add(imageView);
        } catch (Exception e) {
            // Fallback if image loading fails (e.g., invalid URL, network issue)
            Label errorLabel = new Label("Image Load Error");
            errorLabel.setTextFill(Color.RED);
            imagePlaceholder.getChildren().add(errorLabel);
            System.err.println("Failed to load image from URL: " + imageUrl + " - " + e.getMessage());
        }

        // Event Title
        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Inter", FontWeight.BOLD, 18));
        titleLabel.setWrapText(true); // Allow text to wrap
        titleLabel.setTextFill(Color.web("#333333"));

        // Event Description
        Label descriptionLabel = new Label(description);
        descriptionLabel.setFont(Font.font("Inter", FontWeight.NORMAL, 14));
        descriptionLabel.setWrapText(true); // Allow text to wrap
        descriptionLabel.setTextFill(Color.web("#666666")); // Lighter grey for description

        // Book Button
        Button bookButton = new Button("Book");
        bookButton.setFont(Font.font("Inter", FontWeight.BOLD, 14));
        bookButton.setTextFill(Color.WHITE);
        bookButton.setBackground(new Background(new BackgroundFill(Color.web("rgba(187, 6, 130, 1)"), new CornerRadii(8), Insets.EMPTY))); // Dark background for button
        bookButton.setPrefWidth(80); // Fixed width for the button
        bookButton.setPadding(new Insets(8, 0, 8, 0)); // Vertical padding
        bookButton.setOnAction((EventHandler<ActionEvent>) new EventHandler<ActionEvent>() {

                @Override
                public void handle(ActionEvent arg0) {
                        initialize();
                        Eventstage.setScene(BookingScene);
                        
                }
                
        });
                
        
    
        


        // Add elements to the card
        card.getChildren().addAll(imagePlaceholder, titleLabel, descriptionLabel, bookButton);

        // Align the button to the left (as it appears in the image)
        card.setAlignment(Pos.CENTER_LEFT); // Corrected this line
        VBox.setMargin(bookButton, new Insets(10, 0, 0, 0)); // Margin above the button

        return card;
    }
    private void initialize(){
       BookingFormUI bookNow=new BookingFormUI();
       bookNow.setBookingStage(Eventstage);
       BookingScene=new Scene(bookNow.createUI(this::handleback),500,500);
       bookNow.setBookingScene(BookingScene);
    }
    private void handleback(){
        Eventstage.setScene(EventScene);
}

    
}
