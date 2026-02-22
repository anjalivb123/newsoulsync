package com.meshminds.View;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class AboutUs {

    Stage aboutUs_Stage;
    Scene aboutUs_Scene;

    public void setAboutUs_Stage(Stage aboutUs_Stage) {
        this.aboutUs_Stage = aboutUs_Stage;
    }

    public void setAboutUs_Scene(Scene aboutUs_Scene) {
        this.aboutUs_Scene = aboutUs_Scene;
    }

    public ScrollPane getAboutUsContent(Runnable back) {

        Navbar nav = new Navbar();
        nav.setNavBar_Stage(aboutUs_Stage); // ✅ Crucial to avoid NullPointerException
        HBox NAV = nav.createNavbar();

        //HomePage homePage = new HomePage();
        //HBox footer = homePage.createFooter();

        // Main VBox that holds all content
        VBox contentBox = new VBox(20); // vertical spacing
        contentBox.setAlignment(Pos.CENTER);
        contentBox.setStyle("-fx-background-color: #fdfdfd");

        // Image at the top
        ImageView imageView = new ImageView(new Image("assets\\Images\\Homepage\\about1.png"));
        imageView.setFitWidth(800);
        imageView.setPreserveRatio(true);

        // "ABOUT US" title
        Label titleLabel = new Label("ABOUT US");
        titleLabel.setFont(Font.font("Candara", FontWeight.BOLD, 36));

        // Tagline
        Label taglineLabel = new Label("Every Life Deserves to Be Cherished");
        taglineLabel.setFont(Font.font("Candara", FontWeight.BOLD, 24));
        taglineLabel.setStyle("-fx-text-fill: #666;");

        // Description text
        Label descriptionLabel = new Label(
                "We are committed to connecting communities with a shared purpose—bringing care, love, and dignity to the lives of the elderly and children. "
                        +
                        "Our platform bridges generations and hearts, creating lasting bonds and impactful contributions.\n\n"
                        +
                        "By combining technology and compassion, we aim to build a better, kinder future together.");
        descriptionLabel.setFont(Font.font("Candara", 16));
        descriptionLabel.setWrapText(true);
        descriptionLabel.setMaxWidth(800);
        descriptionLabel.setStyle("-fx-text-alignment: center;");

        HBox cardContainer = new HBox(40, createGratitudeCard(), createTeamThanksCard());
        cardContainer.setAlignment(Pos.CENTER);

        // Add all content to VBox
        contentBox.getChildren().addAll(NAV, imageView, titleLabel, taglineLabel, descriptionLabel, cardContainer);

        ScrollPane scrollPane = new ScrollPane(contentBox);
        scrollPane.setFitToWidth(true); // Makes content fit the viewport width
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER); // Disables horizontal scroll
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER); // Keeps vertical scroll
        scrollPane.setStyle("-fx-background: #fdfdfd;");

        return scrollPane;
    }

    // shashi sir photo
    private VBox createGratitudeCard() {
        // Circular Image
        Image image = new Image("assets\\Images\\Homepage\\shahisir.png");
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(210);
        imageView.setFitHeight(210);
        imageView.setClip(new Circle(105, 105, 105)); // CenterX, CenterY, Radius
        Label title = new Label("Shashi Bagal");
        title.setFont(Font.font("Candara", FontWeight.BOLD, 20));
        title.setAlignment(Pos.CENTER);
        // title.setStyle("-fx-font-size: 20; -fx-text-fill: #010101ff ;");
        // title.setAlignment(Pos.CENTER);
        // Text below image
        Label message = new Label(
                "We express our heartfelt gratitude to the Shashi Sir who continuously support and uplift us in need.You didn’t just teach us lessons from books, but lessons for life. We’re grateful for every word, every encouragement, and every push to be better");
        message.setWrapText(true);
        message.setFont(Font.font("Candara", 16));
        // message.setStyle("-fx-font-size: 17; -fx-text-fill: #010101ff ;");

        message.setAlignment(Pos.CENTER);

        VBox card = new VBox(15, imageView, title, message);
        card.setAlignment(Pos.CENTER);
        card.setPrefWidth(500);
        card.setPrefHeight(450);
        //card.setPadding(new Insets(20));
        card.setStyle("-fx-background-color: #feebf4ff; -fx-background-radius: 10;");
        return card;
    }

    // other mentors gratitude
    private VBox createTeamThanksCard() {
        Label title = new Label("Thank You Team & \n to the Mentors");
        title.setFont(Font.font("Candara", FontWeight.BOLD, 20));
        // title.setStyle("-fx-font-size: 20; -fx-text-fill: #121212ff;");

        // Circular Image
        Image image = new Image("assets\\Images\\Homepage\\core2weblogo.png");
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(70);
        imageView.setFitHeight(70);
        imageView.setClip(new Circle(35, 35, 35));

        HBox hb = new HBox(20, imageView, title);

        Label content = new Label(
                "We extend our deepest appreciation to every team member whose dedication and compassion make all this possible.The success of our project is not just ours—it’s a reflection of your unwavering belief in us. Thank you for mentoring with heart and wisdom.");
        content.setWrapText(true);
        content.setFont(Font.font("Candara", 16));
        // content.setStyle("-fx-font-size: 16; -fx-text-fill: #121212ff;");

        Label grName = new Label("MeshMinds");
        grName.setFont(Font.font("Candara", FontWeight.BOLD, 18));
        Label prjName = new Label("SoulSync");
        prjName.setFont(Font.font("Candara", FontWeight.BOLD, 18));
        Label tmem = new Label("Group Leader : Anshika Bule");
        tmem.setFont(Font.font("Candara", 16));
        Label tmem1 = new Label("Member : Manaswi Kotwal");
        tmem1.setFont(Font.font("Candara", 16));

        Label tmem2 = new Label("Member : Pranjal Kumbhar");
        tmem2.setFont(Font.font("Candara", 16));

        Label tmem3 = new Label("Member : Anjali Bhatadde");
        tmem3.setFont(Font.font("Candara", 16));

        VBox card = new VBox(15, hb, content, grName, prjName, tmem, tmem1, tmem2, tmem3);
        card.setPrefWidth(500);
        card.setPrefHeight(450);
        card.setAlignment(Pos.TOP_CENTER);
        //card.setPadding(new Insets(20));
        card.setStyle("-fx-background-color: #e4faffff; -fx-background-radius: 10;");
        return card;
    }

}