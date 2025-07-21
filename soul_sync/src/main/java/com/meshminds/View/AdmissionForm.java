package com.meshminds.View;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class AdmissionForm extends Application {

    @Override
    public void start(Stage arg0) throws Exception {
        Text tx = new Text("Admission Form");
        tx.setFont(new Font(40));
        tx.setStyle("-fx-font-weight:bold");

        Image img2 = new Image("assets\\logo.png");
        ImageView iv2 = new ImageView(img2);
        iv2.setFitHeight(100);
        iv2.setFitWidth(150);

        HBox hb1 = new HBox(15, iv2, tx);
        hb1.setAlignment(Pos.CENTER);
        hb1.setTranslateY(20);

        Text tx1 = new Text("Candidate Full Name:");
        tx1.setFont(new Font(20));
        TextField nameField = new TextField();
        nameField.setStyle("-fx-border-color: black; -fx-border-width: 1;");
        nameField.setMaxWidth(250);
        Text name = new Text();

        Text tx2 = new Text("Contact NO.of candidate:");
        TextField contactField = new TextField();
        tx2.setFont(new Font(20));
        contactField.setStyle("-fx-border-color: black; -fx-border-width: 1;");
        contactField.setMaxWidth(250);
        Text candicontact = new Text();

        Text tx3 = new Text("Name of Family member:");
        tx3.setFont(new Font(20));
        TextField familynameField = new TextField();
        familynameField.setStyle("-fx-border-color: black; -fx-border-width: 1;");
        familynameField.setMaxWidth(250);
        Text familyname = new Text();

        Text tx4 = new Text("Contact NO.of family Member:");
        tx4.setFont(new Font(20));
        TextField familycontactField = new TextField();
        familycontactField.setStyle("-fx-border-color: black; -fx-border-width: 1;");
        familycontactField.setMaxWidth(250);
        Text familycontact = new Text();

        Text tx5 = new Text("Relation with candidate:");
        tx5.setFont(new Font(20));
        TextField relationField = new TextField();
        relationField.setStyle("-fx-border-color: black; -fx-border-width: 1;");
        relationField.setMaxWidth(250);
        Text relation = new Text();

        Text tx6 = new Text("Address of candidate:");
        tx6.setFont(new Font(20));
        TextField addressField = new TextField();
        addressField.setStyle("-fx-border-color: black; -fx-border-width: 1;");
        addressField.setMaxWidth(250);
        Text address = new Text();

        Text tx7 = new Text("Health Issues:");
        tx7.setFont(new Font(20));
        TextField healthField = new TextField();
        healthField.setStyle("-fx-border-color: black; -fx-border-width: 1;");
        healthField.setMaxWidth(250);
        Text health = new Text();

        Text tx8 = new Text("Preferred Doctor's Number:");
        tx8.setFont(new Font(20));
        TextField doctorNumberField = new TextField();
        doctorNumberField.setStyle("-fx-border-color: black; -fx-border-width: 1;");
        doctorNumberField.setMaxWidth(250);
        Text doctornumber = new Text();

        Text tx9 = new Text("Preferred Doctor's Address:");
        tx9.setFont(new Font(20));
        TextField doctorAddressField = new TextField();
        doctorAddressField.setStyle("-fx-border-color: black; -fx-border-width: 1;");
        doctorAddressField.setMaxWidth(250);
        Text doctoraddress = new Text();

        Text tx10 = new Text("Blood group of Candidate:");
        tx10.setFont(new Font(20));
        TextField blooField = new TextField();
        blooField.setStyle("-fx-border-color: black; -fx-border-width: 1;");
        blooField.setMaxWidth(250);
        Text blood = new Text();

        CheckBox consentCheck = new CheckBox("Candidate has given consent for admission.");
        CheckBox guaranteeCheck = new CheckBox("I guarantee all information is true.");
        consentCheck.setFont(new Font(18));
        guaranteeCheck.setFont(new Font(18));

        Button submitbtn = new Button("Submit");
        submitbtn.setMaxWidth(300);
        submitbtn.setBackground(Background.fill(Color.rgb(193, 34, 105, 1)));
        submitbtn.setTextFill(Color.WHITE);
        submitbtn.setFont(new Font(20));
        submitbtn.setStyle("-fx-font-weight:bold");

        Text outputText = new Text();

        Text tx11 = new Text("We will convey you for document verification process\nEnter your preferred time and date:");
        tx11.setFont(new Font(15));

        TextField preferedtimefField = new TextField();
        preferedtimefField.setMaxWidth(400);
        preferedtimefField.setStyle("-fx-border-color: black; -fx-border-width: 1;");
        Text timeText = new Text();

submitbtn.setOnAction(e -> {
    boolean allFieldsFilled = !nameField.getText().isEmpty() &&
                              !contactField.getText().isEmpty() &&
                              !familynameField.getText().isEmpty() &&
                              !familycontactField.getText().isEmpty() &&
                              !relationField.getText().isEmpty() &&
                              !addressField.getText().isEmpty() &&
                              !healthField.getText().isEmpty() &&
                              !doctorNumberField.getText().isEmpty() &&
                              !doctorAddressField.getText().isEmpty() &&
                              !blooField.getText().isEmpty() &&
                              !preferedtimefField.getText().isEmpty();

    if (!allFieldsFilled) {
        outputText.setText("⚠ Please fill all fields before submitting.");
        outputText.setFill(Color.RED);
        return;
    }

    if (consentCheck.isSelected() && guaranteeCheck.isSelected()) {
        outputText.setText("Thank You...");
        outputText.setFill(Color.GREEN);
        timeText.setText(preferedtimefField.getText());

        name.setText(nameField.getText());
        candicontact.setText(contactField.getText());
        familyname.setText(familynameField.getText());
        familycontact.setText(familycontactField.getText());
        relation.setText(relationField.getText());
        address.setText(addressField.getText());
        health.setText(healthField.getText());
        doctornumber.setText(doctorNumberField.getText());
        doctoraddress.setText(doctorAddressField.getText());
        blood.setText(blooField.getText());
    } else {
        outputText.setText("⚠ Please check both checkboxes to proceed.");
        outputText.setFill(Color.RED);
    }
});

        VBox vb1 = new VBox(8, tx1, nameField, name, tx2, contactField, candicontact, tx3, familynameField, familyname, tx4, familycontactField, familycontact, tx5, relationField, relation);
        VBox vb2 = new VBox(8, tx6, addressField, address, tx7, healthField, health, tx8, doctorNumberField, doctornumber, tx9, doctorAddressField, doctoraddress, tx10, blooField, blood);
        HBox hb2 = new HBox(100, vb1, vb2);
        hb2.setAlignment(Pos.CENTER);

        VBox vb3 = new VBox(15, consentCheck, guaranteeCheck, tx11, preferedtimefField, timeText, submitbtn, outputText);
        vb3.setAlignment(Pos.CENTER);

        VBox vb4 = new VBox(30, hb1, hb2, vb3);
        vb4.setAlignment(Pos.TOP_CENTER);
        vb4.setPrefWidth(1920);
   vb4.setPrefHeight(Region.USE_COMPUTED_SIZE);
  vb4.setStyle("-fx-padding: 30;");
      //  vb4.setTranslateY(50);
      
        vb4.setStyle("-fx-padding: 30; -fx-background-color: #f0f0f0;");
        ScrollPane sp=new ScrollPane(vb4);
        sp.setFitToWidth(true);
sp.setFitToHeight(true);


        Scene sc = new Scene(sp, 1920, 1080);
        arg0.setScene(sc);
        arg0.setTitle("Admission Form");
        arg0.show();
    }
}