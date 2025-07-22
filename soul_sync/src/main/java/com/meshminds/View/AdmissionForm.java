package com.meshminds.View;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
//import javafx.scene.Scene;
import javafx.scene.control.*;
//import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class AdmissionForm {

    Stage admissionForm_Stage;
    Scene admissionForm_Scene;

    public void setAdmissionForm_Stage(Stage admissionForm_Stage) {
        this.admissionForm_Stage = admissionForm_Stage;
    }

    public void setAdmissionForm_Scene(Scene admissionForm_Scene) {
        this.admissionForm_Scene = admissionForm_Scene;
    }

    public ScrollPane getAdmissionFormPane(Runnable back) {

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

        // Fields and Labels
        TextField nameField = createTextField();
        Text name = new Text();

        TextField contactField = createTextField();
        Text candicontact = new Text();

        TextField familynameField = createTextField();
        Text familyname = new Text();

        TextField familycontactField = createTextField();
        Text familycontact = new Text();

        TextField relationField = createTextField();
        Text relation = new Text();

        TextField addressField = createTextField();
        Text address = new Text();

        TextField healthField = createTextField();
        Text health = new Text();

        TextField doctorNumberField = createTextField();
        Text doctornumber = new Text();

        TextField doctorAddressField = createTextField();
        Text doctoraddress = new Text();

        TextField blooField = createTextField();
        Text blood = new Text();

        TextField preferedtimefField = createTextField();
        preferedtimefField.setMaxWidth(400);
        Text timeText = new Text();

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

        VBox vb1 = new VBox(8,
                createLabeledField("Candidate Full Name:", nameField, name),
                createLabeledField("Contact NO. of candidate:", contactField, candicontact),
                createLabeledField("Name of Family member:", familynameField, familyname),
                createLabeledField("Contact NO. of family Member:", familycontactField, familycontact),
                createLabeledField("Relation with candidate:", relationField, relation));

        VBox vb2 = new VBox(8,
                createLabeledField("Address of candidate:", addressField, address),
                createLabeledField("Health Issues:", healthField, health),
                createLabeledField("Preferred Doctor's Number:", doctorNumberField, doctornumber),
                createLabeledField("Preferred Doctor's Address:", doctorAddressField, doctoraddress),
                createLabeledField("Blood group of Candidate:", blooField, blood));

        HBox hb2 = new HBox(100, vb1, vb2);
        hb2.setAlignment(Pos.CENTER);

        Text tx11 = new Text(
                "We will convey you for document verification process\nEnter your preferred time and date:");
        tx11.setFont(new Font(15));

        Button backBtn = new Button("Back");
        backBtn.setMaxWidth(300);
        backBtn.setBackground(Background.fill(Color.rgb(193, 34, 105, 1)));
        backBtn.setTextFill(Color.WHITE);
        backBtn.setFont(new Font(20));
        backBtn.setStyle("-fx-font-weight:bold");
        backBtn.setOnAction(new EventHandler<ActionEvent>() {

            @Override
            public void handle(ActionEvent arg0) {
                back.run();
            }

        });

        HBox buttons_Hb = new HBox(10);
        buttons_Hb.setAlignment(Pos.CENTER);
        buttons_Hb.getChildren().addAll(submitbtn, backBtn);


        VBox vb3 = new VBox(15, consentCheck, guaranteeCheck, tx11, preferedtimefField, timeText, buttons_Hb,
                outputText);
        vb3.setAlignment(Pos.CENTER);

        VBox vb4 = new VBox(30, hb1, hb2, vb3);
        vb4.setAlignment(Pos.TOP_CENTER);
        vb4.setPrefWidth(1920);
        vb4.setStyle("-fx-padding: 30; -fx-background-color: #f0f0f0;");

        ScrollPane sp = new ScrollPane(vb4);
        sp.setFitToWidth(true);
        sp.setFitToHeight(true);

        return sp;
    }

    private TextField createTextField() {
        TextField tf = new TextField();
        tf.setMaxWidth(250);
        tf.setStyle("-fx-border-color: black; -fx-border-width: 1;");
        return tf;
    }

    private VBox createLabeledField(String label, TextField field, Text displayText) {
        Text lbl = new Text(label);
        lbl.setFont(new Font(20));
        return new VBox(5, lbl, field, displayText);
    }
}
