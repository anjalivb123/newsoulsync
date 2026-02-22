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

public class OldLanding {

    // --- IMAGE URLS: Replace the welcome URL. Icons are now loaded locally. ---
    private static final String WELCOME_IMAGE_URL = "/assets/Images/Homepage/old_landing[1].png";
    // --- LOCAL ICON PATHS: Place your icon images in
    // 'src/main/resources/assets/images/' ---
    private static final String ICON_HOMES_PATH = "/assets/Images/Homepage/homes_icon[1].jpg";
    private static final String ICON_RESIDENTS_PATH = "assets/Images/Homepage/residents_icon[1].jpg";
    private static final String ICON_STAFF_PATH = "assets/Images/Homepage/staff_icon[1].jpg";
    private static final String ICON_PROGRAMS_PATH = "assets/Images/Homepage/programs_icon[1].jpg";
    // --- END OF IMAGE PATHS ---

    Scene OldLandScene, oldAgeDetailsScene, orgScene;
    Stage OldLandStage;

    public void setOldLandScene(Scene oldLandScene) {
        this.OldLandScene = oldLandScene;
    }

    public void setOldLandStage(Stage oldLandStage) {
        this.OldLandStage = oldLandStage;
    }

    public Parent createOldLandingPage(Runnable back) {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #f5f5f5;");

        // ----------- Header ------------
        HBox header = new HBox(20);
        header.setPadding(new Insets(20, 30, 20, 30));
        header.setStyle("-fx-background-color: rgb(250,169,169);");
        header.setAlignment(Pos.CENTER_RIGHT);

        Label details = createHeaderLabel("Details");
        Label admission = createHeaderLabel("Admission");
        Label logout = createHeaderLabel("Logout");

        details.setOnMouseClicked(e -> {
            System.out.println("Details clicked");
            initOrphDetails();
            OldLandStage.setScene(oldAgeDetailsScene);
        });

        admission.setOnMouseClicked(e -> {
            initOrphAdmission();
            OldLandStage.setScene(orgScene);
            System.out.println("Admission clicked");
        });

        logout.setOnMouseClicked(e -> {
            back.run();
            System.out.println("Logout clicked");
        });

        header.getChildren().addAll(details, admission, logout);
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

        // --- Background Image ---
        ImageView imageView = new ImageView(new Image(getClass().getResourceAsStream(WELCOME_IMAGE_URL)));
        // MODIFICATION: These bindings ensure the image stretches to fill the container
        imageView.fitWidthProperty().bind(stackPane.widthProperty());
        imageView.fitHeightProperty().bind(stackPane.heightProperty());
        imageView.setPreserveRatio(false);

        // --- Gradient Overlay to fade the image from left to right ---
        Rectangle gradientOverlay = new Rectangle();
        // MODIFICATION: Bind overlay size to container size
        gradientOverlay.widthProperty().bind(stackPane.widthProperty());
        gradientOverlay.heightProperty().bind(stackPane.heightProperty());

        // MODIFICATION: Inverted the gradient to fade from transparent on the left to
        // solid on the right
        LinearGradient gradient = new LinearGradient(
                0.4, 0, // Start fading from 40% across
                0.9, 0, // End fading at 90% across
                true, CycleMethod.NO_CYCLE,
                new Stop(0, Color.TRANSPARENT), // Left side is transparent (image visible)
                new Stop(1, Color.rgb(45, 52, 54, 1.0)) // Right side is solid dark color
        );
        gradientOverlay.setFill(gradient);

        // --- Welcome Text ---
        VBox textContainer = new VBox(15);
        // MODIFICATION: Aligned text to the right
        textContainer.setAlignment(Pos.CENTER_RIGHT);
        textContainer.setPadding(new Insets(0, 100, 0, 0));

        Label welcomeLabel = new Label("Welcome");
        welcomeLabel.setFont(Font.font("Georgia", FontWeight.BOLD, 48));
        welcomeLabel.setTextFill(Color.WHITE);
        welcomeLabel.setStyle("-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.8), 15, 0, 0, 7);");

        Label sloganLabel = new Label("Here Experience is Cherished and Dignity is Preserved.");
        sloganLabel.setFont(Font.font("Inter", FontWeight.NORMAL, 25));
        sloganLabel.setTextFill(Color.WHITE);
        sloganLabel.setWrapText(true);
        sloganLabel.setStyle("-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.9), 5, 0, 0, 5);");

        textContainer.getChildren().addAll(welcomeLabel, sloganLabel);

        // Layer everything together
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
                "We believe that every senior deserves to live their golden years with respect, safety, and joy. " +
                        "This platform brings together compassionate old age homes under a single, unified mission: to create a nurturing community "
                        +
                        "that provides not just shelter, but a true home. By sharing resources, upholding the highest standards of care, and fostering "
                        +
                        "a network of support, we ensure that every resident feels valued, connected, and cherished.");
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
                createStatBox(ICON_HOMES_PATH, "85+", "Homes United"),
                createStatBox(ICON_RESIDENTS_PATH, "2,500+", "Residents Served"),
                createStatBox(ICON_STAFF_PATH, "1,000+", "Dedicated Staff"),
                createStatBox(ICON_PROGRAMS_PATH, "50+", "Community Programs"));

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

        // Load image from local resources for reliability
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

    private void initOrphDetails() {
        OldAgeDetails oldAgeDetails = new OldAgeDetails();
        oldAgeDetails.setOldAgeDetailsStage(OldLandStage);
        oldAgeDetailsScene = new Scene(oldAgeDetails.getOldAgeDetailsPane(this::handlebtn), 1000, 800);
    }

    private void initOrphAdmission() {
        OrgAdmission organizationView = new OrgAdmission();
        organizationView.setOrgStage(OldLandStage);
        orgScene = new Scene(organizationView.createView(this::handlebtn), 1000, 800);
    }

    private void handlebtn() {
        OldLandStage.setScene(OldLandScene);
    }
}