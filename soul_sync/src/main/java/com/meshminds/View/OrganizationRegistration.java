package com.meshminds.View;


import java.util.HashMap;
import java.util.Map;

import com.google.cloud.firestore.Firestore;
import com.google.firebase.cloud.FirestoreClient;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;


public class OrganizationRegistration {
    Scene OrgScene;
    Stage OrgStage;
    Map<String,Object> data=new HashMap<>();
            Firestore db = FirestoreClient.getFirestore();
    

    public void setOrgScene(Scene orgScene) {
        OrgScene = orgScene;
    }


    public void setOrgStage(Stage orgStage) {
        OrgStage = orgStage;
    }


    ScrollPane createScene(Runnable back) {

        Text tx = new Text("Register Organisation");
        tx.setTranslateY(20);

        tx.setFont(new Font(40));
        

        Image ig1 = new Image("assets\\Images\\Homepage\\logo.png");

        ImageView iv1 = new ImageView(ig1);

        iv1.setFitHeight(90);
        iv1.setFitWidth(100);

        HBox hb1 = new HBox(30, iv1, tx);
         hb1.setTranslateX(400);
       
        // hb1.setStyle("-fx-border-color: black; -fx-border-width:
        // 2;-fx-border-radius:10");
        // hb1.setBackground(Background.fill(Color.GAINSBORO));
        hb1.setMaxWidth(600);
        // hb1.setOnMouseClicked(e->{
        // hb1.setBorder();
        // });

        Text tx1 = new Text("select organization Type ");
        tx1.setFont(new Font(20));

        ComboBox orgtype = new ComboBox<String>();
        orgtype.getItems().addAll("User", "Admin", "Old Age Home", "Orphanage");
        orgtype.setValue("User");
        orgtype.setMaxWidth(400);
        // orgtype.setMaxHeight(150);
        orgtype.setStyle("-fx-border-color: black; -fx-border-width: 1.2;");
        // orgtype.getItems().add("Orghanage");
        // orgtype.getItems().add("Old Age Home");
        // Text orgtypText = new Text();

        Text tx2 = new Text("Organization Name");
        tx2.setFont(new Font(20));
        Text tx3 = new Text();
        TextField orgname = new TextField();
        // tx3.setText(orgname.getText());
        orgname.setStyle("-fx-border-color: black; -fx-border-width: 1.2;");
        orgname.setMaxWidth(400);

        Text tx4 = new Text("Enter street,village/city");
        tx4.setFont(new Font(20));
        Text tx5 = new Text();
        TextField cityaddress = new TextField();
        cityaddress.setMaxWidth(400);
        cityaddress.setStyle("-fx-border-color: black; -fx-border-width: 1.2;");
        // tx5.setText(cityaddress.getText());

        Text tx6 = new Text("Enter district");
        tx6.setFont(new Font(20));
        Text tx7 = new Text();
        TextField distaddress = new TextField();
        distaddress.setStyle("-fx-border-color:black; -fx-border-width: 1.2;");
        distaddress.setMaxWidth(400);
        // tx7.setText(distaddress.getText());

        Text tx8 = new Text("Enter state");
        tx8.setFont(new Font(20));
        Text tx9 = new Text();
        TextField stateaddress = new TextField();
        stateaddress.setMaxWidth(400);
        stateaddress.setStyle("-fx-border-color: black; -fx-border-width: 1.2;");
        // tx9.setText(stateaddress.getText());

        Text tx16 = new Text("Founder Name");
        tx16.setFont(new Font(20));
        Text tx17 = new Text();
        TextField ownername = new TextField();
        // tx17.setText(ownername.getText());
        ownername.setStyle("-fx-border-color: black; -fx-border-width: 1.2;");
        ownername.setMaxWidth(400);

        VBox vb1 = new VBox(12, tx2, orgname, tx3, tx4, cityaddress, tx5, tx6, distaddress, tx7, tx8, stateaddress, tx9,
                tx16, ownername, tx17);
        vb1.setTranslateX(100);

        vb1.setPrefWidth(300);

        ComboBox cb2 = new ComboBox<String>();
        Text ownrText = new Text("Select owner type");
        ownrText.setFont(new Font(20));
        cb2.getItems().add("Private Ownership");
        cb2.getItems().add("NGOs and haritable Trusts");
        cb2.getItems().add("Government-run");
        cb2.setMaxWidth(400);
        cb2.setStyle("-fx-border-color: black; -fx-border-width: 1.2;");
        Text ownertype = new Text();

        VBox vb5 = new VBox(12, tx1, orgtype);
        VBox vb6 = new VBox(12, ownrText, cb2);
        VBox vb7 = new VBox(37, vb5, vb6);

        Text tx10 = new Text("Enter Contact/Gamil");
        tx10.setFont(new Font(20));
        Text tx11 = new Text();
        TextField contact = new TextField();
        contact.setStyle("-fx-border-color: black; -fx-border-width: 1.2;");
        contact.setMaxWidth(400);
        // tx11.setText(contact.getText());

        Text tx12 = new Text("Enter Count of Active Admissions");
        tx12.setFont(new Font(20));
        Text tx13 = new Text();
        TextField count = new TextField();
        count.setStyle("-fx-border-color:black; -fx-border-width: 1.2;");
        count.setMaxWidth(400);
        // tx13.setText(count.getText());

        Text tx14 = new Text("Enter Date of Eshtablishment");
        tx14.setFont(new Font(20));

        DatePicker date = new DatePicker();
        date.setMaxWidth(400);
        date.setStyle("-fx-border-color:black; -fx-border-width: 1.2;");
        // String tx15=date.getValue().toString();

        Button bt1 = new Button("Submit Request ");
        bt1.setBackground(Background.fill(Color.rgb(193, 34, 105, 1)));
        bt1.setTextFill(Color.WHITE);
        bt1.setFont(new Font(20));
        bt1.setTranslateX(200);

        
        // Text tx16 new Text("")
        CheckBox ch1 = new CheckBox("Are You registerd on NGO Darpan (NITI Aayog) website");
        ch1.setFont(new Font(20));
        ch1.setAlignment(Pos.CENTER_LEFT);

        TextField webIdfField = new TextField();
        webIdfField.setStyle("-fx-border-color: black;-fx-border-width: 1.2;");
        webIdfField.setMaxHeight(100);
        webIdfField.setPromptText("Enter Registration Number or NGO ID");
        webIdfField.setVisible(false); // hidden by default
        Text webId = new Text();
        // Show/hide input based on checkbox
        ch1.setOnAction(e -> {
            if (ch1.isSelected()) {
                webIdfField.setVisible(true);
                webId.setText(webIdfField.getText());
            } else {
                webIdfField.setVisible(false);
            }
        });
        CheckBox ch2 = new CheckBox("We provide safe & Clean Accommodation");
        ch2.setFont(new Font(17));
        CheckBox ch3 = new CheckBox("Nutritious Food & Clean Kitchen");
        ch3.setFont(new Font(17));
        CheckBox ch4 = new CheckBox("Healthcare & Medical Support");
        ch4.setFont(new Font(17));
        CheckBox ch5 = new CheckBox("Education & Skill Development (for Orphanages)");
        ch5.setFont(new Font(17));
        CheckBox ch6 = new CheckBox("Recreational Facilities");
        ch6.setFont(new Font(17));
        CheckBox ch7 = new CheckBox("Emotional & Social Support");
        ch7.setFont(new Font(17));
        CheckBox ch8 = new CheckBox("Safety & Legal Protection");
        ch8.setFont(new Font(17));
        CheckBox ch9 = new CheckBox("Documentation & Identity");
        ch9.setFont(new Font(17));
        bt1.setOnAction(e -> {
            // orgtypText.setText(orgtype.getValue().toString());
            // tx3.setText(orgname.getText());
            // tx5.setText(cityaddress.getText());
            // tx7.setText(distaddress.getText());
            // tx9.setText(stateaddress.getText());
            // tx17.setText(ownername.getText());
            // ownertype.setText(cb2.getValue().toString());
            // tx11.setText(contact.getText());
            // tx13.setText(count.getText());
            // String tx15 = date.getValue().toString();
            
    
            data.put("name",orgtype.getItems().get(0));
            data.put("webIdfField",webId.getText());
            data.put("Orgname",orgname.getText());
            data.put("City",cityaddress.getText());
            data.put("Count",count.getText());
            db.collection("OrganizationSignUP").document("organization").set(data);


        });

        VBox gap = new VBox(20);

        VBox vb2 = new VBox(2, ch1, webIdfField, webId, ch2, ch3, ch4, ch5, ch6, ch7, ch8, ch9, gap, bt1);
        vb2.setTranslateX(500);
        VBox vb3 = new VBox(12, tx10, contact, tx11, tx12, count, tx13, tx14, date);
        VBox vb8 = new VBox(40, vb7, vb3);
        vb8.setTranslateX(150);
        HBox hb2 = new HBox(150, vb1, vb8);

        hb2.setTranslateX(290);

        VBox vb4 = new VBox(30, hb1, hb2, vb2);

        vb4.setAlignment(Pos.CENTER);

        ScrollPane scrollPane = new ScrollPane(vb4);
        // scrollPane.setBackground(Background.fill(Color.rgb(219, 156, 246)));

        

        return scrollPane;
    }
    
}
