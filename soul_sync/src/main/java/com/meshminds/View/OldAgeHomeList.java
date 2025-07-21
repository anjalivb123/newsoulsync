package com.meshminds.View;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
//import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.stage.Stage;

public class OldAgeHomeList extends Application {

    @Override
    public void start(Stage primaryStage) {

        // Search and Filter Row

        TextField searchBar = new TextField();
        searchBar.setPromptText("Search...");
        searchBar.setPrefWidth(700);
        searchBar.setPrefHeight(40);
        searchBar.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-border-radius: 10; -fx-border-width: 1; -fx-border-color: lightgray; -fx-prompt-text-fill: darkgray;");

        // Add search icon (placeholder using Unicode icon or replace with actual image/icon)
        Label searchIcon = new Label("\uD83D\uDD0D");   
        searchIcon.setTextFill(Color.DARKGRAY);
        searchIcon.setFont(Font.font(18));
        StackPane searchBox = new StackPane(searchBar, searchIcon);
        StackPane.setAlignment(searchIcon, Pos.CENTER_RIGHT);
        StackPane.setMargin(searchIcon, new Insets(0, 15, 0, 0));

        ComboBox<String> filterBox = new ComboBox<>();
        filterBox.setPromptText("Filter by");
        filterBox.getItems().addAll("Location");
        filterBox.setPrefWidth(100);     // Smaller width
        filterBox.setPrefHeight(40);     // Same height as TextField
        //filterBox.setEditable(true);     // Optional: editable or not
        filterBox.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-border-radius: 10; -fx-border-width: 1; -fx-border-color: lightgray; -fx-prompt-text-fill: darkgray;");

        HBox searchFilterRow = new HBox(30, searchBox, filterBox);
        searchFilterRow.setPrefWidth(700);
        searchFilterRow.setPrefHeight(40);
        searchFilterRow.setAlignment(Pos.CENTER_LEFT);

        // Add multiple cards

        VBox cardsBox = new VBox(15);

         cardsBox.getChildren().addAll(
             createOldAgeHomeCard("Shanti Niketan", "Location : Shivajinagar", 
                 new String[]{"Doctor Visits", "Meals", "24/7 Care", "Activities"},
                 "A warm and welcoming care home providing comprehensive support for seniors. Our dedicated staff ensures comfort, safety,\n and engaging activities for all residents.",
                    "assets\\images\\OldAgeList\\old_age1.jpg"
             ),
             createOldAgeHomeCard("Anandam Old Age Home", "Location : PCMC", 
                 new String[]{"Homely Environment", "Meals", "Medical", "Fitness"},
                 "Modern independent living community with assisted care options. Features spacious apartments, fitness center, and beautiful\n gardens for active seniors.",
                    "assets\\images\\OldAgeList\\old_age2.jpg"
             ),
             createOldAgeHomeCard("Antara Senior Living", "Location : Baner", 
                 new String[]{"Security", "Medical Check Up", "Spiritual sessions", "Social"},
                 "Specialized care facility focusing on memory care and rehabilitation services. Offers therapeutic programs and social activities\n in a peaceful environment.",
                    "assets\\images\\OldAgeList\\old_age3.jpg"
             ),

             createOldAgeHomeCard("Aasha Bhavan", "Location : Katraj", 
                 new String[]{"Doctor Visits", "24/7 Security", "Nutricious Food", "Gardening"},
                 "An old age home dedicated to providing shelter, care,and dignity to elderly individuals in need. It offers a peaceful environment\n with basic medical support, nutritious meals.",
                    "assets\\images\\OldAgeList\\old_age4.jpg"
             ),

             createOldAgeHomeCard("Nisarga Care Old Age Home", "Location : Koregaon Park", 
                 new String[]{"Overall Care", "Regular Check Ups", "Hygiene", "Power Backup"},
                 "Offers a comfortable and nurturing environment with personalized care, assisted living, and nursing services tailored to promote\n dignity and well-being in old age.",
                    "assets\\images\\OldAgeList\\old_age5.jpg"
             )
         );

    

        VBox main = new VBox(20, searchFilterRow, cardsBox);
        main.setPadding(new Insets(20));

        ScrollPane sp = new ScrollPane(main);
        sp.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        sp.setFitToWidth(true);
        

        Scene scene = new Scene(sp, 1000, 800);
        primaryStage.setTitle("Old Age Home Listings");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private HBox createOldAgeHomeCard(String name, String location, String[] facilities, String description, String imagePath) {

        ImageView imageView = createRoundedImage(imagePath);

        HBox card = new HBox(50);
        card.setPadding(new Insets(20));
        card.setStyle("-fx-background-color: rgb(255,255,255); -fx-border-color: lightgray; -fx-border-radius: 20; -fx-background-radius: 20;");
        card.setAlignment(Pos.CENTER_LEFT);

        VBox detailsBox = new VBox(10);

        Text nameText = new Text(name);
        nameText.setFont(Font.font("Candara", FontWeight.BOLD, 25));

         // Facilities row
         HBox facilitiesBox = new HBox(15);
         for (String facility : facilities) {
             Text facilityText = new Text(facility);
             facilityText.setFont(Font.font("Candara",FontWeight.BOLD, 17));
             HBox facilityBox = new HBox(40, facilityText);
             facilitiesBox.getChildren().add(facilityBox);
         }

         // Description
         Text descText = new Text(description);
         descText.setFont(Font.font("Candara", 15));
         //descText.setWrappingWidth(700);

         TextFlow descFlow = new TextFlow(descText);
         descFlow.setLineSpacing(5);
         VBox.setMargin(descFlow, new Insets(5, 0, 10, 0));

         // Location and Button Row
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
         viewDetails.setStyle("-fx-background-color: rgba(193,34,105,1); -fx-background-radius: 20;");

         locBtnBox.getChildren().addAll(locationBox, spacer, viewDetails);
         //locBtnBox.setAlignment(Pos.CENTER_RIGHT);

         detailsBox.getChildren().addAll(nameText, facilitiesBox, descFlow, locBtnBox);

           card.getChildren().addAll(imageView, detailsBox);
         return card;
     }

    private ImageView createRoundedImage(String imagePath) {
    Image image = new Image(imagePath);
    ImageView imageView = new ImageView(image);
    imageView.setFitWidth(300);
    imageView.setFitHeight(150);
    imageView.setPreserveRatio(false);

    Rectangle clip = new Rectangle(300,150);
    clip.setArcWidth(30);
    clip.setArcHeight(30);
    imageView.setClip(clip);

    return imageView;
    }

}

