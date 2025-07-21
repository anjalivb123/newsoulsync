package com.meshminds.View;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class Donate {
    Scene Donatescene;
    Stage Donatestage;
    
    public void setDonatescene(Scene donatescene) {
        Donatescene = donatescene;
    }

    public void setDonatestage(Stage donatestage) {
        Donatestage = donatestage;
    }

    ScrollPane createscene(Runnable back) {
        VBox mainContent = new VBox();
        mainContent.setAlignment(Pos.TOP_CENTER);
        mainContent.setPadding(new Insets(30, 0, 30, 0)); // Top/bottom padding
        // Background color already applied to root, but can be redundant here
        // mainContent.setStyle("-fx-background-color: #f8f8f8;");

        // Hero Section
        HBox heroSection = new HBox(30); // Gap between left and right panels
        heroSection.setAlignment(Pos.CENTER);
        heroSection.setPadding(new Insets(30));
        heroSection.setMaxWidth(1200);
        heroSection.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 10px; -fx-border-radius: 10px; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.08), 20, 0, 0, 4);");

        heroSection.getChildren().addAll(createLeftPanel(), createRightPanel());
        VBox.setVgrow(heroSection, Priority.ALWAYS); // Allow hero section to grow

        // Impact Section
        VBox impactSection = createImpactSection();
        impactSection.setMaxWidth(1200);
        impactSection.setPadding(new Insets(50, 30, 50, 30));
        impactSection.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 10px; -fx-border-radius: 10px; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 10, 0, 0, 2);");
        VBox.setMargin(impactSection, new Insets(30, 0, 0, 0)); // Margin above impact section

        mainContent.getChildren().addAll(heroSection, impactSection);
        ScrollPane sp=new ScrollPane(mainContent);
        sp.setFitToWidth(true);
        return sp;

    }

    // --- Left Panel (Image Placeholder) ---
    private StackPane createLeftPanel() {
        StackPane leftPanel = new StackPane();
        leftPanel.setPrefSize(450, 300); // Fixed size as per image aspect ratio
        leftPanel.setStyle("-fx-background-color: #e9ecef; -fx-background-radius: 8px; -fx-border-radius: 8px;");
        leftPanel.setAlignment(Pos.CENTER);

        VBox content = new VBox(5); // Spacing between elements
        content.setAlignment(Pos.CENTER);
        content.getChildren().addAll(
                createLabel("?", Font.font("Segoe UI", FontWeight.LIGHT, 60), Color.web("#adb5bd")),
                createLabel("Make a Difference Today", Font.font("Segoe UI", FontWeight.SEMI_BOLD, 22), Color.web("#343a40")),
                createLabel("Your donation can change lives", Font.font("Segoe UI", 16), Color.web("#6c757d"))
        );
        leftPanel.getChildren().add(content);
        return leftPanel;
    }

    // --- Right Panel (Donate Form) ---
    private VBox createRightPanel() {
        VBox donateForm = new VBox(20); // Spacing between form groups
        donateForm.setPadding(new Insets(30));
        donateForm.setPrefWidth(450); // Give it a preferred width

        Label title = createLabel("Donate for a Cause", Font.font("Segoe UI", FontWeight.SEMI_BOLD, 28), Color.web("#333333"));
        Label tagline = createLabel("Choose a cause and make an impact today", Font.font("Segoe UI", 15), Color.web("#666666"));

        // Select Cause
        VBox causeGroup = new VBox(8);
        causeGroup.getChildren().addAll(
                createLabel("Select Cause", Font.font("Segoe UI", FontWeight.SEMI_BOLD, 16), Color.web("#555555")),
                createComboBox("Choose a cause...", "Education for Children", "Medical Aid", "Food Security", "Shelter and Support")
        );

        // Donation Amount
        VBox amountGroup = new VBox(8);
        amountGroup.getChildren().addAll(
                createLabel("Donation Amount", Font.font("Segoe UI", FontWeight.SEMI_BOLD, 16), Color.web("#555555")),
                createTextField("Enter amount"),
                createSuggestedAmountsButtons()
        );

        // Payment Method
        VBox paymentGroup = new VBox(8);
        paymentGroup.getChildren().addAll(
                createLabel("Payment Method", Font.font("Segoe UI", FontWeight.SEMI_BOLD, 16), Color.web("#555555")),
                createPaymentOptions()
        );

        Button donateButton = new Button(" Donate Now");
        donateButton.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 20));
        donateButton.setTextFill(Color.WHITE);
        donateButton.setStyle("-fx-background-color: #83097dff; -fx-background-radius: 6px; -fx-padding: 15px 30px; -fx-cursor: hand;");
        donateButton.setMaxWidth(Double.MAX_VALUE); // Make button fill width
        // Add hover effects via setOnMouseEntered/Exited
        donateButton.setOnMouseEntered(e -> donateButton.setStyle("-fx-background-color: #8b078dff; -fx-background-radius: 6px; -fx-padding: 15px 30px; -fx-effect: dropshadow(gaussian, rgba(0, 123, 255, 0.3), 10, 0, 0, 4); -fx-cursor: hand;"));
        donateButton.setOnMouseExited(e -> donateButton.setStyle("-fx-background-color: #74138dff; -fx-background-radius: 6px; -fx-padding: 15px 30px; -fx-cursor: hand;"));


        donateForm.getChildren().addAll(title, tagline, causeGroup, amountGroup, paymentGroup, donateButton);
        return donateForm;
    }

    private Label createLabel(String text, Font font, Color color) {
        Label label = new Label(text);
        label.setFont(font);
        label.setTextFill(color);
        return label;
    }

    private ComboBox<String> createComboBox(String prompt, String... items) {
        ComboBox<String> comboBox = new ComboBox<>();
        comboBox.setPromptText(prompt);
        comboBox.getItems().addAll(items);
        comboBox.setMaxWidth(Double.MAX_VALUE);
        comboBox.setStyle("-fx-font-size: 16px; -fx-padding: 10px; -fx-border-color: #ced4da; -fx-border-width: 1px; -fx-border-radius: 5px; -fx-background-radius: 5px; -fx-background-color: #ffffff;");
        // No direct hover/focus style for ComboBox due to complexity without external CSS for pseudo-classes.
        // For production, consider using an external CSS file for better control over pseudo-classes.
        return comboBox;
    }

    private TextField createTextField(String prompt) {
        TextField textField = new TextField();
        textField.setPromptText(prompt);
        textField.setStyle("-fx-font-size: 16px; -fx-padding: 10px; -fx-border-color: #ced4da; -fx-border-width: 1px; -fx-border-radius: 5px; -fx-background-radius: 5px; -fx-background-color: #ffffff;");
        // No direct hover/focus style for TextField due to complexity without external CSS for pseudo-classes.
        return textField;
    }

    private HBox createSuggestedAmountsButtons() {
        HBox buttons = new HBox(8); // Spacing between buttons
        buttons.getChildren().addAll(
                createAmountButton("₹500"),
                createAmountButton("₹1000"),
                createAmountButton("₹2000"),
                createAmountButton("₹5000")
        );
        return buttons;
    }

    private Button createAmountButton(String text) {
        Button button = new Button(text);
        button.setStyle("-fx-background-color: #e9ecef; -fx-text-fill: #495057; -fx-border-color: #ced4da; -fx-border-width: 1px; -fx-border-radius: 25px; -fx-background-radius: 25px; -fx-padding: 8px 18px; -fx-font-size: 15px; -fx-cursor: hand;");
        button.setOnMouseEntered(e -> button.setStyle("-fx-background-color: #dee2e6; -fx-text-fill: #495057; -fx-border-color: #adb5bd; -fx-border-width: 1px; -fx-border-radius: 25px; -fx-background-radius: 25px; -fx-padding: 8px 18px; -fx-font-size: 15px; -fx-cursor: hand;"));
        button.setOnMouseExited(e -> button.setStyle("-fx-background-color: #e9ecef; -fx-text-fill: #495057; -fx-border-color: #ced4da; -fx-border-width: 1px; -fx-border-radius: 25px; -fx-background-radius: 25px; -fx-padding: 8px 18px; -fx-font-size: 15px; -fx-cursor: hand;"));
        return button;
    }

    private VBox createPaymentOptions() {
        VBox options = new VBox(10); // Spacing between radio buttons
        ToggleGroup group = new ToggleGroup();

        RadioButton upi = new RadioButton("UPI Payment");
        upi.setToggleGroup(group);
        upi.setFont(Font.font("Segoe UI", 15));
        upi.setTextFill(Color.web("#495057"));
        // Radio button specific styling is tricky inline for the circle/dot,
        // as it usually requires pseudo-classes or custom skins.
        // Basic styling will be applied.
        upi.setStyle("-fx-cursor: hand;");


        RadioButton card = new RadioButton("Credit/Debit Card");
        card.setToggleGroup(group);
        card.setFont(Font.font("Segoe UI", 15));
        card.setTextFill(Color.web("#495057"));
        card.setStyle("-fx-cursor: hand;");

        RadioButton netbanking = new RadioButton("Net Banking");
        netbanking.setToggleGroup(group);
        netbanking.setFont(Font.font("Segoe UI", 15));
        netbanking.setTextFill(Color.web("#495057"));
        netbanking.setStyle("-fx-cursor: hand;");

        options.getChildren().addAll(upi, card, netbanking);
        return options;
    }

    // --- Impact Section ---
    private VBox createImpactSection() {
        VBox impactSection = new VBox(15); // Spacing between title/tagline and numbers
        impactSection.setAlignment(Pos.TOP_CENTER);

        Label title = createLabel("Our Impact", Font.font("Segoe UI", FontWeight.BOLD, 32), Color.web("#333333"));
        Label tagline = createLabel("See how your donations are making a difference in the lives of those who need it most.", Font.font("Segoe UI", 18), Color.web("#666666"));
        tagline.setMaxWidth(800); // Limit width for readability
        tagline.setWrapText(true); // Allow text to wrap
        tagline.setTextAlignment(javafx.scene.text.TextAlignment.CENTER); // Center text within its label

        HBox impactNumbers = new HBox(30); // Spacing between impact items
        impactNumbers.setAlignment(Pos.CENTER);
        impactNumbers.getChildren().addAll(
                createImpactItem( "1,250", "Children Educated"),
                createImpactItem( "850", "Medical Treatments"),
                createImpactItem( "3,400", "Meals Provided"),
                createImpactItem( "420", "Shelters Built")
        );
        HBox.setMargin(impactNumbers, new Insets(25, 0, 0, 0)); // Margin above impact numbers

        impactSection.getChildren().addAll(title, tagline, impactNumbers);
        return impactSection;
    }

    private VBox createImpactItem( String value, String label) {
        VBox item = new VBox(5); // Spacing between icon, value, label
        item.setAlignment(Pos.CENTER);
        item.setPrefWidth(180); // Give items a preferred width

        

        Label valueLabel = new Label(value);
        valueLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 36));
        valueLabel.setTextFill(Color.web("#343a40"));

        Label labelLabel = new Label(label);
        labelLabel.setFont(Font.font("Segoe UI", 16));
        labelLabel.setTextFill(Color.web("#6c757d"));
        labelLabel.setWrapText(true); // Allow label to wrap
        labelLabel.setTextAlignment(javafx.scene.text.TextAlignment.CENTER); // Center text within its label

        item.getChildren().addAll( valueLabel, labelLabel);
        return item;
    }


    
}
