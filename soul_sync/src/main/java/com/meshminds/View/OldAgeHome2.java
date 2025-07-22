package com.meshminds.View;

import com.meshminds.View.OldAgeHome1;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
//import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class OldAgeHome2 {

    HomePage homePage =  new HomePage();

    Stage oldAgeHome2_Stage;
    Scene oldAgeHome2_Scene, admissionForm_Scene;

    public void setOldAgeHome2_Stage(Stage oldAgeHome2_Stage) {
        this.oldAgeHome2_Stage = oldAgeHome2_Stage;
    }

    public void setOldAgeHome2_Scene(Scene oldAgeHome2_Scene) {
        this.oldAgeHome2_Scene = oldAgeHome2_Scene;
    }

    public void setAdmissionForm_Scene(Scene admissionForm_Scene) {
        this.admissionForm_Scene = admissionForm_Scene;
    }

    OldAgeHome1 oldAgeHome1 = new OldAgeHome1();

    public ScrollPane getContent() {

        HBox navBar = homePage.createNavbar();

        VBox cardBox = new VBox(10);
        cardBox.getChildren().addAll(
                oldAgeHome1.createOldAgeHomeCard(
                        "Anandam Old Age Home",
                        "Anandam is run by the Anandam Trust, established in 1995, which began managing a free home for elders. The initiative\n was pursued by its founder, Mrs Bhageerathy Ramamoorthy,who envisioned a safe, caring refuge for seniors ",
                        "To provide a safe, nurturing, and dignified living environment for destitute senior citizens—free of cost—where they\n are respected, cared for, and empowered to live with purpose and joy. we aim to foster in shared humanity.",
                        "assets\\images\\OldAgeHome1\\old_age2.jpg"));

        Label facilities = new Label("What we provide?");
        facilities.setStyle(
                "-fx-font-size: 28px; -fx-font-weight: bold; -fx-font-family: 'Candara'; -fx-text-alignment: center;");

        GridPane facilitiesGp = new GridPane();
        facilitiesGp.setHgap(150);
        facilitiesGp.setVgap(30);
        facilitiesGp.setPadding(new Insets(10));
        facilitiesGp.setAlignment(Pos.CENTER);

        facilitiesGp.add(oldAgeHome1.createFacility("assets\\Images\\OldAgeHome\\homely_env.jpg", "Homely Environment"), 0, 0);
        facilitiesGp.add(oldAgeHome1.createFacility("assets\\Images\\OldAgeHome\\meals_2.jpeg", "Meals"), 1,
                0);
        facilitiesGp.add(oldAgeHome1.createFacility("assets\\Images\\OldAgeHome\\medical.jpg", "Medical"), 2, 0);
        facilitiesGp.add(oldAgeHome1.createFacility("assets\\Images\\OldAgeHome\\fitness.jpg", "Fitness"),
                0, 1);
        facilitiesGp.add(
                oldAgeHome1.createFacility("assets\\Images\\OldAgeHome\\prayer.jpg", "Prayer"), 1, 1);
        facilitiesGp.add(
                oldAgeHome1.createFacility("assets\\Images\\OldAgeHome\\yoga_3.jpg","Yoga"), 2, 1);

        Label gallery = new Label("Our Gallery");
        gallery.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-font-family: 'Candara';");

        ScrollPane galleryScroll = createGallerySection();

        Text review = new Text("Our Testimonials");
        review.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-font-family: 'Candara';");

        Text review_tag = new Text("Heartfelt reflections from our extended family");
        review_tag.setStyle("-fx-font-size: 18px; -fx-font-family: 'Candara';");

        HBox review_Hb = new HBox(25);
        review_Hb.setAlignment(Pos.CENTER);
        review_Hb.getChildren().addAll(
                oldAgeHome1.createReviewCard("assets\\images\\OldAgeHome1\\review1_1.jpeg", "Vidya Sinha",
                        "At this stage in life, what we seek most is dignity,\n care, and companionship—and I found all of that at\n Anandam Old Age Home. The atmosphere\n is warm, the rooms are clean, and the\n staff is always attentive and kind."),
                oldAgeHome1.createReviewCard("assets\\Images\\OldAgeHome\\review2_2.jpg", "Mohan Lal Sharma",
                        "After spending over a year at Anandam Old Age Home, I\n can wholeheartedly say it has become my second family.\nI especially enjoy the morning yoga sessions and\n the cultural programs that keep us engaged and active."),
                oldAgeHome1.createReviewCard("assets\\images\\OldAgeHome1\\review1_2.jpg", "Kamla Sharma",
                        "I enjoy spending time in the garden,participating in bhajan\n evenings, and talking with my new friends here. My\n health has improved and so my peace of mind"));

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
        fundBtn.setStyle(
                "-fx-background-color: rgba(193, 34, 105, 1); -fx-text-fill: white; -fx-background-radius: 22; -fx-font-size: 14px;");
        eventBtn.setPrefHeight(40);
        eventBtn.setPrefWidth(150);
        eventBtn.setStyle(
                "-fx-background-color: rgba(193, 34, 105, 1); -fx-text-fill: white; -fx-background-radius: 22; -fx-font-size: 14px;");

        HBox btns = new HBox(30, fundBtn, eventBtn);
        btns.setAlignment(Pos.CENTER);

        button_nav.getChildren().addAll(slogan, slogan2, btns);

        VBox main = new VBox(20, navBar, cardBox, facilities, facilitiesGp, gallery, galleryScroll, review, review_tag,
                review_Hb, button_nav);
        main.setPadding(new Insets(10));

        ScrollPane sp = new ScrollPane(main);
        sp.setFitToWidth(true);
        sp.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        return sp;
    }

    private ScrollPane createGallerySection() {
        ImageView img1 = oldAgeHome1.createGalleryImage("assets\\Images\\OldAgeHome\\image1_1.jpeg", 520, 270);
        ImageView img2 = oldAgeHome1.createGalleryImage("assets\\Images\\OldAgeHome\\image1_2.jpg", 270, 270);
        ImageView img3 = oldAgeHome1.createGalleryImage("assets\\Images\\OldAgeHome\\image1_3.jpg", 520, 270);
        ImageView img4 = oldAgeHome1.createGalleryImage("assets\\Images\\OldAgeHome\\image1_4.jpg", 270, 270);
        ImageView img5 = oldAgeHome1.createGalleryImage("assets\\Images\\OldAgeHome\\image1_5.jpg", 520, 270);

        HBox galleryBox = new HBox(10, img1, img2, img3, img4, img5);
        galleryBox.setPrefHeight(280);
        galleryBox.setAlignment(Pos.CENTER_LEFT);

        ScrollPane galleryScroll = new ScrollPane(galleryBox);
        galleryScroll.setPrefHeight(280);
        galleryScroll.setFitToHeight(false);
        galleryScroll.setFitToWidth(false);
        galleryScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        galleryScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        galleryScroll.setPannable(false);

        return galleryScroll;
    }
}
