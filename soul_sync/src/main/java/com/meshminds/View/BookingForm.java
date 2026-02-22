package com.meshminds.View;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.text.DecimalFormat; // For formatting currency

public class BookingForm{ // Removed 'extends Application'

    Scene BookingFormScene; 
    Stage BookingFormStage; 
    

    public void setBookingFormScene(Scene bookingFormScene) {
        BookingFormScene = bookingFormScene;
    }

    public void setBookingFormStage(Stage bookingFormStage) {
        BookingFormStage = bookingFormStage;
    }

    // Event details (these would typically be passed from the event card)
    private String eventTitle = "Music Competition";
    private String eventLocation = "Vatsalya Bhavan, Main Hall";
    private String eventDateTime = "March 15, 2, at 7:00 PM";
    private double eventEntryFee = 60.00; // Example entry fee

    // UI Controls for dynamic updates
    private TextField quantityField;
    private HBox ticketPriceLabel;
    private HBox bookingFeeLabel;
    private HBox totalAmountLabel;

    private int currentQuantity = 1; // Default quantity

    // For formatting currency
    private static final DecimalFormat CURRENCY_FORMAT = new DecimalFormat("₹#,##0.00");

   

    // Renamed from createBookingUI to createScene
    public ScrollPane createUI(Runnable back) { // Method name based on your previous usage (createUI)
        VBox modalContent = new VBox(20); // Spacing between sections
        modalContent.setPadding(new Insets(25));
        modalContent.setStyle("-fx-background-color: #ffffff; " +
                              "-fx-background-radius: 8px; " +
                              "-fx-border-radius: 8px; " +
                              "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 20, 0, 0, 10);"); // Shadow for modal look

        // --- Header Section ---
        HBox header = new HBox();
        header.setAlignment(Pos.CENTER_LEFT);
        Label title = new Label("Book Tickets");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        title.setTextFill(Color.web("rgba(250, 169, 169, 1)"));

        Region headerSpacer = new Region();
        HBox.setHgrow(headerSpacer, Priority.ALWAYS);

        Button closeButton = new Button("✕"); // Unicode 'X' for close
        closeButton.setStyle("-fx-background-color: transparent; -fx-font-size: 18px; -fx-text-fill: rgba(250, 169, 169, 1); -fx-cursor: hand;");
        closeButton.setOnAction(e -> {
            back.run();
        });

        header.getChildren().addAll(title, headerSpacer, closeButton);

        // --- Event Details Section ---
        VBox eventDetailsSection = new VBox(8);
        eventDetailsSection.setStyle("-fx-padding: 15px; -fx-background-color: #f8f8f8; -fx-background-radius: 5px;");
        Label sectionTitleEvent = new Label("Event Details");
        sectionTitleEvent.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        sectionTitleEvent.setTextFill(Color.web("#333333"));

        eventDetailsSection.getChildren().addAll(
                sectionTitleEvent,
                createDetailRow("🎵", eventTitle),
                createDetailRow("📍", eventLocation),
                createDetailRow("📅", eventDateTime),
                createDetailRow("💸", "Entry Fee: " + CURRENCY_FORMAT.format(eventEntryFee) + " per ticket")
        );

        // --- Number of Tickets Section ---
        VBox quantitySection = new VBox(10);
        Label sectionTitleQuantity = new Label("Number of Tickets");
        sectionTitleQuantity.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        sectionTitleQuantity.setTextFill(Color.web("#333333"));

        HBox quantityControls = new HBox(5);
        quantityControls.setAlignment(Pos.CENTER_LEFT);
        Button minusBtn = new Button("-");
        minusBtn.setStyle("-fx-background-color: #e0e0e0; -fx-font-size: 18px; -fx-padding: 5 10; -fx-cursor: hand;");
        quantityField = new TextField(String.valueOf(currentQuantity));
        quantityField.setPrefWidth(60);
        quantityField.setAlignment(Pos.CENTER);
        quantityField.setStyle("-fx-font-size: 16px; -fx-border-color: #cccccc; -fx-border-radius: 4px;");
        Button plusBtn = new Button("+");
        plusBtn.setStyle("-fx-background-color: #e0e0e0; -fx-font-size: 18px; -fx-padding: 5 10; -fx-cursor: hand;");

        quantityControls.getChildren().addAll(minusBtn, quantityField, plusBtn);

        quantitySection.getChildren().addAll(sectionTitleQuantity, quantityControls);

        // Quantity button actions
        minusBtn.setOnAction(e -> updateQuantity(currentQuantity - 1));
        plusBtn.setOnAction(e -> updateQuantity(currentQuantity + 1));
        quantityField.textProperty().addListener((obs, oldVal, newVal) -> {
            try {
                int newQty = Integer.parseInt(newVal);
                if (newQty >= 1) { // Ensure quantity is at least 1
                    currentQuantity = newQty;
                    updateSummary();
                } else {
                    quantityField.setText("1"); // Reset to 1 if invalid
                    currentQuantity = 1;
                    updateSummary();
                }
            } catch (NumberFormatException ex) {
                quantityField.setText("1"); // Reset to 1 if not a number
                currentQuantity = 1;
                updateSummary();
            }
        });


        // --- Attendee Details Section ---
        VBox attendeeDetailsSection = new VBox(10);
        Label sectionTitleAttendee = new Label("Attendee Details");
        sectionTitleAttendee.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        sectionTitleAttendee.setTextFill(Color.web("rgba(250, 169, 169, 1);"));

        TextField fullNameField = createStyledTextField("Enter your full name");
        TextField emailField = createStyledTextField("Enter your email");
        TextField phoneField = createStyledTextField("Enter your phone number");

        attendeeDetailsSection.getChildren().addAll(
                sectionTitleAttendee,
                createLabel("Full Name", "Segoe UI", 14, Color.web("#666666")), fullNameField,
                createLabel("Email Address", "Segoe UI", 14, Color.web("#666666")), emailField,
                createLabel("Phone Number", "Segoe UI", 14, Color.web("#666666")), phoneField
        );

        // --- Order Summary Section ---
        VBox orderSummarySection = new VBox(10);
        Label sectionTitleSummary = new Label("Order Summary");
        sectionTitleSummary.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        sectionTitleSummary.setTextFill(Color.web("rgba(250, 169, 169, 1)"));

        ticketPriceLabel = createSummaryRow("Ticket Price (1 " + CURRENCY_FORMAT.format(eventEntryFee) + ")", CURRENCY_FORMAT.format(eventEntryFee));
        bookingFeeLabel = createSummaryRow("Booking Fee", CURRENCY_FORMAT.format(20.00)); // Fixed booking fee
        totalAmountLabel = createSummaryRow("Total Amount", CURRENCY_FORMAT.format(eventEntryFee + 20.00)); // Initial total

        orderSummarySection.getChildren().addAll(
                sectionTitleSummary,
                ticketPriceLabel,
                bookingFeeLabel,
                totalAmountLabel
        );

        // --- Payment Method Section ---
        VBox paymentMethodSection = new VBox(10);
        Label sectionTitlePayment = new Label("Payment Method");
        sectionTitlePayment.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        sectionTitlePayment.setTextFill(Color.web("rgba(250, 169, 169, 1)"));

        ToggleGroup paymentToggleGroup = new ToggleGroup();
        RadioButton upiRadio = createPaymentRadioButton("UPI Payment", "💳", paymentToggleGroup);
        RadioButton cardRadio = createPaymentRadioButton("Credit/Debit Card", "💳", paymentToggleGroup);
        RadioButton netBankingRadio = createPaymentRadioButton("Net Banking", "🏦", paymentToggleGroup);

        paymentMethodSection.getChildren().addAll(
                sectionTitlePayment,
                upiRadio,
                cardRadio,
                netBankingRadio
        );

        // --- Footer Buttons ---
        HBox footerButtons = new HBox(10);
        footerButtons.setAlignment(Pos.CENTER_RIGHT);
        Button cancelBtn = new Button("Cancel");
        cancelBtn.setStyle("-fx-background-color: #e0e0e0; -fx-text-fill: #666666; -fx-background-radius: 6px; -fx-padding: 8 15; -fx-font-size: 14px; -fx-cursor: hand;");
        cancelBtn.setOnAction(e -> {
            back.run();
        });

        Button proceedBtn = new Button("Proceed to Payment");
        proceedBtn.setBackground(Background.fill(Color.rgb(250, 169, 169)));
        proceedBtn.setStyle("-fx-text-fill: black; -fx-background-radius: 6px; -fx-padding: 8 15; -fx-font-size: 14px; -fx-cursor: hand;");
        proceedBtn.setOnAction(e -> {
            QRpage pg = new QRpage();
           

            System.out.println("Proceed to Payment clicked!");
            System.out.println("Tickets: " + currentQuantity);
            System.out.println("Full Name: " + fullNameField.getText());
            System.out.println("Email: " + emailField.getText());
            System.out.println("Phone: " + phoneField.getText());
            RadioButton selectedPayment = (RadioButton) paymentToggleGroup.getSelectedToggle();
            if (selectedPayment != null) {
                System.out.println("Payment Method: " + selectedPayment.getText());
            } else {
                System.out.println("Payment Method: Not selected");
            }

             VBox qrContent = pg.createQRPaymentVBox();

            Scene qrScene = new Scene(qrContent,500,500);

            Stage popupStage = new Stage();
                popupStage.setTitle("Donate via QR");
                popupStage.setScene(qrScene);
                popupStage.setResizable(false);
                popupStage.show();
            
            // Add actual payment processing logic here
        });
        footerButtons.getChildren().addAll(cancelBtn, proceedBtn);


        // Add all sections to the main modal content VBox
        modalContent.getChildren().addAll(
                header,
                eventDetailsSection,
                quantitySection,
                attendeeDetailsSection,
                orderSummarySection,
                paymentMethodSection,
                footerButtons
        );
ScrollPane sp=new ScrollPane(modalContent);
sp.setFitToWidth(true);
        // Initial update of summary
        updateSummary();

        return sp;
    }

    // Helper method to create a detail row with icon and text
    private HBox createDetailRow(String icon, String text) {
        HBox row = new HBox(5); // Spacing between icon and text
        row.setAlignment(Pos.CENTER_LEFT);
        Label iconLabel = new Label(icon);
        iconLabel.setFont(Font.font("Segoe UI Emoji", 14)); // Use emoji font
        Label textLabel = new Label(text);
        textLabel.setFont(Font.font("Segoe UI", 14));
        textLabel.setTextFill(Color.web("#444444"));
        row.getChildren().addAll(iconLabel, textLabel);
        return row;
    }

    // Helper method to create a Label with specific font and color
    private Label createLabel(String text, String fontName, double fontSize, Color color) {
        Label label = new Label(text);
        label.setFont(Font.font(fontName, fontSize));
        label.setTextFill(color);
        return label;
    }

    // Helper method to create a styled TextField
    private TextField createStyledTextField(String promptText) {
        TextField textField = new TextField();
        textField.setPromptText(promptText);
        textField.setStyle("-fx-font-size: 14px; -fx-padding: 8px; -fx-border-color: #ced4da; -fx-border-radius: 4px; -fx-background-radius: 4px;");
        return textField;
    }

    // Helper method to create a summary row (label on left, value on right)
    private HBox createSummaryRow(String labelText, String valueText) {
        HBox row = new HBox();
        Label label = new Label(labelText);
        label.setFont(Font.font("Segoe UI", 14));
        label.setTextFill(Color.web("rgba(250, 169, 169, 1)"));
        
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label value = new Label(valueText);
        value.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14)); // Bold for values
        value.setTextFill(Color.web("#333333"));
        
        row.getChildren().addAll(label, spacer, value);
        return row;
    }

    // Helper method to create a styled RadioButton for payment
    private RadioButton createPaymentRadioButton(String text, String icon, ToggleGroup group) {
        RadioButton radio = new RadioButton(text);
        radio.setToggleGroup(group);
        radio.setFont(Font.font("Segoe UI", 15));
        radio.setTextFill(Color.web("#495057"));
        radio.setGraphic(new Label(icon));  // Style icon
        radio.setGraphicTextGap(10); // Gap between icon and text
        radio.setStyle("-fx-cursor: hand;"); // Hand cursor on hover
        
        // Custom styling for the radio button circle/dot
        // This is more complex to do purely inline and usually requires external CSS.
        // For this example, basic styling is applied, but visual fidelity might vary.
        return radio;
    }

    // Method to update quantity and recalculate totals
    private void updateQuantity(int newQuantity) {
        if (newQuantity >= 1) {
            currentQuantity = newQuantity;
            quantityField.setText(String.valueOf(currentQuantity));
            updateSummary();
        }
    }

    // Method to recalculate and update the summary labels
    private void updateSummary() {
        double subtotal = eventEntryFee * currentQuantity;
        double bookingFee = 20.00; // Fixed booking fee
        double totalAmount = subtotal + bookingFee;

        // Update the text of the existing labels within their HBoxes
        // Note: This relies on the internal structure created by createSummaryRow
        ((Label) ticketPriceLabel.getChildren().get(0)).setText("Ticket Price (" + currentQuantity + " × " + CURRENCY_FORMAT.format(eventEntryFee) + ")");
        ((Label) ticketPriceLabel.getChildren().get(ticketPriceLabel.getChildren().size() - 1)).setText(CURRENCY_FORMAT.format(subtotal));

        // Booking Fee label usually doesn't change its text based on quantity, just its value if it were dynamic
        ((Label) bookingFeeLabel.getChildren().get(bookingFeeLabel.getChildren().size() - 1)).setText(CURRENCY_FORMAT.format(bookingFee));

        ((Label) totalAmountLabel.getChildren().get(0)).setText("Total Amount"); // Ensure label is correct
        ((Label) totalAmountLabel.getChildren().get(totalAmountLabel.getChildren().size() - 1)).setText(CURRENCY_FORMAT.format(totalAmount));
    }

    
}