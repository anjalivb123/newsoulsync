package com.meshminds.View;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class OrphanInfo1 {

    HomePage homePage = new HomePage();

    Scene orInfoScene;
    Stage orInfoStage;

    public void setOrphanInfoScene(Scene orInfoScene ){
        this.orInfoScene = orInfoScene;
    }
    
    public void setOrphanInfoStage(Stage orInfoStage ){
        this.orInfoStage = orInfoStage;
    }


   public ScrollPane createOrphan1(Runnable back) {  
    
        HBox navBar = homePage.createNavbar();
       
        //details
        Image img = new Image("Assets\\Images\\orphan_1.jpg");
        ImageView imgIv = new ImageView(img);
        imgIv.setFitHeight(374);
        imgIv.setFitWidth(600);
        imgIv.setPreserveRatio(false);
        Rectangle clip = new Rectangle();
        clip.setWidth(600);
        clip.setHeight(374);
        clip.setArcWidth(40);  
        clip.setArcHeight(40);
        imgIv.setClip(clip);

        Text name = new Text(" Shishu Mandir");
        name.setFont(Font.font("Candara", FontWeight.BOLD, 20));
        
    
        Text count = new Text("Count - 100");
        count.setFont(Font.font("Candara", FontWeight.BOLD, 20));

        Text estYear = new Text("Established Year - 2015");
        estYear.setFont(Font.font("Candara", FontWeight.BOLD, 20)); 

        Text founder = new Text("Founder -  Mrs. Anjali Sharma");
        founder.setFont(Font.font("Candara", FontWeight.BOLD, 20)); 

        HBox hb = new HBox(400,name,count);

        Text description1 = new Text("Shishu Mandidr is a non-profit organization dedicated to providing a safe, nurturing, and educational environment for orphaned,");
                                      
        Text description2 = new Text("and abandoned children. Located in Pune, Maharashtra, it currently houses over 100 children between the ages of 3 to 18");
        Text description3 = new Text("The orphanage aims to rebuild lives by giving children access to quality education, healthcare, and a loving community.");  
        //Text description4 = new Text("We welcome seniors aged 60 and above, including those with mobility challenges or medical needs.");

        description1.setFont(Font.font("Candara", 16));
        description2.setFont(Font.font("Candara", 16));
        description3.setFont(Font.font("Candara", 16));
        //description4.setFont(Font.font("Candara", 16));

        VBox desVb = new VBox(10,description1,description2,description3);
        desVb.setMaxWidth(500);

        Text mission = new Text("Our Misssion");
        mission.setFont(Font.font("Candara", FontWeight.BOLD, 20));

        Text mission1 = new Text("At Shishu Mandir, our mission is to create a safe, loving, and empowering environment for every child in need.");
        mission1.setFont(Font.font("Candara", 16));
        Text mission2 = new Text("We believe that every child deserves not just to survive—but to thrive.");
        mission2.setFont(Font.font("Candara", 16));
       

        VBox missionVb = new VBox(10,mission1,mission2);

        Button contactBtn = new Button("Contact Us");
        contactBtn.setPrefHeight(40);
        contactBtn.setPrefWidth(150);
        contactBtn.setStyle("-fx-background-color: rgba(218, 59, 130, 1);" +
                            "-fx-text-fill: white;" +              
                            "-fx-background-radius: 22;" +         
                            "-fx-font-size: 14px;");

        // Button admitBtn = new Button("Admit now");
        // admitBtn.setPrefHeight(40);
        // admitBtn.setPrefWidth(150);
        // admitBtn.setStyle("-fx-background-color: rgba(218, 59, 130, 1);" +
        //                     "-fx-text-fill: white;" +              
        //                     "-fx-background-radius: 22;" +         
        //                     "-fx-font-size: 14px;");

        HBox buttonHb = new HBox(20,contactBtn);
    
        
        VBox detVb = new VBox(20,hb,estYear,founder,desVb,mission,missionVb,buttonHb);
        detVb.setStyle("-fx-background-radius: 23; -fx-background-color: rgb(255, 255, 255);");
        detVb.setPadding(new Insets(20, 20, 20, 20));

        HBox detHb = new HBox(30,imgIv,detVb);
        detHb.setPadding(new Insets(10, 10, 10, 0));


        Text facilityTitle = new Text("Facilities & Care Provided");
        facilityTitle.setStyle("-fx-font-size: 28px; " +
                            "-fx-font-weight: bold;" +
                            "-fx-font-family: 'Candara';" +
                            "-fx-text-alignment: center;");

        HBox facilities = new HBox(50);
        facilities.setPrefHeight(300);
        // facilities.setMaxWidth(300);
        facilities.setAlignment(Pos.CENTER);
        facilities.getChildren().addAll(
                createFacilityBox("🏥", "Medical Care"),
                createFacilityBox("🧑‍🤝‍🧑", "Social Activities"),
                createFacilityBox("🛏", "Comfortable Living"),
                createFacilityBox("💆", "Therapeutic Services"),
                createFacilityBox("🛎", "Daily Assistance"),
                createFacilityBox("⭐", "Nutritious Meals")
        );

       

        //gallery

        Label gallery = new Label("Our Gallery");
        gallery.setStyle("-fx-font-size: 28px; " +
                            "-fx-font-weight: bold;" +
                            "-fx-font-family: 'Candara';" +
                            "-fx-text-alignment: center;");

        Image gallery_img1 = new Image("Assets\\Images\\childrenEvent.jpg");
        ImageView gallery_img1_Iv = new ImageView(gallery_img1);
        gallery_img1_Iv.setFitHeight(250);
        gallery_img1_Iv.setFitWidth(480);
        gallery_img1_Iv.setStyle("-fx-border-radius: 20;");
        gallery_img1_Iv.setPreserveRatio(false);

        // Circle circle = new Circle(100, 100, 100); // centerX, centerY, radius
        // gallery_img1_Iv.setClip(circle);

        Image gallery_img2 = new Image("Assets\\Images\\childrenEvent1.jpg");
        ImageView gallery_img2_Iv = new ImageView(gallery_img2);
        gallery_img2_Iv.setFitHeight(250);
        gallery_img2_Iv.setFitWidth(270);
        gallery_img2_Iv.setPreserveRatio(false);

        Image gallery_img3 = new Image("Assets\\Images\\childrenEvent.jpg");
        ImageView gallery_img3_Iv = new ImageView(gallery_img3);
        gallery_img3_Iv.setFitHeight(250);
        gallery_img3_Iv.setFitWidth(480);
        gallery_img3_Iv.setPreserveRatio(false);

        Image gallery_img4 = new Image("Assets\\Images\\childrenEvent1.jpg");
        ImageView gallery_img4_Iv = new ImageView(gallery_img4);
        gallery_img4_Iv.setFitHeight(250);
        gallery_img4_Iv.setFitWidth(270);
        gallery_img4_Iv.setPreserveRatio(false);

        Image gallery_img5 = new Image("Assets\\Images\\childrenEvent.jpg");
        ImageView gallery_img5_Iv = new ImageView(gallery_img5);
        gallery_img5_Iv.setFitHeight(250);
        gallery_img5_Iv.setFitWidth(480);
        
        gallery_img5_Iv.setPreserveRatio(false);

        HBox gallery_Hb = new HBox(20,gallery_img1_Iv,gallery_img2_Iv,gallery_img3_Iv,gallery_img4_Iv,gallery_img5_Iv);
        gallery_Hb.setMaxHeight(400);
        gallery_Hb.setAlignment(Pos.CENTER_LEFT);
        //gallery_Hb1.setAlignment(Pos.CENTER);
        gallery_Hb.setPadding(new Insets(15));
        gallery_Hb.setStyle("-fx-border-color: rgba(218, 59, 130, 1);");

        ScrollPane gallery_scroll = new ScrollPane(gallery_Hb);
        gallery_scroll.setPrefHeight(280);
        gallery_scroll.setMaxHeight(400);
        gallery_scroll.setMinHeight(280);
        gallery_scroll.setFitToHeight(false); // prevent vertical stretch
        gallery_scroll.setFitToWidth(false);  // allow natural horizontal scroll
        gallery_scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER); // hide scrollbar
        gallery_scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        gallery_scroll.setPannable(false);
            

    ;

        // navigating buttons

        VBox button_nav = new VBox(20);
        button_nav.setAlignment(Pos.CENTER);
        button_nav.setPadding(new Insets(20));
        button_nav.setStyle("-fx-background-color: linear-gradient(to right, #fae5ebff, #ffcaeaff);;");

        Text slogan = new Text("Support Us");
        slogan.setFill(Color.BLACK);
        slogan.setFont(Font.font("Candara", FontWeight.BOLD, 28));

        Text slogan2 = new Text("Be a part of this family");
        slogan2.setFill(Color.BLACK);
        slogan2.setFont(Font.font("Candara", FontWeight.BOLD, 20));

        Button fundBtn = new Button("Donate");
        fundBtn.setPrefHeight(40);
        fundBtn.setPrefWidth(150);
        fundBtn.setStyle("-fx-background-color: rgba(218, 59, 130, 1);"+
                                                   "-fx-text-fill: white;" +       
                                                    "-fx-background-radius: 22;"+
                                                    "-fx-font-size: 14px;");


        Button eventBtn = new Button("Organise Event");
        eventBtn.setPrefHeight(40);
        eventBtn.setPrefWidth(150);
        eventBtn.setStyle("-fx-background-color: rgba(218, 59, 130, 1);"+
                                                   "-fx-text-fill: white;" +       
                                                    "-fx-background-radius: 22;"+
                                                    "-fx-font-size: 14px;");

        // Button adptBtn = new Button("Back");
        // adptBtn.setPrefHeight(40);
        // adptBtn.setPrefWidth(150);
        // adptBtn.setStyle("-fx-background-color: rgba(218, 59, 130, 1);"+
        //                                            "-fx-text-fill: white;" +       
        //                                             "-fx-background-radius: 22;"+
        //                                             "-fx-font-size: 14px;");
        // adptBtn.setOnAction(new EventHandler<ActionEvent>(){
            
        // })                                           


        HBox btns = new HBox(30, fundBtn, eventBtn);
        btns.setAlignment(Pos.CENTER);

        button_nav.getChildren().addAll(slogan, slogan2, btns);

        VBox mvb = new VBox(30,navBar,detHb,facilityTitle,facilities,gallery,gallery_scroll,button_nav);
        mvb.setPadding(new Insets(10, 10, 10, 10));

        ScrollPane scrollPane = new ScrollPane(mvb);
        scrollPane.setFitToWidth(true); 
        scrollPane.setFitToHeight(true);
        scrollPane.setPannable(false);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
       
        return scrollPane;
        
   }

    private VBox createFacilityBox(String icon, String title) {
        Label iconLabel = new Label(icon);
        iconLabel.setFont(Font.font(24));
        Text titleText = new Text(title);
        titleText.setFont(Font.font("Arial", FontWeight.MEDIUM, 14));
        VBox box = new VBox(iconLabel, titleText);
        box.setMaxHeight(300);
        box.setPrefWidth(300);
        box.setPadding(new Insets(20));
        box.setAlignment(Pos.CENTER);
        box.setStyle("-fx-border-color: rgba(218, 59, 130, 1); -fx-background-radius: 20;");
        return box;
    }

}
