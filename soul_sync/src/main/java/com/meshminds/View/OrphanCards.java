package com.meshminds.View;

import javafx.event.EventHandler;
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

public class OrphanCards {

    Scene orCardScene, orInfoScene;
    Stage orCardStage;

    public ScrollPane getOrphanCardsPane() {

        HomePage homePage = new HomePage();

        HBox navBar = homePage.createNavbar();

        // Search and Filter Row
        TextField searchBar = new TextField();
        searchBar.setPromptText("Search...");
        searchBar.setPrefWidth(700);
        searchBar.setPrefHeight(40);
        searchBar.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-border-radius: 10; -fx-border-width: 1; -fx-border-color: lightgray; -fx-prompt-text-fill: darkgray;");

        Label searchIcon = new Label("\uD83D\uDD0D");
        searchIcon.setTextFill(Color.DARKGRAY);
        searchIcon.setFont(Font.font(18));
        StackPane searchBox = new StackPane(searchBar, searchIcon);
        StackPane.setAlignment(searchIcon, Pos.CENTER_RIGHT);
        StackPane.setMargin(searchIcon, new Insets(0, 15, 0, 0));

        ComboBox<String> filterBox = new ComboBox<>();
        filterBox.setPromptText("Filter by");
        filterBox.getItems().addAll("Location");
        filterBox.setPrefWidth(100);
        filterBox.setPrefHeight(40);
        filterBox.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-border-radius: 10; -fx-border-width: 1; -fx-border-color: lightgray; -fx-prompt-text-fill: darkgray;");

        HBox searchFilterRow = new HBox(30, searchBox, filterBox);
        searchFilterRow.setPrefWidth(700);
        searchFilterRow.setPrefHeight(40);
        searchFilterRow.setAlignment(Pos.CENTER_LEFT);

        // Cards Container
        VBox cardsBox = new VBox(15);
        cardsBox.getChildren().addAll(
            createOldAgeHomeCard("Shishu Mandir", "Location : Shivajinagar",
                new String[]{"Doctor Visits", "Meals", "24/7 Care", "Activities", "+more"},
                "A warm and welcoming care home providing comprehensive support for seniors. Our dedicated staff ensures comfort, safety,\n and engaging activities for all residents.",
                "Assets\\Images\\orphanage_2.jpeg"
            ),
            createOldAgeHomeCard("Anand Ashram", "Location : PCMC",
                new String[]{"Homely Environment", "Meals", "Medical", "Fitness", "+more"},
                "Modern independent living community with assisted care options. Features spacious apartments, fitness center, and beautiful\n gardens for active seniors.",
                "Assets\\Images\\orphanage_3.jpeg"
            ),
            createOldAgeHomeCard("Vatsalya Bhavan", "Location : Baner",
                new String[]{"Security", "Medical Check Up", "Spiritual sessions", "Social", "+more"},
                "Specialized care facility focusing on memory care and rehabilitation services. Offers therapeutic programs and social activities\n in a peaceful environment.",
                "Assets\\Images\\orphanage_4.jpeg"
            ),
            createOldAgeHomeCard("Nirmalashram", "Location : Katraj",
                new String[]{"Doctor Visits", "24/7 Security", "Nutritious Food", "Gardening", "+more"},
                "An old age home dedicated to providing shelter, care,and dignity to elderly individuals in need. It offers a peaceful environment\n with basic medical support, nutritious meals.",
                "Assets\\Images\\orphanage_6.jpeg"
            ),
            createOldAgeHomeCard("Bal Gruh", "Location : Koregaon Park",
                new String[]{"Overall Care", "Regular Check Ups", "Hygiene", "Power Backup", "+more"},
                "Offers a comfortable and nurturing environment with personalized care, assisted living, and nursing services tailored to promote\n dignity and well-being in old age.",
                "Assets\\Images\\orphanage_6.jpeg"
            )
        );

        VBox main = new VBox(20, navBar, searchFilterRow, cardsBox);
        main.setPadding(new Insets(20));

        ScrollPane scrollPane = new ScrollPane(main);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setFitToWidth(true);

        return scrollPane;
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

        HBox facilitiesBox = new HBox(15);
        for (String facility : facilities) {
            Text facilityText = new Text(facility);
            facilityText.setFont(Font.font("Candara", FontWeight.BOLD, 17));
            HBox facilityBox = new HBox(40, facilityText);
            facilitiesBox.getChildren().add(facilityBox);
        }

        Text descText = new Text(description);
        descText.setFont(Font.font("Candara", 15));
        TextFlow descFlow = new TextFlow(descText);
        descFlow.setLineSpacing(5);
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
        viewDetails.setStyle("-fx-background-color: rgba(193,34,105,1); -fx-background-radius: 20;");
        //button call
        viewDetails.setOnAction(event -> {
            initialized();
            orCardStage.setScene(orInfoScene);
        });

        locBtnBox.getChildren().addAll(locationBox, spacer, viewDetails);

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

        Rectangle clip = new Rectangle(300, 150);
        clip.setArcWidth(30);
        clip.setArcHeight(30);
        imageView.setClip(clip);

        return imageView;
    }

    private void initialized(){
        OrphanInfo1 orphanInfoPage = new OrphanInfo1();
        orphanInfoPage.setOrphanInfoStage(orCardStage);
        orInfoScene = new Scene(orphanInfoPage.createOrphan1(this::handleBackButton),1000,700);
        orphanInfoPage.setOrphanInfoScene(orInfoScene);
    }

    private void handleBackButton(){
        orCardStage.setScene(orCardScene);
    }

}
