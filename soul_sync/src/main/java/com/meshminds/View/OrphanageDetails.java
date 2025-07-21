//package com.pranjal.Home;

// public class OrphanageDetails {
    
// }


 package com.meshminds.View;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
//import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
//import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class OrphanageDetails extends Application {

    @Override
    public void start(Stage primaryStage) {

        primaryStage.setTitle("Orphanage Profile Setup");
        VBox main = new VBox(20);
        main.setPadding(new Insets(20));
        main.setStyle("-fx-background-color: rgba(250, 242, 242, 1);");

        main.getChildren().addAll(
                createAdditionalDetailsSection(),
                createFacilitiesSection(),
                createGallerySection(),
                //createReviewSection(),
                createEventsSection()
        );

        HBox main_Hb = new HBox(main);
        main_Hb.setAlignment(Pos.TOP_CENTER);

        ScrollPane scrollPane = new ScrollPane(main_Hb);
        scrollPane.setFitToWidth(true);
        scrollPane.setPannable(false);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        Scene scene = new Scene(scrollPane, 800, 800);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private VBox createAdditionalDetailsSection() {
        VBox section = createSectionBox("Additional Organization Details");
        section.setAlignment(Pos.CENTER_LEFT);

        GridPane grid = new GridPane();
        grid.setHgap(20);
        grid.setVgap(15);
        grid.setPadding(new Insets(10));

        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPercentWidth(50);
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setPercentWidth(50);
        grid.getColumnConstraints().addAll(col1, col2);

        VBox estYearBox = new VBox(5);
        Label estYearLabel = new Label("Establishment Year");
        estYearLabel.setStyle("-fx-font-size: 13; -fx-font-weight: bold;");
        TextField estYearField = new TextField();
        estYearField.setPromptText("Enter establishment year");
        estYearField.setPrefHeight(40);
        estYearField.setStyle("-fx-border-radius: 10; -fx-background-radius: 10");
        estYearBox.getChildren().addAll(estYearLabel, estYearField);

        VBox residentCountBox = new VBox(5);
        Label residentCountLabel = new Label("Number of Residents");
        residentCountLabel.setStyle("-fx-font-size: 13; -fx-font-weight: bold;");
        TextField residentCountField = new TextField();
        residentCountField.setPromptText("Number of residents");
        residentCountField.setStyle("-fx-border-radius: 10; -fx-background-radius: 10");
        residentCountField.setPrefHeight(40);

        residentCountBox.getChildren().addAll(residentCountLabel, residentCountField);

        grid.add(estYearBox, 0, 0);
        grid.add(residentCountBox, 1, 0);

        VBox orgDescBox = new VBox(5);
        Label orgDescLabel = new Label("Organization Description");
        orgDescLabel.setStyle("-fx-font-size: 13; -fx-font-weight: bold;");
        TextArea orgDescArea = new TextArea();
        orgDescArea.setPromptText("Describe your organization...");
        orgDescArea.setPrefRowCount(3);
        orgDescArea.setStyle("-fx-border-radius: 10; -fx-background-radius: 10; -fx-border-color: lightgray;");
        orgDescBox.getChildren().addAll(orgDescLabel, orgDescArea);

        grid.add(orgDescBox, 0, 1, 2, 1);

        VBox missionBox = new VBox(5);
        //missionBox.setStyle("-fx-border-radius: 10; -fx-background-radius: 10");
        Label missionLabel = new Label("Organization Mission");
        missionLabel.setStyle("-fx-font-size: 13; -fx-font-weight: bold;");
        TextArea missionArea = new TextArea();
        missionArea.setPromptText("Enter your organization’s mission...");
        missionArea.setStyle("-fx-border-radius: 10; -fx-background-radius: 10; -fx-border-color: lightgray;");
        missionArea.setPrefRowCount(3);
        missionBox.getChildren().addAll(missionLabel, missionArea);

        grid.add(missionBox, 0, 2, 2, 1);

        Button submitBtn = new Button("Submit Details");
        Button editBtn = new Button("Edit");
        submitBtn.setMaxWidth(120);
        submitBtn.setPrefHeight(40);
        editBtn.setPrefWidth(120);
        editBtn.setPrefHeight(40);
        submitBtn.setStyle("-fx-background-color: rgba(193,34,105,1); -fx-text-fill: white; -fx-font-weight: bold; -fx-border-radius: 10; -fx-background-radius: 10;");
        editBtn.setStyle("-fx-background-color: rgba(193,34,105,1); -fx-text-fill: white; -fx-font-weight: bold; -fx-border-radius: 10; -fx-background-radius: 10;");

        HBox btnBox = new HBox(10, editBtn, submitBtn);
        btnBox.setAlignment(Pos.CENTER_RIGHT);
        btnBox.setPadding(new Insets(10, 0, 0, 0));

        section.getChildren().addAll(grid, btnBox);
        return section;
    }

    private VBox createFacilitiesSection() {
        VBox section = createSectionBox("Add Facilities (Up to 6)");

        FlowPane facilityGrid = new FlowPane();
        facilityGrid.setHgap(20);
        facilityGrid.setVgap(20);
        facilityGrid.setPadding(new Insets(10));

        String placeholderStyle = "-fx-background-color: rgba(217, 220, 225, 1); -fx-border-radius: 10; -fx-background-radius: 10;";

        for (int i = 0; i < 2; i++) {
            VBox facilityCard = new VBox(10);
            facilityCard.setPrefSize(200, 250);
            facilityCard.setStyle("-fx-background-color: white; -fx-border-color: rgba(224, 224, 224, 1); -fx-border-radius: 10; -fx-background-radius: 10;");
            facilityCard.setPadding(new Insets(10));
            facilityCard.setAlignment(Pos.TOP_CENTER);

            StackPane placeholder = new StackPane();
            placeholder.setPrefSize(180, 100);
            placeholder.setStyle(placeholderStyle);
            Label placeholderLabel = new Label("Facility Image");
            placeholderLabel.setStyle("-fx-text-fill: rgba(255, 255, 255, 0.8);");
            placeholder.getChildren().add(placeholderLabel);

            VBox nameBox = new VBox(5);
            Label nameLabel = new Label("Facility Name");
            nameLabel.setStyle("-fx-font-size: 13; -fx-font-weight: bold;");
            TextField facilityName = new TextField();
            facilityName.setPrefHeight(40);
            facilityName.setStyle("-fx-border-radius: 10; -fx-background-radius: 10");
            facilityName.setPromptText("Facility Name");
            nameBox.getChildren().addAll(nameLabel, facilityName);

            Button uploadBtn = new Button("Upload Image");
            uploadBtn.setStyle("-fx-background-color: rgba(193,34,105,1); -fx-text-fill: white; -fx-font-weight: bold; -fx-border-radius: 10; -fx-background-radius: 10;");
            //uploadBtn.setMaxWidth(Double.MAX_VALUE);
            uploadBtn.setMaxWidth(120);
            uploadBtn.setPrefHeight(40);

            facilityCard.getChildren().addAll(placeholder, nameBox, uploadBtn);
            facilityGrid.getChildren().add(facilityCard);
        }

        Button addFacilityBtn = new Button("+ Add Facility");
        addFacilityBtn.setStyle("-fx-background-color: rgba(193,34,105,1); -fx-text-fill: white; -fx-font-weight: bold; -fx-border-radius: 10; -fx-background-radius: 10;");
        addFacilityBtn.setMaxWidth(120);
        addFacilityBtn.setPrefHeight(40);

        HBox btnRow = new HBox(addFacilityBtn);
        btnRow.setAlignment(Pos.CENTER_LEFT);
        btnRow.setPadding(new Insets(10, 0, 0, 0));

        section.getChildren().addAll(facilityGrid, btnRow);
        return section;
    }

    private VBox createGallerySection() {
        VBox section = createSectionBox("Gallery (Up to 6 Images)");
        section.setAlignment(Pos.CENTER_LEFT);

        TilePane galleryContainer = new TilePane();
        galleryContainer.setHgap(15);
        galleryContainer.setVgap(15);
        galleryContainer.setPrefColumns(3);
        galleryContainer.setPadding(new Insets(10));

        String placeholderStyle = "-fx-background-color: rgba(217, 220, 225, 1); -fx-border-radius: 10; -fx-background-radius: 10;";

        for (int i = 0; i < 3; i++) {
            VBox wrapper = new VBox(5);
            Label imageLabel = new Label("Gallery Image " + (i + 1));
            imageLabel.setStyle("-fx-font-size: 13; -fx-font-weight: bold;");
            StackPane card = new StackPane();
            card.setPrefSize(180, 220);
            card.setStyle(placeholderStyle);

            Label placeholder = new Label("Image");
            placeholder.setStyle("-fx-text-fill: rgba(255, 255, 255, 0.8);");
            placeholder.setFont(Font.font("Arial", FontWeight.NORMAL, 14));

            card.getChildren().add(placeholder);
            wrapper.getChildren().addAll(imageLabel, card);
            galleryContainer.getChildren().add(wrapper);
        }

        Button uploadGalleryBtn = new Button("+ Upload Image");
        uploadGalleryBtn.setStyle("-fx-background-color: rgba(193,34,105,1); -fx-text-fill: white; -fx-font-weight: bold; -fx-border-radius: 10; -fx-background-radius: 10;");
        uploadGalleryBtn.setMaxWidth(120);
        uploadGalleryBtn.setPrefHeight(40);

        HBox uploadBtnContainer = new HBox(uploadGalleryBtn);
        uploadBtnContainer.setAlignment(Pos.CENTER_LEFT);
        uploadBtnContainer.setPadding(new Insets(10, 0, 0, 0));

        section.getChildren().addAll(galleryContainer, uploadBtnContainer);
        return section;
    }

    // private VBox createReviewSection() {
    //     VBox section = createSectionBox("User Reviews");
    //     section.setAlignment(Pos.CENTER_LEFT);

    //     GridPane reviewForm = new GridPane();
    //     reviewForm.setHgap(20);
    //     reviewForm.setVgap(15);
    //     reviewForm.setPadding(new Insets(10));

    //     ColumnConstraints col1 = new ColumnConstraints();
    //     col1.setPercentWidth(50);
    //     ColumnConstraints col2 = new ColumnConstraints();
    //     col2.setPercentWidth(50);
    //     reviewForm.getColumnConstraints().addAll(col1, col2);

    //     VBox nameBox = new VBox(5);
    //     Label nameLabel = new Label("Reviewer Name");
    //     nameLabel.setStyle("-fx-font-size: 13; -fx-font-weight: bold;");
    //     TextField nameField = new TextField();
    //     nameField.setPrefHeight(40);
    //     nameField.setStyle("-fx-border-radius: 10; -fx-background-radius: 10");
    //     nameField.setPromptText("Enter reviewer name");
    //     nameBox.getChildren().addAll(nameLabel, nameField);

    //     VBox uploadBox = new VBox(5);
    //     Label uploadLabel = new Label("Reviewer Image");
    //     uploadLabel.setStyle("-fx-font-size: 13; -fx-font-weight: bold;");
    //     Button uploadBtn = new Button("Upload Image");
    //     uploadBtn.setStyle("-fx-background-color: rgba(193,34,105,1); -fx-text-fill: white; -fx-font-weight: bold; -fx-border-radius: 10; -fx-background-radius: 10;");
    //     //uploadBtn.setMaxWidth(Double.MAX_VALUE);
    //     uploadBtn.setMaxWidth(120);
    //     uploadBtn.setPrefHeight(40);
    //     uploadBox.getChildren().addAll(uploadLabel, uploadBtn);

    //     reviewForm.add(nameBox, 0, 0);
    //     reviewForm.add(uploadBox, 1, 0);

    //     VBox messageBox = new VBox(5);
    //     Label messageLabel = new Label("Review Message");
    //     messageLabel.setStyle("-fx-font-size: 13; -fx-font-weight: bold;");
    //     TextArea messageArea = new TextArea();
    //     messageArea.setPromptText("Enter review message...");
    //     messageArea.setPrefRowCount(3);
    //     messageArea.setStyle("-fx-border-radius: 10; -fx-background-radius: 10; -fx-border-color: lightgray;");
    //     messageBox.getChildren().addAll(messageLabel, messageArea);

    //     reviewForm.add(messageBox, 0, 1, 2, 1);

    //     Button addReviewBtn = new Button("+ Add Review");
    //     addReviewBtn.setStyle("-fx-background-color: rgba(193,34,105,1); -fx-text-fill: white; -fx-font-weight: bold; -fx-border-radius: 10; -fx-background-radius: 10;");
    //     addReviewBtn.setMaxWidth(120);
    //     addReviewBtn.setPrefHeight(40);

    //     HBox buttonRow = new HBox(addReviewBtn);
    //     buttonRow.setAlignment(Pos.CENTER_LEFT);
    //     buttonRow.setPadding(new Insets(5, 0, 10, 0));

    //     section.getChildren().addAll(reviewForm, buttonRow);
    //     return section;
    // }

    private VBox createEventsSection() {
        VBox section = createSectionBox("Add Upcoming Events");
        section.setAlignment(Pos.CENTER_LEFT);

        GridPane formGrid = new GridPane();
        formGrid.setHgap(20);
        formGrid.setVgap(15);
        formGrid.setPadding(new Insets(10));

        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPercentWidth(50);
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setPercentWidth(50);
        formGrid.getColumnConstraints().addAll(col1, col2);

        VBox eventNameBox = new VBox(5);
        Label eventNameLabel = new Label("Event Name");
        eventNameLabel.setStyle("-fx-font-size: 13; -fx-font-weight: bold;");
        TextField eventNameField = new TextField();
        eventNameField.setPrefHeight(40);
        eventNameField.setStyle("-fx-border-radius: 10; -fx-background-radius: 10");
        eventNameField.setPromptText("Enter event name");
        eventNameBox.getChildren().addAll(eventNameLabel, eventNameField);

        VBox dateBox = new VBox(5);
        Label dateLabel = new Label("Event Date");
        dateLabel.setStyle("-fx-font-size: 13; -fx-font-weight: bold;");
        DatePicker datePicker = new DatePicker();
        datePicker.setPrefHeight(40);
        datePicker.setStyle("-fx-border-radius: 10; -fx-background-radius: 10");
        datePicker.setPromptText("dd-mm-yyyy");
        dateBox.getChildren().addAll(dateLabel, datePicker);

        formGrid.add(eventNameBox, 0, 0);
        formGrid.add(dateBox, 1, 0);

        VBox timeBox = new VBox(5);
        Label timeLabel = new Label("Event Time");
        timeLabel.setStyle("-fx-font-size: 13; -fx-font-weight: bold;");
        TextField timeField = new TextField();
        timeField.setPrefHeight(40);
        timeField.setStyle("-fx-border-radius: 10; -fx-background-radius: 10");
        timeField.setPromptText("--:--");
        timeBox.getChildren().addAll(timeLabel, timeField);

        HBox actionBtns = new HBox(10);
        Button addEventBtn = new Button("Add Event");
        Button deleteEventBtn = new Button("Delete Event");
        addEventBtn.setStyle("-fx-background-color: rgba(193,34,105,1); -fx-text-fill: white; -fx-font-weight: bold; -fx-border-radius: 10; -fx-background-radius: 10;");
        addEventBtn.setMaxWidth(120);
        addEventBtn.setPrefHeight(40);
        deleteEventBtn.setStyle("-fx-background-color: rgba(193,34,105,1); -fx-text-fill: white; -fx-font-weight: bold; -fx-border-radius: 10; -fx-background-radius: 10;");
        deleteEventBtn.setMaxWidth(120);
        deleteEventBtn.setPrefHeight(40);
        actionBtns.getChildren().addAll(addEventBtn, deleteEventBtn);

        VBox actionBox = new VBox(5);
        actionBox.getChildren().add(actionBtns);

        formGrid.add(timeBox, 0, 1);
        formGrid.add(actionBox, 1, 1);

        VBox descBox = new VBox(5);
        Label descLabel = new Label("Event Description");
        descLabel.setStyle("-fx-font-size: 13; -fx-font-weight: bold;");
        TextArea descArea = new TextArea();
        descArea.setStyle("-fx-border-radius: 10; -fx-background-radius: 10; -fx-border-color: lightgray;");
        descArea.setPromptText("Describe the event...");
        descArea.setPrefRowCount(3);
        descBox.getChildren().addAll(descLabel, descArea);

        formGrid.add(descBox, 0, 2, 2, 1);

        section.getChildren().addAll(formGrid);
        return section;
    }

    private VBox createSectionBox(String title) {
        VBox box = new VBox(10);
        box.setPadding(new Insets(20));
        box.setStyle("-fx-background-color: white; -fx-border-color: lightgray; -fx-border-radius: 6;");
        box.setPrefWidth(950);
        box.setMaxWidth(950);

        Label heading = new Label(title);
        heading.setFont(Font.font("Candara", FontWeight.BOLD, 18));
        heading.setStyle("-fx-text-fill: rgb(51, 51, 51);");

        box.getChildren().add(heading);
        return box;
    }
}

