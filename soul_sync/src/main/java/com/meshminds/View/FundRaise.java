package com.meshminds.View;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Stage;

public class FundRaise {

    Stage fundraisestage;
    Scene fundraisescene, Donatescene;

    public void setFundraisestage(Stage fundraisestage) {
        this.fundraisestage = fundraisestage;
    }

    public void setFundraisescene(Scene fundraisescene) {
        this.fundraisescene = fundraisescene;
    }

    public ScrollPane createscene(Runnable back) {
        System.out.println("in fund raise page");
        Navbar nav = new Navbar();
        // System.out.println("Button clicked");
        nav.setNavBar_Stage(fundraisestage); // ✅ Crucial to avoid NullPointerException

        HBox navBar = nav.createNavbar();

        VBox root = new VBox(30);
        root.setPadding(new Insets(20));
        // root.setMaxWidth();
        // root.setMaxHeight(840);
        root.setStyle("-fx-background-color: #ffffff;");

        // 1. Header Section
        VBox header = new VBox(10);
        Label title = new Label("Make a Difference Today");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 30));

        Label subtitle = new Label(
                "Your donation can change lives. Choose from various causes and help build a better world for everyone.");
        subtitle.setFont(Font.font("Arial", 20));
        subtitle.setTextFill(Color.GRAY);
        subtitle.setWrapText(true);

        // HBox buttons = new HBox(10);
        // Button donateBtn = new Button("Start Donating");
        // Button learnBtn = new Button("Learn More");

        // buttons.getChildren().addAll(donateBtn, learnBtn);

        header.getChildren().addAll(title, subtitle);
        header.setAlignment(Pos.CENTER_LEFT);
        HBox img = new HBox(40);
        Image img1 = new Image("assets\\Images\\Homepage\\donate.png");
        ImageView imgv = new ImageView(img1);
        imgv.setFitHeight(300);
        imgv.setFitWidth(900);
        img.getChildren().addAll(header, imgv);

        // 2. Stats Section
        HBox stats = new HBox(70);
        stats.setAlignment(Pos.CENTER);

        stats.getChildren().addAll(
                createStatBox("$2.5M", "Total Donated"),
                createStatBox("15,000+", "Lives Impacted"),
                createStatBox("50+", "Active Causes"));

        // 3. Cause Cards Section
        VBox causesSection = new VBox(15);
        causesSection.setPadding(new Insets(40, 70, 40, 70));
        Label chooseLabel = new Label("Choose Your Cause");
        chooseLabel.setFont(Font.font("Arial", FontWeight.BOLD, 22));

        GridPane causeGrid = new GridPane();
        causeGrid.setHgap(80);
        causeGrid.setVgap(20);

        causeGrid.add(createCauseCard("Education", "Help orphans tuition, and supplies.",
                "₹500 = notebooks for 5 children", "assets\\Images\\Homepage\\education.jpeg"), 0, 0);
        causeGrid.add(createCauseCard("Healthcare", "Provide medical care to the elderly.", "₹1000 = 2 checkups",
                "assets\\Images\\Homepage\\health-checkup.jpg"), 1, 0);
        causeGrid.add(createCauseCard("Books & Library", "Support green initiatives in communities.",
                "₹300 = 2 tree saplings", "assets\\Images\\Homepage\\pict_large.jpg"), 2, 0);
        causeGrid.add(createCauseCard("Clothing Support", "Provide Warm Cloths for those in need",
                "₹500 = Clothes for children", "assets\\Images\\Homepage\\cloth.jpg"), 3, 0);
        causeGrid.add(createCauseCard("Clean Water", "Install clean water filters for homes and Orphanage ", "₹700 = 1 filter",
                "assets\\Images\\Homepage\\water.png"), 0, 1);
        causeGrid.add(createCauseCard("Food Security", "Feed orphans and elders healthy meals.", "₹300 = 6 meals",
                "assets\\Images\\Homepage\\food.jpg"), 1, 1);
        causeGrid.add(createCauseCard("Shelter", "Support renovations and safe housing.", "₹2000 = one month's rent",
                "assets\\Images\\Homepage\\images (1).jpeg"), 2, 1);
        causeGrid.add(createCauseCard("Food Shelter", "Help orphans with books, tuition, and supplies.",
                "₹500 = notebooks for 5 children", "assets\\Images\\Homepage\\foodold.png"), 3, 1);

        causesSection.getChildren().addAll(chooseLabel, causeGrid);

        // 4. How It Works
        VBox howItWorks = new VBox(10);
        howItWorks.setPadding(new Insets(0, 0, 0, 0));
        Label howLabel = new Label("How It Works");
        howLabel.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        howLabel.setAlignment(Pos.CENTER);

        HBox steps = new HBox(60);
        steps.setAlignment(Pos.CENTER);

        steps.getChildren().addAll(
                createStep("1.Choose a Cause", "Select from education, healthcare, food and more."),
                createStep("2.Make a Donation", "Choose your amount and complete the payment."),
                createStep("3.Track Impact", "See updates and reports from SoulSync partners."));

        howItWorks.getChildren().addAll(howLabel, steps);

        // Final Assembly
        root.getChildren().addAll(navBar, img, stats, causesSection, howItWorks);

        ScrollPane sp = new ScrollPane(root);
        sp.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
    
        sp.setFitToWidth(true);
        return sp;
    }

    private VBox createStatBox(String bigText, String subText) {
        Label stat = new Label(bigText);
        stat.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        Label label = new Label(subText);
        label.setFont(Font.font("Arial", 15));
        label.setTextFill(Color.GRAY);

        VBox box = new VBox(stat, label);
        box.setAlignment(Pos.CENTER);
        return box;
    }

    private VBox createStep(String title, String desc) {
        Label titleLbl = new Label(title);
        titleLbl.setFont(Font.font("Arial", FontWeight.BOLD, 14));

        Label descLbl = new Label(desc);
        descLbl.setFont(Font.font("Arial", 15));
        descLbl.setTextFill(Color.GRAY);
        descLbl.setWrapText(true);

        VBox step = new VBox(5, titleLbl, descLbl);
        step.setAlignment(Pos.CENTER);
        step.setMaxWidth(200);
        return step;
    }

    private VBox createCauseCard(String title, String desc, String impact, String imagePath) {
        ImageView imgView = new ImageView();
        try {
            Image image = new Image(imagePath, 250, 150, false, true);
            imgView.setImage(image);
        } catch (Exception e) {
            System.out.println("Image not found: " + imagePath);
        }

        StackPane imagePane = new StackPane(imgView);
        imagePane.setPrefSize(250, 150);
        imagePane.setStyle("-fx-background-color: #eee; -fx-border-color: #ccc; -fx-border-radius: 8;");

        Label titleLbl = new Label(title);
        titleLbl.setFont(Font.font("Arial", FontWeight.BOLD, 16));

        Label descLbl = new Label(desc);
        descLbl.setFont(Font.font("Arial", 12));
        descLbl.setWrapText(true);
        descLbl.setTextFill(Color.GRAY);

        Label impactLbl = new Label(impact);
        impactLbl.setFont(Font.font("Arial", FontPosture.ITALIC, 12));
        impactLbl.setTextFill(Color.DARKGREEN);

        Button donateBtn = new Button("Donate Now");
        donateBtn.setStyle("-fx-background-color: rgba(250, 169, 169, 1);");
        donateBtn.setOnAction(new EventHandler<ActionEvent>() {

            @Override
            public void handle(ActionEvent arg0) {
                System.out.println("Button Clicked");

                initialize();
                fundraisestage.setScene(Donatescene);

            }

        });

        VBox card = new VBox(10, imagePane, titleLbl, descLbl, impactLbl, donateBtn);
       card.setPadding(new Insets(10));
        card.setStyle("-fx-background-color: #fafafa; -fx-border-color: #ddd;");
        card.setPrefWidth(250);
        return card;
    }

    private void initialize() {
        Donate donate = new Donate();
        donate.setDonatestage(fundraisestage);
        Donatescene = new Scene(donate.createscene(this::handlebtn), 500, 500);
        donate.setDonatescene(Donatescene);
        System.out.println("All code executed");
    }

    private void handlebtn() {
        fundraisestage.setScene(fundraisescene);
    }

}
