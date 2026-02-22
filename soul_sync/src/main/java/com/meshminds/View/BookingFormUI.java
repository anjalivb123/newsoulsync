package com.meshminds.View;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Background;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.BorderWidths;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class BookingFormUI {
    Scene BookingScene;
    Stage BookingStage;

    public void setBookingScene(Scene bookingScene) {
        BookingScene = bookingScene;
    }

    public void setBookingStage(Stage bookingStage) {
        BookingStage = bookingStage;
    }

    public VBox createUI(Runnable back) {
        // Main container
        VBox mainContainer = new VBox(20);
        mainContainer.setPadding(new Insets(20, 30, 20, 30));
        mainContainer.setStyle("-fx-background-color: #f5f5f5;");

        // Title
        Label title = new Label("Book Your Visit");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        title.setTextFill(Color.rgb(250, 169, 169));

        // Instruction
        Label instruction = new Label("Please fill out the form below to schedule your visit");
        instruction.setFont(Font.font("Arial", 14));

        // Form Grid
        GridPane formGrid = new GridPane();
        formGrid.setVgap(15);
        formGrid.setHgap(10);
        formGrid.setPadding(new Insets(15));

        // Full Name
        Label nameLabel = new Label("Full Name");
        TextField nameField = new TextField();
        nameField.setPromptText("Enter your full name");
        nameField.setPrefWidth(300);

        // Visit Type
        Label typeLabel = new Label("Select Type");
        ComboBox<String> typeCombo = new ComboBox<>();
        typeCombo.getItems().addAll("Personal Visit", "Business Visit", "Group Tour", "Other");
        typeCombo.setPromptText("Choose visit type");
        typeCombo.setPrefWidth(300);
        Label typeLabel1 = new Label("Select Organization");

        ComboBox<String> typeCombo1 = new ComboBox<>();
        typeCombo1.getItems().addAll("Orphanage1", "Old Age 1", "Orphanage2", "Old Age 2");
        typeCombo1.setPromptText("Select Orphanage or Old Age Home");

        // Number of People
        Label peopleLabel = new Label("Total No. of People");
        TextField peopleField = new TextField();
        peopleField.setPromptText("Enter number of people");
        peopleField.setPrefWidth(300);

        // Proof Upload
        Label proofLabel = new Label("Proof Upload");
        Button uploadProofBtn = new Button("Click to upload ID proof");
        uploadProofBtn.setStyle("-fx-background-color: rgba(250, 169, 169, 1);");
        Label proofFileLabel = new Label("Choose File");
        proofFileLabel.setTextFill(Color.GRAY);

        // Date and Time
        Label dateLabel = new Label("Date");
        DatePicker datePicker = new DatePicker();
        datePicker.setPromptText("dd-mm-yyyy");
        Label timeLabel = new Label("Select time");
        ComboBox<String> timeCombo = new ComboBox<>();
        timeCombo.getItems().addAll("09:00 AM", "10:00 AM", "11:00 AM", "12:00 PM",
                "01:00 PM", "02:00 PM", "03:00 PM", "04:00 PM");
        timeCombo.setPromptText("Select time");

        // Buttons
        HBox buttonBox = new HBox(20);
        Button cancelBtn = new Button("Cancel");
        cancelBtn.setBackground(Background.fill(Color.rgb(250, 169, 169)));
        
        Button submitBtn = new Button("Submit Booking");
        submitBtn.setBackground(Background.fill(Color.rgb(250, 169, 169)));
        submitBtn.setStyle("-fx-text-fill: white;");
        buttonBox.getChildren().addAll(cancelBtn, submitBtn);
        cancelBtn.setOnAction((EventHandler<ActionEvent>) new EventHandler<ActionEvent>() {

            @Override
            public void handle(ActionEvent arg0) {
                back.run();
            }

        });

        // Footer note
        Label footerNote = new Label("All fields are required. Your booking will be confirmed within 24 hours.");
        footerNote.setFont(Font.font("Arial", FontWeight.NORMAL, 12));
        footerNote.setTextFill(Color.GRAY);

        // Add elements to grid
        formGrid.add(nameLabel, 0, 0);
        formGrid.add(nameField, 1, 0);
        formGrid.add(typeLabel, 0, 1);
        formGrid.add(typeCombo, 1, 1);
        formGrid.add(typeLabel1, 0, 2);
        formGrid.add(typeCombo1, 1, 2);
        formGrid.add(peopleLabel, 0, 3);
        formGrid.add(peopleField, 1, 3);
        formGrid.add(proofLabel, 0, 4);
        formGrid.add(uploadProofBtn, 1, 4);
        formGrid.add(proofFileLabel, 1, 5);
        formGrid.add(dateLabel, 0, 6);
        formGrid.add(datePicker, 1, 6);
        formGrid.add(timeLabel, 0, 7);
        formGrid.add(timeCombo, 1, 7);

        formGrid.add(buttonBox, 0, 8);
        formGrid.setAlignment(Pos.CENTER);

        mainContainer.getChildren().addAll(title, instruction, formGrid, footerNote);
        mainContainer.setMaxHeight(500);
        mainContainer.setMaxWidth(300);
        mainContainer.setAlignment(Pos.CENTER);

        mainContainer.setBorder(new Border(new BorderStroke(
                Color.HOTPINK,
                BorderStrokeStyle.SOLID,
                new CornerRadii(10),
                new BorderWidths(2))));

        return mainContainer;
    }

}
