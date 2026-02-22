package com.meshminds.View;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

import java.io.InputStream;

public class OrphanageLanding {

    // --- IMAGE URLS: Replace the welcome URL. Icons are now loaded locally. ---
    private static final String WELCOME_IMAGE_URL = "/assets/Images/Homepage/orphan_landing[1].jpg";
    // --- LOCAL ICON PATHS: Place your icon images in
    // 'src/main/resources/assets/images/' ---
    private static final String ICON_HOMES_PATH = "/assets/Images/Homepage/child_icon[1].jpg";
    private static final String ICON_RESIDENTS_PATH = "/assets/Images/Homepage/education_icon[1].jpg";
    private static final String ICON_STAFF_PATH = "/assets/Images/Homepage/meals_icon[1].jpg";
    private static final String ICON_PROGRAMS_PATH = "/assets/Images/Homepage/emotional_icon[1].jpg";
    // --- END OF IMAGE PATHS ---

    Scene OrphanageLandScene, orphanageDetailsScene, admissionScene;
    Stage OrphanageLandStage;

    public void setOrphanageLandScene(Scene orphanageLandScene) {
        this.OrphanageLandScene = orphanageLandScene;
    }

    public void setOrphanageLandStage(Stage orphanageLandStage) {
        this.OrphanageLandStage = orphanageLandStage;
    }

    public Parent createOrphanageLandingPage(Runnable back) {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #f5f5f5;");

        // ----------- Header ------------
        HBox header = new HBox(20);
        header.setPadding(new Insets(20, 30, 20, 30));
        header.setStyle("-fx-background-color: rgb(250,169,169);");
        header.setAlignment(Pos.CENTER_RIGHT);

        Label details = createHeaderLabel("Details");
        Label logout = createHeaderLabel("Logout");

        details.setOnMouseClicked(e -> {
            System.out.println("Details clicked");
            initOrphanageDetails();
            OrphanageLandStage.setScene(orphanageDetailsScene);
        });

        logout.setOnMouseClicked(e -> {
            back.run();
            System.out.println("Logout clicked");
        });

        // "Admission" label removed as requested
        header.getChildren().addAll(details, logout);
        root.setTop(header);

        // ----------- Center Content ------------
        VBox mainLayout = new VBox(0);
        mainLayout.setAlignment(Pos.TOP_CENTER);
        mainLayout.setStyle("-fx-background-color: #FFFFFF;");

        StackPane welcomeSection = createWelcomeSection();
        VBox visionSection = createVisionSection();
        VBox impactSection = createImpactSection();

        mainLayout.getChildren().addAll(welcomeSection, visionSection, impactSection);

        ScrollPane scrollPane = new ScrollPane(mainLayout);
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setStyle("-fx-background-color: transparent;");

        root.setCenter(scrollPane);

        return root;
    }

    private Label createHeaderLabel(String text) {
        Label label = new Label(text);
        label.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        label.setTextFill(Color.BLACK);
        label.setOnMouseEntered(e -> label.setUnderline(true));
        label.setOnMouseExited(e -> label.setUnderline(false));
        label.setCursor(javafx.scene.Cursor.HAND);
        return label;
    }

    private StackPane createWelcomeSection() {
        StackPane stackPane = new StackPane();
        stackPane.setPrefHeight(500);
        stackPane.setBackground(
                new Background(new BackgroundFill(Color.rgb(45, 52, 54), CornerRadii.EMPTY, Insets.EMPTY)));

        ImageView imageView = new ImageView(new Image(getClass().getResourceAsStream(WELCOME_IMAGE_URL)));
        imageView.fitWidthProperty().bind(stackPane.widthProperty());
        imageView.fitHeightProperty().bind(stackPane.heightProperty());
        imageView.setPreserveRatio(false);

        Rectangle gradientOverlay = new Rectangle();
        gradientOverlay.widthProperty().bind(stackPane.widthProperty());
        gradientOverlay.heightProperty().bind(stackPane.heightProperty());

        LinearGradient gradient = new LinearGradient(
                0.4, 0, 0.9, 0, true, CycleMethod.NO_CYCLE,
                new Stop(0, Color.TRANSPARENT),
                new Stop(1, Color.rgb(45, 52, 54, 1.0)));
        gradientOverlay.setFill(gradient);

        VBox textContainer = new VBox(15);
        textContainer.setAlignment(Pos.CENTER_RIGHT);
        textContainer.setPadding(new Insets(0, 100, 0, 0));

        Label welcomeLabel = new Label("Welcome");
        welcomeLabel.setFont(Font.font("Georgia", FontWeight.BOLD, 48));
        welcomeLabel.setTextFill(Color.WHITE);
        welcomeLabel.setStyle("-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.8), 15, 0, 0, 7);");

        Label sloganLabel = new Label("A Place of Hope, a Promise for a Brighter Future.");
        sloganLabel.setFont(Font.font("Inter", FontWeight.NORMAL, 20));
        sloganLabel.setTextFill(Color.WHITE);
        sloganLabel.setWrapText(true);
        sloganLabel.setStyle("-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.9), 5, 0, 0, 5);");

        textContainer.getChildren().addAll(welcomeLabel, sloganLabel);

        stackPane.getChildren().addAll(imageView, gradientOverlay, textContainer);
        StackPane.setAlignment(textContainer, Pos.CENTER_RIGHT);

        return stackPane;
    }

    private VBox createVisionSection() {
        VBox visionBox = new VBox(20);
        visionBox.setAlignment(Pos.CENTER);
        visionBox.setPadding(new Insets(60, 50, 60, 50));
        visionBox.setStyle("-fx-background-color: #f8f9fa;");

        Text title = new Text("Our United Vision");
        title.setFont(Font.font("Georgia", FontWeight.BOLD, 32));
        title.setFill(Color.valueOf("#343a40"));

        Text visionText = new Text(
                "We believe every child deserves a safe, nurturing environment to grow, learn, and dream. " +
                        "This platform unites orphanages with a shared mission: to provide a foundation of love and opportunity. "
                        +
                        "By collaborating on resources, best practices, and community support, we strive to ensure every child "
                        +
                        "receives the care and guidance needed to build a bright and successful future.");
        visionText.setFont(Font.font("Inter", 16));
        visionText.setFill(Color.valueOf("#495057"));
        visionText.setWrappingWidth(800);
        visionText.setTextAlignment(TextAlignment.CENTER);
        visionText.setLineSpacing(5);

        visionBox.getChildren().addAll(title, visionText);
        return visionBox;
    }

    private VBox createImpactSection() {
        VBox impactSection = new VBox(30);
        impactSection.setAlignment(Pos.CENTER);
        impactSection.setPadding(new Insets(60, 50, 80, 50));
        impactSection.setStyle("-fx-background-color: #FFFFFF;");

        Text title = new Text("Our Journey in Numbers");
        title.setFont(Font.font("Georgia", FontWeight.BOLD, 32));
        title.setFill(Color.valueOf("#343a40"));

        HBox statsContainer = new HBox(40);
        statsContainer.setAlignment(Pos.CENTER);

        statsContainer.getChildren().addAll(
                createStatBox(ICON_HOMES_PATH, "1800+", "Cared children"),
                createStatBox(ICON_RESIDENTS_PATH, "500+", "Educational sponsors"),
                createStatBox(ICON_STAFF_PATH, "500+", "Meals served"),
                createStatBox(ICON_PROGRAMS_PATH, "700+", "Emotional support"));

        impactSection.getChildren().addAll(title, statsContainer);
        return impactSection;
    }

    private VBox createStatBox(String iconPath, String number, String description) {
        VBox box = new VBox(15);
        box.setAlignment(Pos.CENTER);
        box.setPrefSize(220, 220);
        box.setPadding(new Insets(20));
        box.setStyle(
                "-fx-background-color: white;" +
                        "-fx-border-color: #e0e0e0;" +
                        "-fx-border-width: 1;" +
                        "-fx-border-radius: 10;" +
                        "-fx-background-radius: 10;" +
                        "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 15, 0, 0, 3);");

        try (InputStream stream = getClass().getResourceAsStream(iconPath)) {
            ImageView icon;
            if (stream != null) {
                icon = new ImageView(new Image(stream));
            } else {
                System.err.println("Error: Icon resource not found at path: " + iconPath);
                icon = new ImageView(); // Create an empty view
            }
            icon.setFitHeight(64);
            icon.setFitWidth(64);

            Label numberLabel = new Label(number);
            numberLabel.setFont(Font.font("Inter", FontWeight.BOLD, 40));
            numberLabel.setTextFill(Color.valueOf("#2c3e50"));

            Label descLabel = new Label(description);
            descLabel.setFont(Font.font("Inter", FontWeight.NORMAL, 16));
            descLabel.setTextFill(Color.valueOf("#7f8c8d"));

            box.getChildren().addAll(icon, numberLabel, descLabel);

        } catch (Exception e) {
            System.err.println("Could not load icon: " + iconPath);
            e.printStackTrace();
        }

        return box;
    }

    private void initOrphanageDetails() {
        OrphanageDetails orphanageDetails = new OrphanageDetails();
        orphanageDetails.setOrphanDetails_Stage(OrphanageLandStage);
        orphanageDetailsScene = new Scene(orphanageDetails.getOrphanageDetailsContent(this::handleBack), 1000, 800);
    }

    private void initAdmission() {
        OrgAdmission organizationView = new OrgAdmission();
        organizationView.setOrgStage(OrphanageLandStage);
        admissionScene = new Scene(organizationView.createView(this::handleBack), 1000, 800);
    }

    private void handleBack() {
        OrphanageLandStage.setScene(OrphanageLandScene);
    }
}