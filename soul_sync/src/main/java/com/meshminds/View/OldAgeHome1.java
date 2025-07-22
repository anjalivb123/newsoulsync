package com.meshminds.View;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.stage.Stage;

public class OldAgeHome1 {

    HomePage homePage = new HomePage();
    FundRaise fundRaise = new FundRaise();
    Events event = new Events();

    Stage oldAgeHome1_Stage;
    Scene oldAgeHome1_Scene, admissionForm_Scene, fundraisescene, EventScene;

    public void setOldAgeHome1_Stage(Stage oldAgeHome1_Stage) {
        this.oldAgeHome1_Stage = oldAgeHome1_Stage;
    }

    public void setOldAgeHome1_Scene(Scene oldAgeHome1_Scene) {
        this.oldAgeHome1_Scene = oldAgeHome1_Scene;
    }

    public void setAdmissionForm_Scene(Scene admissionForm_Scene) {
        this.admissionForm_Scene = admissionForm_Scene;
    }

    public ScrollPane getOldAgeHome1Page(Runnable back) {

        HBox navBar = homePage.createNavbar();
        VBox cardBox = new VBox(10);

        cardBox.getChildren().addAll(
                createOldAgeHomeCard("Shanti Niketan",
                        "Shanti Niketan was founded by Dr. Anjali Rao with the vision of creating a safe haven for elderly individuals in need of care,\ncommunity, and compassion.Our philosophy centers around providing physical, emotional, and spiritual care to our residents in a nurturing environment.",
                        "At Shanti Niketan, our mission is that we are committed to enriching the lives of our residents.With compassion at our core,\nwe strive to create a community where seniors can age with dignity, maintain their independence, and experience joy in\nevery moment.",
                        "assets\\images\\OldAgeHome1\\old_age1.jpg"));

        Label facilities = new Label("What we provide?");
        facilities.setStyle(
                "-fx-font-size: 28px; -fx-font-weight: bold; -fx-font-family: 'Candara'; -fx-text-alignment: center;");

        GridPane facilitiesGp = new GridPane();
        facilitiesGp.setHgap(150);
        facilitiesGp.setVgap(30);
        facilitiesGp.setPadding(new Insets(10));
        facilitiesGp.setAlignment(Pos.CENTER);

        facilitiesGp.add(createFacility("assets\\images\\OldAgeHome1\\care.png", "24/7 Care"), 0, 0);
        facilitiesGp.add(createFacility("assets\\images\\OldAgeHome1\\celebration.jpg", "Celebrations"), 1, 0);
        facilitiesGp.add(createFacility("assets\\images\\OldAgeHome1\\meals.jpg", "Meal Services"), 2, 0);
        facilitiesGp.add(createFacility("assets\\images\\OldAgeHome1\\doctor_visit.jpg", "Doctor Visits"), 0, 1);
        facilitiesGp.add(createFacility("assets\\images\\OldAgeHome1\\emergecy_care.jpeg", "Emergency Care"), 1, 1);
        facilitiesGp.add(createFacility("assets\\images\\OldAgeHome1\\family_meet.png", "Family Engagement"), 2, 1);

        Label gallery = new Label("Our Gallery");
        gallery.setStyle(
                "-fx-font-size: 28px; -fx-font-weight: bold; -fx-font-family: 'Candara'; -fx-text-alignment: center;");

        ScrollPane galleryScroll = createGallerySection();

        Text review = new Text("Our Testimonials");
        review.setStyle(
                "-fx-font-size: 28px; -fx-font-weight: bold; -fx-font-family: 'Candara'; -fx-text-alignment: center;");

        Text review_tag = new Text("Heartfelt reflections from our extended family");
        review_tag.setStyle("-fx-font-size: 18px; -fx-font-family: 'Candara'; -fx-text-alignment: center;");

        HBox review_Hb = new HBox(25);
        review_Hb.setAlignment(Pos.CENTER);
        review_Hb.getChildren().addAll(
                createReviewCard("assets\\images\\OldAgeHome1\\woman1.jpg", "Jyoti Kotwani",
                        "When I first arrived at Shanti Niketan, I\n was unsure of what to expect.But in no\n time, it began to feel like home.The staff are not just caretakers-they\n are like family. For anyone who thinks\n that life after 70 is dull, I want to say—come to Shanti Niketan."),
                createReviewCard("assets\\images\\OldAgeHome1\\review_2.jpg", "Ram Narayan",
                        "I’ve been living at Shanti Niketan for the\n past two years. To be honest, when I first came here, I was a little unsure.The\n moment I stepped in, I was welcomed\n with warmth and care. Care here is not\n just professional—it’s personal. They remember how I like my tea as well."),
                createReviewCard("assets\\images\\OldAgeHome1\\review_3.jpeg", "Sushila Devi",
                        "After my husband passed away and my\n children moved abroad, I used to feel very lonely. But ever since I came to\n Shanti Niketan, that emptiness in my life has slowly faded. The atmosphere here is peaceful, the people are kind, and there is always someone to talk to."));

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
        fundBtn.setStyle("-fx-background-color: rgba(193, 34, 105, 1); -fx-text-fill: white; -fx-background-radius: 22; -fx-font-size: 14px;");
        //button call
        fundBtn.setOnAction(event -> {
            initFundRaise();
            oldAgeHome1_Stage.setScene(fundraisescene);
        });

        eventBtn.setPrefHeight(40);
        eventBtn.setPrefWidth(150);
        eventBtn.setStyle("-fx-background-color: rgba(193, 34, 105, 1); -fx-text-fill: white; -fx-background-radius: 22; -fx-font-size: 14px;");
        // button call
        eventBtn.setOnAction(event -> {
            initEvents();
            oldAgeHome1_Stage.setScene(EventScene);
        });

        HBox btns = new HBox(30, fundBtn, eventBtn);
        btns.setAlignment(Pos.CENTER);

        button_nav.getChildren().addAll(slogan, slogan2, btns);

        VBox main = new VBox(20, navBar, cardBox, facilities, facilitiesGp, gallery, galleryScroll, review, review_tag,
                review_Hb, button_nav);
        main.setPadding(new Insets(10));

        ScrollPane sp = new ScrollPane(main);
        sp.setFitToWidth(true);
        sp.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        sp.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        sp.setStyle("-fx-background-color: transparent;");

        return sp;
    }

    VBox createFacility(String imagePath, String title) {
        ImageView imageView = new ImageView(new Image(imagePath));
        imageView.setFitHeight(150);
        imageView.setFitWidth(250);
        imageView.setPreserveRatio(false);

        Text label = new Text(title);
        label.setFont(Font.font("Candara", FontWeight.BOLD, 20));

        VBox box = new VBox(15, imageView, label);
        box.setPadding(new Insets(13));
        box.setPrefHeight(200);
        box.setMaxWidth(250);
        box.setStyle("-fx-border-color: lightgray; -fx-border-width: 1px;");
        return box;
    }

    HBox createOldAgeHomeCard(String name, String info, String mission, String imagePath) {
        ImageView imageView = createRoundedImage(imagePath);

        HBox img_info_Hb = new HBox(30);
        img_info_Hb.setPadding(new Insets(10, 10, 10, 0));

        VBox details_Vb = new VBox(20);
        details_Vb.setStyle("-fx-background-radius: 23; -fx-background-color: rgb(255, 255, 255);");
        details_Vb.setPadding(new Insets(20));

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

        HBox buttons_Hb = new HBox(20);
        buttons_Hb.setAlignment(Pos.CENTER_LEFT);

        // Button contactBtn = new Button("Contact Us");
        // contactBtn.setPrefHeight(40);
        // contactBtn.setPrefWidth(150);
        // contactBtn.setStyle("-fx-background-color: rgba(193, 34, 105, 1);
        // -fx-text-fill: white; -fx-background-radius: 22; -fx-font-size: 14px;");

        Button admitBtn = new Button("Admit Now");
        admitBtn.setPrefHeight(40);
        admitBtn.setPrefWidth(150);
        admitBtn.setStyle("-fx-background-color: rgba(193, 34, 105, 1); -fx-text-fill: white; -fx-background-radius: 22; -fx-font-size: 14px;");
        admitBtn.setOnAction(e -> {

            initAdmitForm();
            oldAgeHome1_Stage.setScene(admissionForm_Scene);

        });

        buttons_Hb.getChildren().addAll(admitBtn);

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
        galleryScroll.setFitToHeight(false);
        galleryScroll.setFitToWidth(false);
        galleryScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        galleryScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        galleryScroll.setPannable(false);

        return galleryScroll;
    }

    VBox createReviewCard(String imagePath, String name, String messageLines) {
        Image image = new Image(imagePath);
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(100);
        imageView.setFitHeight(100);
        imageView.setPreserveRatio(false);
        imageView.setClip(new Circle(50, 50, 50));

        HBox imageBox = new HBox(imageView);
        imageBox.setAlignment(Pos.CENTER);

        Text nameText = new Text(name);
        nameText.setStyle(
                "-fx-font-size: 18px; -fx-font-weight: bold; -fx-font-family: 'Candara'; -fx-text-alignment: center;");
        HBox nameBox = new HBox(nameText);
        nameBox.setAlignment(Pos.CENTER);

        Text msgText = new Text(messageLines);
        msgText.setFont(Font.font("Candara", 16));
        TextFlow msgFlow = new TextFlow(msgText);
        msgFlow.setLineSpacing(5);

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

        Rectangle clip = new Rectangle(600, 374);
        clip.setArcWidth(40);
        clip.setArcHeight(40);
        imageView.setClip(clip);

        return imageView;
    }

    ImageView createGalleryImage(String path, double width, double height) {
        Image img = new Image(path);
        ImageView imgIv = new ImageView(img);
        imgIv.setFitWidth(width);
        imgIv.setFitHeight(height);
        imgIv.setPreserveRatio(false);
        return imgIv;
    }

    private void initAdmitForm() {
        AdmissionForm admitFormObj = new AdmissionForm();
        admitFormObj.setAdmissionForm_Stage(oldAgeHome1_Stage);
        admissionForm_Scene = new Scene(admitFormObj.getAdmissionFormPane(this::handleBackButton), 1000, 800);
        admitFormObj.setAdmissionForm_Scene(admissionForm_Scene);
    }

    private void handleBackButton() {
        oldAgeHome1_Stage.setScene(oldAgeHome1_Scene);
    }

    public void initFundRaise(){
        fundRaise.setFundraisestage(oldAgeHome1_Stage);
        fundraisescene = new Scene(fundRaise.createscene(this::handleBackButton), 1000, 800);
        fundRaise.setFundraisescene(fundraisescene);
    }

    public void initEvents(){
        event.setEventstage(oldAgeHome1_Stage);
        event.EventScene = new Scene(event.createScene(this::handleBackButton), 1000, 800);
        event.setEventScene(EventScene);
    }
}
