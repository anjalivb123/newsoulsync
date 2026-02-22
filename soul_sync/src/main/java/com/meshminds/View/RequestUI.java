package com.meshminds.View;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.meshminds.Configuration.Initialization;
import com.meshminds.Controller.Dataservice;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class RequestUI {
    Scene RequestScene, LoginPageScene;
    Stage RequestStage;

    public void setRequestScene(Scene requestScene) {
        RequestScene = requestScene;
    }

    public void setRequestStage(Stage requestStage) {
        this.RequestStage = requestStage;
    }

    BorderPane bp; // Main layout for RequestUI content
    GridPane cardGrid; // Grid to hold the organization cards
    List<QueryDocumentSnapshot> getdatalist; // Stores fetched organization data

    Dataservice initialization = new Dataservice(); // Instance of your Initialization class

    // --- Filter states (instance variables) ---
    private String currentCategoryFilter = "All"; // Default: Show all categories
    private String currentStatusFilter = "All";   // Default: Show all statuses

    public VBox createscene(Runnable back) {
        bp = new BorderPane();
        bp.setLeft(createSidebar());

        refreshOrganizationData(); // Initial data load and UI creation

        VBox vb = new VBox(bp);
        return vb;
    }

    // Helper method to fetch data and then update the UI
    private void refreshOrganizationData() {
        try {
            getdatalist = initialization.getAllData("Organization"); // Fetch all organizations
            bp.setCenter(createMainContentArea()); // Create/re-create main content with fresh data
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
            Label errorLabel = new Label("Failed to load organization data: " + e.getMessage() +
                                        "\nEnsure Firebase is initialized correctly and network is available.");
            errorLabel.setTextFill(Color.RED);
            VBox errorBox = new VBox(20, errorLabel);
            errorBox.setAlignment(Pos.CENTER);
            errorBox.setPadding(new Insets(50));
            bp.setCenter(errorBox); // Display error in center
        } catch (Exception e) { // Catch any other unexpected exceptions
            e.printStackTrace();
            Label errorLabel = new Label("An unexpected error occurred: " + e.getMessage());
            errorLabel.setTextFill(Color.RED);
            VBox errorBox = new VBox(20, errorLabel);
            errorBox.setAlignment(Pos.CENTER);
            errorBox.setPadding(new Insets(50));
            bp.setCenter(errorBox); // Display error in center
        }
    }

    private VBox createSidebar() {
        VBox sidebar = new VBox(60);
        sidebar.setPadding(new Insets(30, 20, 20, 20));
        applySidebarStyles(sidebar);
        sidebar.setPrefWidth(260);
        sidebar.setPrefHeight(840);

        Label welcome = new Label("Welcome Admin");
        welcome.setTextFill(Color.WHITE);
        welcome.setFont(Font.font("Arial", FontWeight.BOLD, 24));

        Button dashboardBtn = new Button("Dashboard");
        Button analyticsBtn = new Button("Analytics");
        Button manageBtn = new Button("Management");
        Button settingsBtn = new Button("Settings");
        Button logoutBtn = new Button("Log Out");

        styleButton(dashboardBtn);
        styleButton(analyticsBtn);
        styleButton(manageBtn);
        styleButton(settingsBtn);
        styleButton(logoutBtn);

        dashboardBtn.setOnAction(e -> {
            AnalyticsUI dash = new AnalyticsUI(); // Assuming DashBoard class exists
            bp.setCenter(dash.createAnalyticsPage());
        });

        // Set action for Management button to refresh data and display
        manageBtn.setOnAction(e -> {
            refreshOrganizationData(); // Re-fetch data and refresh UI
        });

        logoutBtn.setOnAction(e -> {
            initLogin(); // Assuming initLogin and LoginPage exists
            RequestStage.setScene(LoginPageScene);
        });

        settingsBtn.setOnAction(e -> {
            AnalyticsUI dash = new AnalyticsUI(); // Assuming DashBoard class exists
            bp.setCenter(dash.createSetting());
        });

        sidebar.getChildren().addAll(welcome, dashboardBtn, analyticsBtn, manageBtn, settingsBtn, logoutBtn);
        return sidebar;
    }

    private VBox createMainContentArea() {
        VBox root = new VBox(20);
        root.setPadding(new Insets(20));
        VBox.setVgrow(root, Priority.ALWAYS); // Correct static access

        Label title = new Label("Request Management");
        title.setFont(Font.font("Arial", 24));
        Label subtitle = new Label("Manage orphanage and old age home registration requests");
        subtitle.setFont(Font.font("Arial", 14));
        subtitle.setTextFill(Color.GRAY);

        VBox headingBox = new VBox(20, title, subtitle);

        // Category Buttons (Orphanage, Old Age Home)
        HBox categoryBox = new HBox(15);
        categoryBox.setPadding(new Insets(10, 0, 10, 0));
        ToggleGroup categoryToggle = new ToggleGroup();

        ToggleButton orphanageBtn = new ToggleButton("Orphanage");
        orphanageBtn.setToggleGroup(categoryToggle);
        orphanageBtn.setFocusTraversable(false);
        
        ToggleButton oldAgeBtn = new ToggleButton("Old Age Home");
        oldAgeBtn.setToggleGroup(categoryToggle);
        oldAgeBtn.setFocusTraversable(false);

        // Styling for category buttons
        String commonStyle = "-fx-font-size: 14px; -fx-background-radius: 8; -fx-padding: 6 14;";
        orphanageBtn.setStyle(commonStyle);
        oldAgeBtn.setStyle(commonStyle);

        categoryBox.getChildren().addAll(orphanageBtn, oldAgeBtn);

        // Tab Buttons (All, Pending, Accepted)
        HBox tabBox = new HBox(30);
        ToggleGroup statusToggleGroup = new ToggleGroup();

        ToggleButton allBtn = new ToggleButton("All Requests");
        allBtn.setToggleGroup(statusToggleGroup);
        allBtn.setFocusTraversable(false);

        ToggleButton pendingBtn = new ToggleButton("Pending Requests");
        pendingBtn.setToggleGroup(statusToggleGroup);
        pendingBtn.setFocusTraversable(false);

        ToggleButton acceptedBtn = new ToggleButton("Accepted Requests");
        acceptedBtn.setToggleGroup(statusToggleGroup);
        acceptedBtn.setFocusTraversable(false);

        // Set default selected buttons based on current filter states
        if ("Orphanage".equals(currentCategoryFilter)) orphanageBtn.setSelected(true);
        else if ("Old Age Home".equals(currentCategoryFilter)) oldAgeBtn.setSelected(true);

        if ("All".equals(currentStatusFilter)) allBtn.setSelected(true);
        else if ("Pending Verification".equals(currentStatusFilter)) pendingBtn.setSelected(true);
        else if ("Verified".equals(currentStatusFilter)) acceptedBtn.setSelected(true);


        // Set actions for Category Buttons
        orphanageBtn.setOnAction(e -> {
            currentCategoryFilter = "Orphanage";
            displayRequests();
        });
        oldAgeBtn.setOnAction(e -> {
            currentCategoryFilter = "Old Age Home";
            displayRequests();
        });

        // Set actions for Status Buttons
        allBtn.setOnAction(e -> {
            currentStatusFilter = "All";
            displayRequests();
        });
        pendingBtn.setOnAction(e -> {
            currentStatusFilter = "Pending Verification";
            displayRequests();
        });
        acceptedBtn.setOnAction(e -> {
            currentStatusFilter = "Verified";
            displayRequests();
        });

        tabBox.getChildren().addAll(allBtn, pendingBtn, acceptedBtn);

        cardGrid = new GridPane();
        cardGrid.setHgap(30);
        cardGrid.setVgap(40);
        cardGrid.setPadding(new Insets(20));
        cardGrid.setAlignment(Pos.TOP_CENTER);

        ScrollPane scrollPane = new ScrollPane(cardGrid);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");
        VBox.setVgrow(scrollPane, Priority.ALWAYS);

        displayRequests(); // Initial display of requests based on current filters

        root.getChildren().addAll(headingBox, categoryBox, tabBox, scrollPane);

        return root;
    }

    // --- createCard Method (FIXES 1 & 2: acceptBtn/rejectBtn scope) ---
    private VBox createCard(String orgId, String Orgname, String City, String OrgType, String ngoID, String Status, AtomicBoolean isRegistered) {
        Label nameLabel = new Label(Orgname);
        nameLabel.setFont(Font.font("Arial", 16));
        nameLabel.setStyle("-fx-font-weight: bold;");

        Label addressLabel = new Label("📍 " + City);
        addressLabel.setTextFill(Color.GRAY);

        Label typeLabel = new Label("Type: " + OrgType);
        typeLabel.setTextFill(Color.GRAY);

        Label NGOID = new Label("NGO ID: " + (ngoID != null && !ngoID.isEmpty() ? ngoID : "N/A"));
        NGOID.setTextFill(Color.GRAY);

        Label statusLabel = new Label("• " + Status);
        if (Status != null) {
            String lowerStatus = Status.toLowerCase();
            if (lowerStatus.contains("verified") || lowerStatus.contains("accepted")) {
                statusLabel.setTextFill(Color.GREEN);
            } else if (lowerStatus.contains("pending")) {
                statusLabel.setTextFill(Color.ORANGE);
            } else { // For "Documents Missing", "Rejected", or any other status
                statusLabel.setTextFill(Color.RED);
            }
        } else {
            statusLabel.setTextFill(Color.GRAY); // Default color if status is null
        }

        Label registeredLabel = new Label("Registered on NGO Darpan: " + (isRegistered.get() ? "Yes" : "No"));
        registeredLabel.setTextFill(isRegistered.get() ? Color.DARKGREEN : Color.DARKRED);

        HBox btnBox = new HBox(10);
        btnBox.setAlignment(Pos.CENTER_RIGHT);

        // Declare buttons at the top of the method for correct scope (FIX 1 & 2)
        Button acceptBtn = new Button("Accept");
        Button rejectBtn = new Button("Reject");

        acceptBtn.setStyle("-fx-background-color: #2ca530ff;\r\n" +
                "    -fx-text-fill: white;\r\n" +
                "    -fx-background-radius: 6;\r\n" +
                "    -fx-padding: 6 16;\r\n" +
                "    -fx-font-size: 13px;\r\n" +
                "    -fx-cursor: hand;");

        acceptBtn.setOnAction(e -> {
    System.out.println("Accepted " + Orgname + " (ID: " + orgId + ")");
    statusLabel.setText("• Verified");
    statusLabel.setTextFill(Color.GREEN);
    acceptBtn.setDisable(true);
    rejectBtn.setDisable(true);

    Map<String, Object> updates = new HashMap<>();
    updates.put("Status", "Verified");
    updates.put("isRegistered", true);

    new Thread(() -> {
        try {
            initialization.updateDocumentFields("Organization", orgId, updates);
            Platform.runLater(() -> {
                showAlert(Alert.AlertType.INFORMATION, "Update Success",
                        "Status updated", "The organization '" + Orgname + "' has been accepted.");

                // ✅ Refresh the UI to move it to the "Accepted Requests" tab
                refreshOrganizationData();
            });
        } catch (Exception ex) {
            ex.printStackTrace();
            Platform.runLater(() -> {
                showAlert(Alert.AlertType.ERROR, "Update Failed",
                        "Database Error", "Failed to accept " + Orgname + ": " + ex.getMessage());
                acceptBtn.setDisable(false);
                rejectBtn.setDisable(false);
            });
        }
    }).start();
});



        rejectBtn.setStyle("-fx-background-color: #c73b31ff;\r\n" +
                "    -fx-text-fill: white;\r\n" +
                "    -fx-background-radius: 6;\r\n" +
                "    -fx-padding: 6 16;\r\n" +
                "    -fx-font-size: 13px;\r\n" +
                "    -fx-cursor: hand;");
      // Inside RequestUI.java, within createCard method, inside rejectBtn.setOnAction

rejectBtn.setOnAction(e -> {
    System.out.println("Rejected " + Orgname + " (ID: " + orgId + ")"); // Already there, good for ID check
    // --- NEW: Confirmation Alert for Reject ---
    Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
    confirmAlert.setTitle("Confirm Rejection");
    confirmAlert.setHeaderText("Are you sure you want to reject this request?");
    confirmAlert.setContentText("This action will delete the request for '" + Orgname + "' from the database."); // Clarify action
    
    confirmAlert.showAndWait().ifPresent(response -> {
        if (response == ButtonType.OK) {
            // User confirmed rejection, proceed with deletion
            statusLabel.setText("• Rejected");
            statusLabel.setTextFill(Color.RED);
            acceptBtn.setDisable(true);
            rejectBtn.setDisable(true);

            new Thread(() -> { // Run Firestore deletion in background thread
                try {
                    initialization.deleteDocument("Organization", orgId); // Call the delete method
                    Platform.runLater(() -> {
                        showAlert(Alert.AlertType.INFORMATION, "Deletion Success",
                                "Request Deleted", "The request for '" + Orgname + "' has been rejected and deleted.");
                        refreshOrganizationData(); // Refresh the entire list after deletion
                    });
                } catch (Exception ex) {
                    ex.printStackTrace(); // This will print the full stack trace if deletion fails
                    Platform.runLater(() -> {
                        showAlert(Alert.AlertType.ERROR, "Deletion Failed",
                                "Database Error", "Failed to delete " + Orgname + ": " + ex.getMessage() + "\nCheck console for details."); // Inform user to check console
                        // Re-enable buttons if deletion failed
                        acceptBtn.setDisable(false);
                        rejectBtn.setDisable(false);
                    });
                }
            }).start();
        } else {
            System.out.println("Rejection cancelled for " + Orgname);
        }
    });
});

        // Only show Accept/Reject buttons if status is Pending
        if ("Pending Verification".equalsIgnoreCase(Status)) {
            btnBox.getChildren().addAll(acceptBtn, rejectBtn);
        } else {
            Label actionCompletedLabel = new Label("Action: " + Status);
            actionCompletedLabel.setFont(Font.font("Arial", 12));
            actionCompletedLabel.setTextFill(Color.DARKGRAY);
            btnBox.getChildren().add(actionCompletedLabel);
        }

        VBox card = new VBox(10, nameLabel, typeLabel, addressLabel, NGOID, registeredLabel, statusLabel, new Spacer(),
                btnBox);
        card.setPadding(new Insets(15));
        card.setStyle(
                "-fx-background-color: #ffffff; -fx-border-color: #e0e0e0; -fx-background-radius: 8; -fx-border-radius: 8;");
        card.setPrefWidth(300);
        card.setMinHeight(200);
        card.setEffect(new javafx.scene.effect.DropShadow(5, Color.rgb(200, 200, 200, 0.3)));

        return card;
    }

    // Displays requests based on the fetched data and current filters
    void displayRequests() {
        cardGrid.getChildren().clear(); // Clear existing cards

        if (getdatalist == null || getdatalist.isEmpty()) {
            Label noDataLabel = new Label("No organization requests found.");
            noDataLabel.setFont(Font.font("Arial", 16));
            cardGrid.add(noDataLabel, 0, 0);
            return;
        }

        int col = 0;
        int row = 0;
        boolean cardsAdded = false;

        for (QueryDocumentSnapshot document : getdatalist) {
            String orgId = document.getId();
            String orgName = document.getString("Orgname");
            String city = document.getString("City");
            String organizationType = document.getString("Organazation Type");
            String ngoID = document.getString("NGO ID");
            String status = document.getString("Status") != null ? document.getString("Status") : "Pending Verification";
            Boolean isRegisterBoolean = document.getBoolean("isRegistered");
            AtomicBoolean isRegistered = new AtomicBoolean(isRegisterBoolean != null ? isRegisterBoolean : false);


            // --- Apply category filter ---
            boolean matchesCategory = currentCategoryFilter.equals("All") || currentCategoryFilter.equals(organizationType);

            // --- Apply status filter (FIX: Use equalsIgnoreCase for status comparison) ---
            boolean matchesStatus = currentStatusFilter.equals("All") || currentStatusFilter.equalsIgnoreCase(status); // FIX HERE!

            if (matchesCategory && matchesStatus) {
                VBox card = createCard(orgId, orgName, city, organizationType, ngoID, status, isRegistered);
                cardGrid.add(card, col, row);
                cardsAdded = true;

                col++;
                if (col == 3) {
                    col = 0;
                    row++;
                }
            }
        }

        if (!cardsAdded) {
            Label noFilteredDataLabel = new Label("No requests matching current filters.");
            noFilteredDataLabel.setFont(Font.font("Arial", 16));
            noFilteredDataLabel.setTextFill(Color.GRAY);
            cardGrid.add(noFilteredDataLabel, 0, 0);
        }
    }

    private void styleButton(Button btn) {
        btn.setPrefWidth(200);
        btn.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        btn.setStyle("-fx-background-color: #000000ff; -fx-text-fill: white;");
    }

    private void applySidebarStyles(VBox sidebar) {
        sidebar.setStyle("-fx-background-color: #060707ff;" +
                "-fx-background-radius: 0 10px 10px 0;");
    }

    private void showAlert(Alert.AlertType type, String title, String header, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.showAndWait();
    }
    
    private void initLogin() {
        LoginPage loginPage = new LoginPage();
        loginPage.setLoginPageStage(RequestStage);
        try {
            loginPage.start(RequestStage);
            LoginPageScene = RequestStage.getScene(); // Get the scene after it's set by LoginPage.start
            loginPage.setLoginPageScene(LoginPageScene);
        } catch (Exception e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Login Error", "Failed to load login page", e.getMessage());
        }
    }

    private static class Spacer extends Region {
        public Spacer() {
            VBox.setVgrow(this, Priority.ALWAYS);
        }
    }
}