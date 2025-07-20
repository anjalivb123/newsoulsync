package com.meshminds.View;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
//import javafx.scene.layout.Priority;
//import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
//import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.stage.Stage;

public class OldAgeHome1 extends Application{

    @Override
    public void start(Stage primaryStage) throws Exception {

        VBox cardBox = new VBox(10);

        cardBox.getChildren().addAll(

            createOldAgeHomeCard("Shanti Niketan",
            "Shanti Niketan was founded by Dr. Anjali Rao with the vision of creating a safe haven for elderly individuals in need of care,\ncommunity, and compassion.Our philosophy centers around providing physical, emotional, and spiritual care to our residents in a nurturing environment.",
            "At Shanti Niketan, our mission is that we are committed to enriching the lives of our residents.With compassion at our core,\nwe strive to create a community where seniors can age with dignity, maintain their independence, and experience joy in\nevery moment.",
            "assets\\images\\OldAgeHome1\\old_age1.jpg"                  
            )
        );

        Label facilities = new Label("What we provide?");
        facilities.setStyle("-fx-font-size: 28px; " +
                            "-fx-font-weight: bold;" +
                            "-fx-font-family: 'Candara';" +
                            "-fx-text-alignment: center;");

        Image facility_img1 = new Image("assets\\images\\OldAgeHome1\\care.png");              //care image
        ImageView facility_img1_Iv = new ImageView(facility_img1);
        facility_img1_Iv.setFitHeight(150);
        facility_img1_Iv.setFitWidth(250);
        facility_img1_Iv.setPreserveRatio(false);
        //img_1.getChildren().addAll(logo);

        Text facility_des1 = new Text("24/7 Care");
        facility_des1.setFont(Font.font("Candara",FontWeight.BOLD, 20));
    
        VBox facility_1 = new VBox(15,facility_img1_Iv,facility_des1);
        facility_1.setPadding(new Insets(13,13,13,13));
        facility_1.setPrefHeight(200);
        facility_1.setMaxWidth(250);
        facility_1.setStyle("-fx-border-color: lightgray; -fx-border-width: 1px;");

        Image facility_img2 = new Image("assets\\images\\OldAgeHome1\\celebration.jpg");              //clebration image
        ImageView facility_img2_Iv = new ImageView(facility_img2);
        facility_img2_Iv.setFitHeight(150);
        facility_img2_Iv.setFitWidth(250);
        facility_img2_Iv.setPreserveRatio(false);
        //img_1.getChildren().addAll(logo);

        Text facility_des2 = new Text("Celebrations");
        facility_des2.setFont(Font.font("Candara",FontWeight.BOLD, 20));
    
        VBox facility_2 = new VBox(15,facility_img2_Iv,facility_des2);
        facility_2.setPadding(new Insets(13,13,13,13));
        facility_2.setPrefHeight(200);
        facility_2.setMaxWidth(250);
        facility_2.setStyle("-fx-border-color: lightgray; -fx-border-width: 1px;");
        
        Image facility_img3 = new Image("assets\\images\\OldAgeHome1\\meals.jpg");              //meals image
        ImageView facility_img3_Iv = new ImageView(facility_img3);
        facility_img3_Iv.setFitHeight(150);
        facility_img3_Iv.setFitWidth(250);
        facility_img3_Iv.setPreserveRatio(false);
        //img_1.getChildren().addAll(logo);

        Text facility_des3 = new Text("Meal Services");
        facility_des3.setFont(Font.font("Candara",FontWeight.BOLD, 20));
    
        VBox facility_3 = new VBox(15,facility_img3_Iv,facility_des3);
        facility_3.setPadding(new Insets(13,13,13,13));
        facility_3.setPrefHeight(200);
        facility_3.setMaxWidth(250);
        facility_3.setStyle("-fx-border-color: lightgray; -fx-border-width: 1px;");

        Image facility_img4 = new Image("assets\\images\\OldAgeHome1\\doctor_visit.jpg");              //doctor visit image
        ImageView facility_img4_Iv = new ImageView(facility_img4);
        facility_img4_Iv.setFitHeight(150);
        facility_img4_Iv.setFitWidth(250);
        facility_img4_Iv.setPreserveRatio(false);
        //img_1.getChildren().addAll(logo);

        Text facility_des4 = new Text("Doctor Visits");
        facility_des4.setFont(Font.font("Candara",FontWeight.BOLD, 20));
    
        VBox facility_4 = new VBox(15,facility_img4_Iv,facility_des4);
        facility_4.setPadding(new Insets(13,13,13,13));
        facility_4.setPrefHeight(200);
        facility_4.setMaxWidth(250);
        facility_4.setStyle("-fx-border-color: lightgray; -fx-border-width: 1px;");

        Image facility_img5 = new Image("assets\\images\\OldAgeHome1\\emergecy_care.jpeg");              //emergency care image
        ImageView facility_img5_Iv = new ImageView(facility_img5);
        facility_img5_Iv.setFitHeight(150);
        facility_img5_Iv.setFitWidth(250);
        facility_img5_Iv.setPreserveRatio(false);
        //img_1.getChildren().addAll(logo);

        Text facility_des5 = new Text("Emergency Care");
        facility_des5.setFont(Font.font("Candara",FontWeight.BOLD, 20));
    
        VBox facility_5 = new VBox(15,facility_img5_Iv,facility_des5);
        facility_5.setPadding(new Insets(13,13,13,13));
        facility_5.setPrefHeight(200);
        facility_5.setMaxWidth(250);
        facility_5.setStyle("-fx-border-color: lightgray; -fx-border-width: 1px;");

        Image facility_img6 = new Image("assets\\images\\OldAgeHome1\\family_meet.png");              //family meet image
        ImageView facility_img6_Iv = new ImageView(facility_img6);
        facility_img6_Iv.setFitHeight(150);
        facility_img6_Iv.setFitWidth(250);
        facility_img6_Iv.setPreserveRatio(false);
        //img_1.getChildren().addAll(logo);

        Text facility_des6 = new Text("Family Engagement");
        facility_des6.setFont(Font.font("Candara",FontWeight.BOLD, 20));
    
        VBox facility_6 = new VBox(15,facility_img6_Iv,facility_des6);
        facility_6.setPadding(new Insets(13,13,13,13));
        facility_6.setPrefHeight(200);
        facility_6.setMaxWidth(250);
        facility_6.setStyle("-fx-border-color: lightgray; -fx-border-width: 1px;");

        GridPane facilitiesGp = new GridPane();
        facilitiesGp.setHgap(150); 
        facilitiesGp.setVgap(30); 
        facilitiesGp.setPadding(new Insets(10));
        facilitiesGp.setAlignment(Pos.CENTER);

        facilitiesGp.add(facility_1, 0, 0);
        facilitiesGp.add(facility_2, 1, 0);
        facilitiesGp.add(facility_3, 2, 0);
        facilitiesGp.add(facility_4, 0, 1);
        facilitiesGp.add(facility_5, 1, 1);
        facilitiesGp.add(facility_6, 2, 1);

        //gallery

        Label gallery = new Label("Our Gallery");
        gallery.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-font-family: 'Candara'; -fx-text-alignment: center;");

        ScrollPane galleryScroll = createGallerySection();

        Text review = new Text("Our Testimonials");
        review.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-font-family: 'Candara'; -fx-text-alignment: center;");
        
        Text review_tag = new Text("Heartfelt reflections from our extended family");
        review_tag.setStyle("-fx-font-size: 18px; -fx-font-family: 'Candara'; -fx-text-alignment: center;");

        //reviews

        HBox review_Hb = new HBox(25);
        review_Hb.setAlignment(Pos.CENTER);
        review_Hb.getChildren().addAll(

            createReviewCard("assets\\images\\woman1.jpg", "Jyoti Kotwani",
            "When I first arrived at Shanti Niketan, I was\n unsure of what to expect.But in no time, it\n began to feel like home.The staff are not just\n caretakers-they are like family."
            ),

            createReviewCard("assets\\images\\OldAgeHome1\\review_2.jpg", "Jyoti Kotwani",
            "When I first arrived at Shanti Niketan, I was\n unsure of what to expect.But in no time, it\n began to feel like home.The staff are not just\n caretakers-they are like family."
            ),

            createReviewCard("assets\\images\\OldAgeHome1\\review_3.jpeg", "Jyoti Kotwani",
            "When I first arrived at Shanti Niketan, I was\n unsure of what to expect.But in no time, it\n began to feel like home.The staff are not just\n caretakers-they are like family."
            )
            
        );

        // navigating buttons

        VBox button_nav = new VBox(20);
        button_nav.setAlignment(Pos.CENTER);
        button_nav.setPadding(new Insets(20));
        button_nav.setStyle("-fx-background-color: linear-gradient(to right, #71ebefff, #04145aff);;");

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
        fundBtn.setStyle("-fx-background-color: rgba(193, 34, 105, 1); -fx-text-fill: white; -fx-background-radius: 22; -fx-font-size: 14px;");


        eventBtn.setPrefHeight(40);
        eventBtn.setPrefWidth(150);
        eventBtn.setStyle("-fx-background-color: rgba(193, 34, 105, 1); -fx-text-fill: white; -fx-background-radius: 22; -fx-font-size: 14px;");


        HBox btns = new HBox(30, fundBtn, eventBtn);
        btns.setAlignment(Pos.CENTER);

        button_nav.getChildren().addAll(slogan, slogan2, btns);

        VBox main = new VBox(20, cardBox, facilities, facilitiesGp, gallery, galleryScroll, review, review_tag, review_Hb, button_nav);
        main.setPadding(new Insets(10));

        ScrollPane sp = new ScrollPane(main);
        sp.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        sp.setFitToWidth(true);

        Scene scene = new Scene(sp, 1000, 800);
        primaryStage.setTitle("Old Age Home Page");
        primaryStage.setScene(scene);
        primaryStage.show();

}
    
private HBox createOldAgeHomeCard(String name, String info, String mission, String imagePath) {

        ImageView imageView = createRoundedImage(imagePath);

        HBox img_info_Hb = new HBox(30);
        img_info_Hb.setPadding(new Insets(10, 10, 10, 0));
        //card.setStyle("-fx-background-color: rgb(255,255,255); -fx-border-color: lightgray; -fx-border-radius: 20; -fx-background-radius: 20;");
        //card.setAlignment(Pos.CENTER_LEFT);

         VBox detVb = new VBox(20);
         detVb.setStyle("-fx-background-radius: 23; -fx-background-color: rgb(255, 255, 255);");
         detVb.setPadding(new Insets(20, 20, 20, 20));

        //VBox detailsBox = new VBox(10);

        HBox hb_1 = new HBox(630);

        Text nameText = new Text(name);
        nameText.setFont(Font.font("Candara", FontWeight.BOLD, 20));

        Text countText = new Text("Count : ");
        countText.setFont(Font.font("Candara", FontWeight.BOLD, 20));

        hb_1.getChildren().addAll(nameText, countText);

        Text estYear = new Text("Established Year - 2016");
        estYear.setFont(Font.font("Candara", FontWeight.BOLD, 20));

        Text infoText = new Text(info);
        infoText.setFont(Font.font("Candara", 16));
        TextFlow infoFlow = new TextFlow(infoText);
        infoFlow.setLineSpacing(5);

        Text mission_heading = new Text("Mission");
        mission_heading.setFont(Font.font("Candara", FontWeight.BOLD, 20));

        Text missionText = new Text(mission);
        missionText.setFont(Font.font("Candara", 16));
        TextFlow missionFlow = new TextFlow(missionText);
        missionFlow.setLineSpacing(5);

        // Buttons HBox

        HBox buttons_Hb = new HBox(20);
        buttons_Hb.setAlignment(Pos.CENTER_LEFT);

        Button contactBtn = new Button("Contact Us");
        contactBtn.setPrefHeight(40);
        contactBtn.setPrefWidth(150);
        contactBtn.setStyle("-fx-background-color: rgba(193, 34, 105, 1); -fx-text-fill: white; -fx-background-radius: 22; -fx-font-size: 14px;");

        Button admitBtn = new Button("Contact Us");
        admitBtn.setPrefHeight(40);
        admitBtn.setPrefWidth(150);
        admitBtn.setStyle("-fx-background-color: rgba(193, 34, 105, 1); -fx-text-fill: white; -fx-background-radius: 22; -fx-font-size: 14px;");

        buttons_Hb.getChildren().addAll(contactBtn, admitBtn);

         VBox details_Vb = new VBox(20);
         details_Vb.setStyle("-fx-background-radius: 23; -fx-background-color: rgb(255, 255, 255);");
         details_Vb.setPadding(new Insets(20, 20, 20, 20));

         details_Vb.getChildren().addAll(hb_1, estYear, infoFlow, mission_heading, missionFlow, buttons_Hb);

           img_info_Hb.getChildren().addAll(imageView, details_Vb);
         return img_info_Hb;
     }

    private ScrollPane createGallerySection() {
    ImageView img1 = createGalleryImage("assets\\images\\OldAgeHome1\\image_1.jpeg", 520, 270);
    ImageView img2 = createGalleryImage("assets\\images\\OldAgeHome1\\image_2.jpg", 270, 270);
    ImageView img3 = createGalleryImage("assets\\images\\OldAgeHome1\\image_3.jpg", 520, 270);
    ImageView img4 = createGalleryImage("assets\\images\\OldAgeHome1\\image_4.jpg", 270, 270);
    ImageView img5 = createGalleryImage("assets\\images\\OldAgeHome1\\image_5.jpeg", 520, 270);

    HBox galleryBox = new HBox(10, img1, img2, img3, img4, img5);
    galleryBox.setPrefHeight(280);
    galleryBox.setAlignment(Pos.CENTER_LEFT);
    galleryBox.setPadding(new Insets(0));

    ScrollPane galleryScroll = new ScrollPane(galleryBox);
    galleryScroll.setPrefHeight(280);
    galleryScroll.setMinHeight(280);
    galleryScroll.setMaxHeight(280);
    galleryScroll.setFitToHeight(false);
    galleryScroll.setFitToWidth(false);
    galleryScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
    galleryScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
    galleryScroll.setPannable(false);

    return galleryScroll;
}

    private VBox createReviewCard(String imagePath, String name, String messageLines) {
    // Profile Image
    Image image = new Image(imagePath);
    ImageView imageView = new ImageView(image);
    imageView.setFitWidth(100);
    imageView.setFitHeight(100);
    imageView.setPreserveRatio(false);
    imageView.setClip(new Circle(50, 50, 50));

    HBox imageBox = new HBox(imageView);
    imageBox.setAlignment(Pos.CENTER);

    // Name
    Text nameText = new Text(name);
    nameText.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-font-family: 'Candara'; -fx-text-alignment: center;");
    HBox nameBox = new HBox(nameText);
    nameBox.setAlignment(Pos.CENTER);

    // Message Lines
    Text msgText = new Text(messageLines);
    msgText.setFont(Font.font("Candara", 16));
    TextFlow msgFlow = new TextFlow(msgText);
    msgFlow.setLineSpacing(5);

    // Card Layout
    VBox card = new VBox(20, imageBox, nameBox, msgFlow);
    card.setPadding(new Insets(10));
    card.setMaxHeight(250);
    card.setMaxWidth(300);
    card.setStyle("-fx-border-color: lightgray; -fx-border-width: 3px; -fx-border-radius: 20;");

    return card;
}


    private ImageView createRoundedImage(String imagePath) {
    Image image = new Image(imagePath);
    ImageView imageView = new ImageView(image);
    imageView.setFitWidth(600);
    imageView.setFitHeight(374);
    imageView.setPreserveRatio(false);

    Rectangle clip = new Rectangle(600,374);
    clip.setArcWidth(40);
    clip.setArcHeight(40);
    imageView.setClip(clip);

    return imageView;
    }

    private ImageView createGalleryImage(String path, double width, double height) {
        Image img = new Image(path);
        ImageView imgIv = new ImageView(img);
        imgIv.setFitWidth(width);
        imgIv.setFitHeight(height);
        imgIv.setPreserveRatio(false);
        return imgIv;
    }


}

