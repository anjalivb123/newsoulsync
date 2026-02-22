package com.meshminds.View;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;

import com.meshminds.Configuration.Initialization;
import com.meshminds.Controller.Dataservice;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets; // Import Insets for padding
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight; // Import FontWeight
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class AdmissionForm {
    Scene admissionForm_Scene;
    Stage admissionForm_Stage;

    public void setAdmissionForm_Scene(Scene admissionForm_Scene) {
        this.admissionForm_Scene = admissionForm_Scene;
    }

    public void setAdmissionForm_Stage(Stage admissionForm_Stage) {
        this.admissionForm_Stage = admissionForm_Stage;
    }

    public ScrollPane createscene(Runnable back) {
        System.out.println("AdmissionForm: createscene started.");

        // Main container VBox with light grey background
        VBox rootVBox = new VBox(20); // Spacing between sections
        rootVBox.setAlignment(Pos.TOP_CENTER);
        rootVBox.setPadding(new Insets(30)); // Padding around the entire form
        rootVBox.setStyle("-fx-background-color: #f0f0f0;"); // Light grey background

        System.out.println("AdmissionForm: rootVBox created.");

        // Header section (Logo and Title)
        Text titleText = new Text("Admission Form");
        titleText.setFont(Font.font("Arial", FontWeight.BOLD, 40)); // Increased font size and bold
        titleText.setFill(Color.web("#333333")); // Darker text color

        // Using a placeholder for the logo, as the original path might not be accessible
        // Changed image path to use forward slashes for better cross-platform compatibility
        Image logoImage = new Image("assets/Images/Homepage/logo1.png");
        ImageView logoImageView = new ImageView(logoImage);
        logoImageView.setFitHeight(100);
        logoImageView.setFitWidth(150);

        HBox headerBox = new HBox(15, logoImageView, titleText);
        headerBox.setAlignment(Pos.CENTER);
        headerBox.setPadding(new Insets(0, 0, 20, 0)); // Padding below header

        System.out.println("AdmissionForm: headerBox created.");

        // GridPane for input fields (two columns)
        GridPane inputGrid = new GridPane();
        inputGrid.setHgap(80); // Horizontal gap between columns
        inputGrid.setVgap(10); // Vertical gap between rows (reduced for tighter packing)
        inputGrid.setPadding(new Insets(20, 50, 20, 50)); // Padding inside the grid
        inputGrid.setAlignment(Pos.CENTER);
        inputGrid.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 0);"); // White background with subtle shadow

        // Common style for labels
        String labelStyle = "-fx-font-size: 16px; -fx-font-family: 'Arial'; -fx-fill: #555555;";

        // Common style for text fields
        String textFieldStyle = "-fx-background-color: #e8e8e8; -fx-border-color: #cccccc; -fx-border-width: 1px; -fx-border-radius: 5; -fx-background-radius: 5; -fx-font-size: 14px; -fx-padding: 8px;";

        // Candidate Full Name
        Text tx1 = new Text("Candidate Full Name:");
        tx1.setStyle(labelStyle);
        TextField nameField = new TextField();
        nameField.setPromptText("Enter full name");
        nameField.setStyle(textFieldStyle);
        nameField.setMaxWidth(600); // Set max width for consistency
        inputGrid.add(tx1, 0, 0);
        inputGrid.add(nameField, 0, 1);

        // Contact NO.of candidate
        Text tx2 = new Text("Contact No. of candidate:");
        tx2.setStyle(labelStyle);
        TextField contactField = new TextField();
        contactField.setPromptText("Enter contact number");
        contactField.setStyle(textFieldStyle);
        contactField.setMaxWidth(600);
        inputGrid.add(tx2, 0, 2);
        inputGrid.add(contactField, 0, 3);

        // Name of Family member
        Text tx3 = new Text("Name of Family member:");
        tx3.setStyle(labelStyle);
        TextField familynameField = new TextField();
        familynameField.setPromptText("Enter family member's name");
        familynameField.setStyle(textFieldStyle);
        familynameField.setMaxWidth(600);
        inputGrid.add(tx3, 0, 4);
        inputGrid.add(familynameField, 0, 5);

        // Contact NO.of family Member
        Text tx4 = new Text("Contact No. of family Member:");
        tx4.setStyle(labelStyle);
        TextField familycontactField = new TextField();
        familycontactField.setPromptText("Enter family member's contact");
        familycontactField.setStyle(textFieldStyle);
        familycontactField.setMaxWidth(600);
        inputGrid.add(tx4, 0, 6);
        inputGrid.add(familycontactField, 0, 7);

        // Relation with candidate
        Text tx5 = new Text("Relation with candidate:");
        tx5.setStyle(labelStyle);
        TextField relationField = new TextField();
        relationField.setPromptText("e.g., Son, Daughter");
        relationField.setStyle(textFieldStyle);
        relationField.setMaxWidth(600);
        inputGrid.add(tx5, 0, 8);
        inputGrid.add(relationField, 0, 9);

        // Address of candidate
        Text tx6 = new Text("Address of candidate:");
        tx6.setStyle(labelStyle);
        TextField addressField = new TextField();
        addressField.setPromptText("Enter full address");
        addressField.setStyle(textFieldStyle);
        addressField.setMaxWidth(600);
        inputGrid.add(tx6, 1, 0);
        inputGrid.add(addressField, 1, 1);

        // Health Issues
        Text tx7 = new Text("Health Issues:");
        tx7.setStyle(labelStyle);
        TextField healthField = new TextField();
        healthField.setPromptText("Any health conditions (e.g., Diabetes, BP)");
        healthField.setStyle(textFieldStyle);
        healthField.setMaxWidth(600);
        inputGrid.add(tx7, 1, 2);
        inputGrid.add(healthField, 1, 3);

        // Preferred Doctor's Number
        Text tx8 = new Text("Preferred Doctor's Number:");
        tx8.setStyle(labelStyle);
        TextField doctorNumberField = new TextField();
        doctorNumberField.setPromptText("Enter doctor's contact number");
        doctorNumberField.setStyle(textFieldStyle);
        doctorNumberField.setMaxWidth(600);
        inputGrid.add(tx8, 1, 4);
        inputGrid.add(doctorNumberField, 1, 5);

        // Gender
        Text tx9 = new Text("Gender:");
        tx9.setStyle(labelStyle);
        TextField genderField = new TextField();
        genderField.setPromptText("Male/Female/Other");
        genderField.setStyle(textFieldStyle);
        genderField.setMaxWidth(600);
        inputGrid.add(tx9, 1, 6);
        inputGrid.add(genderField, 1, 7);

        // Blood group of Candidate
        Text tx10 = new Text("Blood group of Candidate:");
        tx10.setStyle(labelStyle);
        TextField bloodField = new TextField();
        bloodField.setPromptText("e.g., A+, O-");
        bloodField.setStyle(textFieldStyle);
        bloodField.setMaxWidth(600);
        inputGrid.add(tx10, 1, 8);
        inputGrid.add(bloodField, 1, 9);

        System.out.println("AdmissionForm: inputGrid fields added.");

        // Preferred time and date for document verification
        Text tx11 = new Text("We will convey you for document verification process\nEnter your preferred time and date:");
        tx11.setFont(Font.font("Arial", 14));
        tx11.setFill(Color.web("#555555"));
        TextField preferredTimeField = new TextField();
        preferredTimeField.setPromptText("e.g., DD/MM/YYYY HH:MM AM/PM");
        preferredTimeField.setStyle(textFieldStyle);
        preferredTimeField.setMaxWidth(400); // Give it a reasonable max width

        System.out.println("AdmissionForm: preferredTimeField created.");

        // Consent and Guarantee Checkboxes
        CheckBox consentCheck = new CheckBox("Candidate has given consent for admission.");
        consentCheck.setFont(Font.font("Arial", 14));
        consentCheck.setTextFill(Color.web("#555555"));

        CheckBox guaranteeCheck = new CheckBox("I guarantee all information is true.");
        guaranteeCheck.setFont(Font.font("Arial", 14));
        guaranteeCheck.setTextFill(Color.web("#555555"));

        System.out.println("AdmissionForm: checkboxes created.");

        // Buttons
        Button submitBtn = new Button("Submit");
        submitBtn.setPrefHeight(40);
        submitBtn.setPrefWidth(180);
        submitBtn.setStyle("-fx-background-color: #4a4a4a; -fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold; -fx-background-radius: 5;"); // Dark grey button
        submitBtn.setCursor(javafx.scene.Cursor.HAND);

        Button backBtn = new Button("Back");
        backBtn.setPrefHeight(40);
        backBtn.setPrefWidth(180);
        backBtn.setStyle("-fx-background-color: #607d8b; -fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold; -fx-background-radius: 5;"); // Slightly lighter grey button
        backBtn.setCursor(javafx.scene.Cursor.HAND);
        backBtn.setOnAction(e -> {
            System.out.println("In back");
            back.run();
        });
        

        HBox buttonBox = new HBox(20, submitBtn, backBtn);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(20, 0, 0, 0));

        Text outputText = new Text(); // For displaying validation messages
        outputText.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        outputText.setFill(Color.RED);
        VBox outputBox = new VBox(outputText);
        outputBox.setAlignment(Pos.CENTER);
        outputBox.setPadding(new Insets(10, 0, 0, 0));

        System.out.println("AdmissionForm: buttons and outputBox created.");

        // Event Handlers
        submitBtn.setOnAction(e -> {
            boolean allFieldsFilled = !nameField.getText().isEmpty() &&
                    !contactField.getText().isEmpty() &&
                    !familynameField.getText().isEmpty() &&
                    !familycontactField.getText().isEmpty() &&
                    !relationField.getText().isEmpty() &&
                    !addressField.getText().isEmpty() &&
                    !healthField.getText().isEmpty() &&
                    !doctorNumberField.getText().isEmpty() &&
                    !genderField.getText().isEmpty() &&
                    !bloodField.getText().isEmpty() &&
                    !preferredTimeField.getText().isEmpty();

            if (!allFieldsFilled) {
                outputText.setText("⚠ Please fill all fields before submitting.");
                outputText.setFill(Color.RED);
                return;
            }

            if (consentCheck.isSelected() && guaranteeCheck.isSelected()) {
                Dataservice ds = new Dataservice();
                Map<String, Object> Admissiondata = new HashMap<>();
                Admissiondata.put("Candidate Name", nameField.getText());
                Admissiondata.put("Contact No", contactField.getText());
                Admissiondata.put("Guardian/Family", familynameField.getText());
                Admissiondata.put("Guardian Contact", familycontactField.getText());
                Admissiondata.put("Relation", relationField.getText());
                Admissiondata.put("Address", addressField.getText());
                Admissiondata.put("Health Issue", healthField.getText());
                Admissiondata.put("Doctor Contact", doctorNumberField.getText());
                Admissiondata.put("Gender", genderField.getText());
                Admissiondata.put("Blood Group", bloodField.getText());
                Admissiondata.put("Preferred Time", preferredTimeField.getText());

                try {
                    ds.addmission("Admission", nameField, Admissiondata); // Assuming nameField is used as document ID
                    Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Submission Successful");
                    alert.setHeaderText(null);
                    alert.setContentText("We will convey you for document verification process.\nThank You!");
                    alert.showAndWait();
                    outputText.setText("");                                         // Clear message on success
                } catch (InterruptedException | ExecutionException ex) {
                    ex.printStackTrace();
                    outputText.setText("Error submitting form: " + ex.getMessage());
                    outputText.setFill(Color.RED);
                }
            } else {
                outputText.setText("⚠ Please check both checkboxes to proceed.");
                outputText.setFill(Color.RED);
            }
        });

        // backBtn.setOnAction(new EventHandler<ActionEvent>() {
            
        //     @Override
        //     public void handle(ActionEvent arg0) {
        //     System.out.println("Buttonclicked");
        //         back.run();
        //     }
        // });

        // Assemble the main VBox
        rootVBox.getChildren().addAll(
                headerBox,
                inputGrid,
                tx11, // Directly add the preferred time label
                preferredTimeField, // Directly add the preferred time field
                consentCheck, // Directly add the consent checkbox
                guaranteeCheck, // Directly add the guarantee checkbox
                buttonBox,
                outputBox
        );

        System.out.println("AdmissionForm: all components added to rootVBox.");

        ScrollPane sp = new ScrollPane(rootVBox);
        sp.setFitToWidth(true);
        sp.setFitToHeight(true); // Allow scroll pane to fit height
        sp.setStyle("-fx-background-color: transparent;"); // Make scrollpane background transparent

        System.out.println("AdmissionForm: createscene finished.");
        return sp;
    }
}