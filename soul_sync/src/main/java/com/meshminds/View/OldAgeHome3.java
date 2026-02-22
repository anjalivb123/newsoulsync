package com.meshminds.View;

import com.meshminds.View.OldAgeHome1;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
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

public class OldAgeHome3 {

        Navbar navbar = new Navbar();
        OldAgeHome1 oldAgeHome1 = new OldAgeHome1();

        public ScrollPane getContent() {

                HBox navBar = navbar.createNavbar();

                VBox cardBox = new VBox(10);
                cardBox.getChildren().addAll(
                                oldAgeHome1.createOldAgeHomeCard(
                                                "Antara Senior Living",
                                                "Founded by Tara Singh Vachani in 2011, Antara is a part of the Max Group, known for its commitment\n to healthcare and well-being. Designed to promote active, independent, and dignified aging, Antara\n provides world-class residential facilities, 24/7 medical support, engaging wellness programs.",
                                                "To create vibrant communities that offer seniors a safe, engaging, and fulfilling lifestyle—by combining\n compassionate care, thoughtful living spaces, and holistic wellness—so they can age with\n dignity, independence, and purpose.",
                                                "assets\\Images\\OldAgeHome\\old_age2.jpg"));

                Label facilities = new Label("What we provide?");
                facilities.setStyle(
                                "-fx-font-size: 28px; -fx-font-weight: bold; -fx-font-family: 'Candara'; -fx-text-alignment: center;");

                GridPane facilitiesGp = new GridPane();
                facilitiesGp.setHgap(150);
                facilitiesGp.setVgap(30);
                facilitiesGp.setPadding(new Insets(10));
                facilitiesGp.setAlignment(Pos.CENTER);

                facilitiesGp.add(oldAgeHome1.createFacility("assets\\Images\\OldAgeHome\\security.jpg", "Security"), 0,
                                0);
                facilitiesGp.add(
                                oldAgeHome1.createFacility("assets\\Images\\OldAgeHome\\medical_checkup.jpg",
                                                "Medical Checkup"),
                                1,
                                0);
                facilitiesGp.add(oldAgeHome1.createFacility("assets\\Image\\OldAgeHome\\prayer.jpg",
                                "Spiritual Sessions"), 2, 0);
                facilitiesGp.add(oldAgeHome1.createFacility("assets\\Images\\OldAgeHome\\social.jpg", "Social"),
                                0, 1);
                facilitiesGp.add(
                                oldAgeHome1.createFacility("assets\\Images\\OldAgeHome\\meals_3.jpg", "Meals"), 1, 1);
                facilitiesGp.add(
                                oldAgeHome1.createFacility("assets\\Images\\OldAgeHome\\counselling.jpg",
                                                "Counselling"),
                                2, 1);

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
                                oldAgeHome1.createReviewCard("assets\\Images\\OldAgeHome\\review3_2.jpg",
                                                "Kusum Malhotra",
                                                "Choosing to move into Antara Senior Living was one of\n the best decisions of my life. The environment\n here is serene, the staff is incredibly\n kind, and every small detail is taken care\n of with so much thought."),

                                oldAgeHome1.createReviewCard("assets\\Images\\OldAgeHome\\review3_3.jpg",
                                                "Suresh Mehta",
                                                "After retiring, I was looking for a place where I\n could live peacefully without being a burden on\n my family. Antara Senior Living gave me exactly\n that—and so much more.The facilities are\n top-class, the food is healthy."),

                                oldAgeHome1.createReviewCard("assets\\Images\\OldAgeHome\\review3_4.jpg",
                                                "Gopal Krishnan",
                                                "At this stage of life, peace of mind matters more\n than anything else—and that’s exactly what I’ve\n found at Antara Senior Living. The atmosphere\n here is calm. I enjoy my daily walks in gardens\n and discussions in lounge."));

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

                VBox main = new VBox(20, navBar, cardBox, facilities, facilitiesGp, gallery, galleryScroll, review,
                                review_tag,
                                review_Hb, button_nav);
                main.setPadding(new Insets(10));

                ScrollPane sp = new ScrollPane(main);
                sp.setFitToWidth(true);
                sp.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

                return sp;
        }

        private ScrollPane createGallerySection() {
                ImageView img1 = oldAgeHome1.createGalleryImage("assets\\Images\\OldAgeHome\\image2_1.jpg", 520, 270);
                ImageView img2 = oldAgeHome1.createGalleryImage("assets\\Images\\OldAgeHome\\image2_2.jpg", 270, 270);
                ImageView img3 = oldAgeHome1.createGalleryImage("assets\\Images\\OldAgeHome\\image2_3.jpg", 520, 270);
                ImageView img4 = oldAgeHome1.createGalleryImage("assets\\Images\\OldAgeHome\\image2_4.jpeg", 270, 270);
                ImageView img5 = oldAgeHome1.createGalleryImage("assets\\Images\\OldAgeHome\\image2_5.jpg", 520, 270);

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
