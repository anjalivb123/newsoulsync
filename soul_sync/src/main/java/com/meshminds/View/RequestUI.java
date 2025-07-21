// package com.pranjal.Home;

// import javafx.application.Application;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Scene;
// import javafx.scene.control.*;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.text.Font;
// import javafx.stage.Stage;

// public class RequestUI extends Application {

//     @Override
//     public void start(Stage primaryStage) {
//         VBox root = new VBox(10);
//         root.setPadding(new Insets(20));

//         // Title
//         Label title = new Label("Request Management");
//         title.setFont(Font.font("Arial", 24));
//         Label subtitle = new Label("Manage orphanage and old age home registration requests");
//         subtitle.setFont(Font.font("Arial", 14));
//         subtitle.setTextFill(Color.GRAY);

//         VBox headingBox = new VBox(5, title, subtitle);

//         // Tab Buttons
//         HBox tabBox = new HBox(10);
//         ToggleGroup toggleGroup = new ToggleGroup();
//         ToggleButton allBtn = new ToggleButton("All Requests");
//         ToggleButton pendingBtn = new ToggleButton("Pending Requests");
//         ToggleButton acceptedBtn = new ToggleButton("Accepted Requests");

//         allBtn.setToggleGroup(toggleGroup);
//         pendingBtn.setToggleGroup(toggleGroup);
//         acceptedBtn.setToggleGroup(toggleGroup);
//         allBtn.setSelected(true);

//         tabBox.getChildren().addAll(allBtn, pendingBtn, acceptedBtn);

//         // Cards Layout
//         GridPane cardGrid = new GridPane();
//         cardGrid.setHgap(20);
//         cardGrid.setVgap(20);
//         cardGrid.setPadding(new Insets(10));

//         // Sample card data
//         String[][] data = {
//                 {"Sunshine Orphanage", "123 Oak Street, Springfield, IL 62701", "Verified"},
//                 {"Hope Children’s Home", "456 Pine Avenue, Chicago, IL 60614", "Pending Verification"},
//                 {"Golden Years Care Home", "789 Maple Drive, Peoria, IL 61814", "Verified"},
//                 {"Little Angels Orphanage", "321 Elm Street, Rockford, IL 61107", "Pending Verification"},
//                 {"Peaceful Senior Living", "654 Cedar Lane, Aurora, IL 60508", "Documents Missing"},
//                 {"Rainbow Children’s Center", "987 Birch Road, Joliet, IL 60435", "Verified"}
//         };

//         // Generate Cards
//         for (int i = 0; i < data.length; i++) {
//             VBox card = createCard(data[i][0], data[i][1], data[i][2]);
//             int col = i % 3;
//             int row = i / 3;
//             cardGrid.add(card, col, row);
//         }

//         root.getChildren().addAll(headingBox, tabBox, cardGrid);

//         Scene scene = new Scene(root, 1000, 700);
//         primaryStage.setScene(scene);
//         primaryStage.setTitle("Request Management");
//         primaryStage.show();
//     }

//     private VBox createCard(String name, String address, String status) {
//         Label nameLabel = new Label(name);
//         nameLabel.setFont(Font.font("Arial", 16));
//         nameLabel.setStyle("-fx-font-weight: bold;");

//         Label addressLabel = new Label("📍 " + address);
//         addressLabel.setTextFill(Color.GRAY);

//         Label statusLabel = new Label("• " + status);
//         if (status.toLowerCase().contains("verified")) {
//             statusLabel.setTextFill(Color.GREEN);
//         } else if (status.toLowerCase().contains("pending")) {
//             statusLabel.setTextFill(Color.ORANGE);
//         } else {
//             statusLabel.setTextFill(Color.RED);
//         }

//         HBox btnBox = new HBox(10);
//         btnBox.setAlignment(Pos.CENTER_RIGHT);

//         Button acceptBtn = new Button("Accept");
//         Button rejectBtn = new Button("Reject");
//         btnBox.getChildren().addAll(acceptBtn, rejectBtn);

//         VBox card = new VBox(8, nameLabel, addressLabel, statusLabel, btnBox);
//         card.setPadding(new Insets(15));
//         card.setStyle("-fx-background-color: #ffffff; -fx-border-color: #e0e0e0; -fx-background-radius: 8; -fx-border-radius: 8;");
//         card.setPrefWidth(280);
//         card.setEffect(new javafx.scene.effect.DropShadow(5, Color.rgb(200, 200, 200, 0.3)));

//         return card;
//     }

// }

// package com.pranjal.Home;

package com.meshminds.View;
import com.meshminds.View.DashBoard;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class RequestUI extends Application {

    private GridPane cardGrid;
    private BorderPane bp;
    // DashBoard dash = new DashBoard();

    // Sample data for orphanages
    private final String[][] orphanageData = {
            { "Shishu MAndir", "123 Sinhgad Street, Pune, India", "Pending Verification" },
            { "Anandashram", "456 Rajwada, Delhi, India", "Pending Verification" },
            { "Vasalya Bhavan", "789 Garden Nagar, Banglore, India", "Verified" },
            { "Nirmalashram", "321 Bandra, Mumbai, India", "Pending Verification" },
    };

    // Sample data for old age homes
    private final String[][] oldAgeHomeData = {
            { "Shanti Niketan", "789 PCMC, Pune, India", "Verified" },
            { "Peaceful Senior Living", "654 UB City , Banglore, India", "Documents Missing" },
            { "Elder Nest", "432 Anna Street, Chennai, India", "Pending Verification" }
    };

    @Override
    public void start(Stage primaryStage) {

        // VBox root = new VBox(20);
        // root.setPadding(new Insets(20));

        // class where you created createSidebar()

        bp = new BorderPane();
        bp.setLeft(createSidebar());
        bp.setCenter(createUI());

        // Title
        // Label title = new Label("Request Management");
        // title.setFont(Font.font("Arial", 24));
        // Label subtitle = new Label("Manage orphanage and old age home registration requests");
        // subtitle.setFont(Font.font("Arial", 14));
        // subtitle.setTextFill(Color.GRAY);

        //VBox headingBox = new VBox(20, title, subtitle);

        // HBox categoryBox = new HBox(15); // spacing between buttons
        // categoryBox.setPadding(new Insets(10, 0, 10, 0));

       
       
        // ToggleGroup categoryToggle = new ToggleGroup();

        // ToggleButton orphanageBtn = new ToggleButton("Orphanage");
        // orphanageBtn.setToggleGroup(categoryToggle);
        // orphanageBtn.setFocusTraversable(false);
        // orphanageBtn.setSelected(true); // default selected

        // ToggleButton oldAgeBtn = new ToggleButton("Old Age Home");
        // oldAgeBtn.setToggleGroup(categoryToggle);
        // oldAgeBtn.setFocusTraversable(false);



        // Optional Styling
        // String commonStyle = "-fx-font-size: 14px; -fx-background-radius: 8; -fx-padding: 6 14;";
        // orphanageBtn.setStyle(commonStyle);
        // oldAgeBtn.setStyle(commonStyle);

        //categoryBox.getChildren().addAll(orphanageBtn, oldAgeBtn);

        // HBox categyBox = new HBox(20, orphanageBtn, oldAgeBtn);
        // categyBox.setPadding(new Insets(10, 0, 10, 0));
        // // HBox hb = new HBox(30); // method returns HBox with buttons
        // root.getChildren().add(categyBox);

        // Tab Buttons
        // HBox tabBox = new HBox(30);
        // ToggleGroup toggleGroup = new ToggleGroup();
        // ToggleButton allBtn = new ToggleButton("All Requests");
        // allBtn.setFocusTraversable(false);
        // ToggleButton pendingBtn = new ToggleButton("Pending Requests");
        // pendingBtn.setFocusTraversable(false);
        // ToggleButton acceptedBtn = new ToggleButton("Accepted Requests");
        // acceptedBtn.setFocusTraversable(false);

        // allBtn.setToggleGroup(toggleGroup);
        // pendingBtn.setToggleGroup(toggleGroup);
        // acceptedBtn.setToggleGroup(toggleGroup);
        // allBtn.setSelected(true);

        // tabBox.getChildren().addAll(allBtn, pendingBtn, acceptedBtn);

        // Cards Layout
        // GridPane cardGrid = new GridPane();
        // cardGrid = new GridPane();
        // cardGrid.setHgap(30);
        // cardGrid.setVgap(40);
        // cardGrid.setPadding(new Insets(20));

        // // Sample card data
        // String[][] data = {
        //         { "Shishu MAndir", "123 Oak Street, Springfield, IL 62701", "Verified" },
        //         { "Anandashram", "456 Pine Avenue, Chicago, IL 60614", "Pending Verification" },
        //         { "Vasalya Bhavan", "789 Maple Drive, Peoria, IL 61814", "Verified" },
        //         { "Nirmalashram", "321 Elm Street, Rockford, IL 61107", "Pending Verification" },
        //         { "BalGruh", "654 Cedar Lane, Aurora, IL 60508", "Documents Missing" },
        //         { "Premalay", "987 Birch Road, Joliet, IL 60435", "Verified" }
        // };

        // // Generate Cards
        // for (int i = 0; i < data.length; i++) {
        //     VBox card = createCard(data[i][0], data[i][1], data[i][2]);
        //     int col = i % 3;
        //     int row = i / 3;
        //     cardGrid.add(card, col, row);
        // }

        //root.getChildren().addAll(headingBox, categoryBox, tabBox, cardGrid);

        // VBox vb = new VBox(10);
        // vb.setPadding(new Insets(20));

        // ... add headingBox, tabBox, cardGrid ...

        //bp.setCenter(root);

        // Set actions to switch between requests
        // displayRequests(orphanageData);
        // orphanageBtn.setOnAction(e -> displayRequests(orphanageData));
        // oldAgeBtn.setOnAction(e -> displayRequests(oldAgeHomeData));

        Scene scene = new Scene(bp, 1000, 700);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Request Management");
        primaryStage.show();
    }

    private VBox createUI() {

        VBox root = new VBox(20);
        root.setPadding(new Insets(20));

        Label title = new Label("Request Management");
        title.setFont(Font.font("Arial", 24));
        Label subtitle = new Label("Manage orphanage and old age home registration requests");
        subtitle.setFont(Font.font("Arial", 14));
        subtitle.setTextFill(Color.GRAY);

        VBox headingBox = new VBox(20, title, subtitle);

        HBox categoryBox = new HBox(15); // spacing between buttons
        categoryBox.setPadding(new Insets(10, 0, 10, 0));

        ToggleGroup categoryToggle = new ToggleGroup();

        ToggleButton orphanageBtn = new ToggleButton("Orphanage");
        orphanageBtn.setToggleGroup(categoryToggle);
        orphanageBtn.setFocusTraversable(false);
        orphanageBtn.setSelected(true); // default selected
        orphanageBtn.setOnAction(e ->{
            displayRequests(orphanageData);
        });

        ToggleButton oldAgeBtn = new ToggleButton("Old Age Home");
        oldAgeBtn.setToggleGroup(categoryToggle);
        orphanageBtn.setFocusTraversable(false);
        orphanageBtn.setSelected(true); // default selected
        orphanageBtn.setOnAction(e ->{
            displayRequests(oldAgeHomeData);
        });


        // Optional Styling
        String commonStyle = "-fx-font-size: 14px; -fx-background-radius: 8; -fx-padding: 6 14;";
        orphanageBtn.setStyle(commonStyle);
        oldAgeBtn.setStyle(commonStyle);

        categoryBox.getChildren().addAll(orphanageBtn, oldAgeBtn);

        HBox categyBox = new HBox(20, orphanageBtn, oldAgeBtn);
        categyBox.setPadding(new Insets(10, 0, 10, 0));
        // HBox hb = new HBox(30); // method returns HBox with buttons
        root.getChildren().add(categyBox);

        ToggleGroup categryToggle = new ToggleGroup();

        ToggleButton orphanagBtn = new ToggleButton("Orphanage");
        orphanagBtn.setToggleGroup(categryToggle);
        orphanagBtn.setFocusTraversable(false);
        orphanagBtn.setSelected(true); // default selected

        ToggleButton oldAgBtn = new ToggleButton("Old Age Home");
        oldAgBtn.setToggleGroup(categryToggle);

        
        // // Set actions to switch between requests
        // displayRequests(orphanageData);
        // orphanagBtn.setOnAction(e -> displayRequests(orphanageData));
        // oldAgBtn.setOnAction(e -> displayRequests(oldAgeHomeData));


        // Tab Buttons
        HBox tabBox = new HBox(30);
        ToggleGroup toggleGroup = new ToggleGroup();
        ToggleButton allBtn = new ToggleButton("All Requests");
        allBtn.setFocusTraversable(false);
        ToggleButton pendingBtn = new ToggleButton("Pending Requests");
        pendingBtn.setFocusTraversable(false);
        ToggleButton acceptedBtn = new ToggleButton("Accepted Requests");
        acceptedBtn.setFocusTraversable(false);

        allBtn.setToggleGroup(toggleGroup);
        pendingBtn.setToggleGroup(toggleGroup);
        acceptedBtn.setToggleGroup(toggleGroup);
        allBtn.setSelected(true);

        tabBox.getChildren().addAll(allBtn, pendingBtn, acceptedBtn);

        // Cards Layout
        // GridPane cardGrid = new GridPane();
        cardGrid = new GridPane();
        cardGrid.setHgap(30);
        cardGrid.setVgap(40);
        cardGrid.setPadding(new Insets(20));

        // Sample card data
        String[][] data = {
                { "Shishu MAndir", "123 Oak Street, Springfield, IL 62701", "Verified" },
                { "Anandashram", "456 Pine Avenue, Chicago, IL 60614", "Pending Verification" },
                { "Vasalya Bhavan", "789 Maple Drive, Peoria, IL 61814", "Verified" },
                { "Nirmalashram", "321 Elm Street, Rockford, IL 61107", "Pending Verification" },
                { "BalGruh", "654 Cedar Lane, Aurora, IL 60508", "Documents Missing" },
                { "Premalay", "987 Birch Road, Joliet, IL 60435", "Verified" }
        };

        // Generate Cards
        for (int i = 0; i < data.length; i++) {
            VBox card = createCard(data[i][0], data[i][1], data[i][2]);
            int col = i % 3;
            int row = i / 3;
            cardGrid.add(card, col, row);
        }

        root.getChildren().addAll(headingBox, categoryBox, tabBox, cardGrid);

          // Set actions to switch between requests
        displayRequests(orphanageData);
        orphanagBtn.setOnAction(e -> displayRequests(orphanageData));
        oldAgBtn.setOnAction(e -> displayRequests(oldAgeHomeData));



        return root;
        
    }



    private VBox createCard(String name, String address, String status) {
        Label nameLabel = new Label(name);
        nameLabel.setFont(Font.font("Arial", 16));
        nameLabel.setStyle("-fx-font-weight: bold;");

        Label addressLabel = new Label("📍 " + address);
        addressLabel.setTextFill(Color.GRAY);

        Label statusLabel = new Label("• " + status);
        if (status.toLowerCase().contains("verified")) {
            statusLabel.setTextFill(Color.GREEN);
        } else if (status.toLowerCase().contains("pending")) {
            statusLabel.setTextFill(Color.ORANGE);
        } else {
            statusLabel.setTextFill(Color.RED);
        }

        HBox btnBox = new HBox(10);
        btnBox.setAlignment(Pos.CENTER_RIGHT);

        Button acceptBtn = new Button("Accept");
        acceptBtn.setStyle("-fx-background-color: #2ca530ff;\r\n" +
                "    -fx-text-fill: white;\r\n" +
                "    -fx-background-radius: 6;\r\n" +
                "    -fx-padding: 6 16;\r\n" +
                "    -fx-font-size: 13px;\r\n" +
                "    -fx-cursor: hand;");
        Button rejectBtn = new Button("Reject");
        rejectBtn.setStyle("-fx-background-color: #c73b31ff;\r\n" +
                "    -fx-text-fill: white;\r\n" +
                "    -fx-background-radius: 6;\r\n" +
                "    -fx-padding: 6 16;\r\n" +
                "    -fx-font-size: 13px;\r\n" +
                "    -fx-cursor: hand;");
        btnBox.getChildren().addAll(acceptBtn, rejectBtn);

        VBox card = new VBox(15, nameLabel, addressLabel, statusLabel, btnBox);
        card.setPadding(new Insets(15));
        card.setStyle(
                "-fx-background-color: #ffffff; -fx-border-color: #e0e0e0; -fx-background-radius: 8; -fx-border-radius: 8;");
        card.setPrefWidth(300);
        card.setEffect(new javafx.scene.effect.DropShadow(5, Color.rgb(200, 200, 200, 0.3)));

        return card;
    }

    void displayRequests(String[][] data) {
        cardGrid.getChildren().clear();
        for (int i = 0; i < data.length; i++) {
            VBox card = createCard(data[i][0], data[i][1], data[i][2]);
            int col = i % 3;
            int row = i / 3;
            cardGrid.add(card, col, row);
        }
    }

    // import javafx.geometry.Insets;
    // import javafx.geometry.Pos;
    // import javafx.scene.Scene;
    // import javafx.scene.control.Label;
    // import javafx.scene.layout.*;
    // import javafx.scene.paint.Color;
    // import javafx.scene.text.Font;
    // import javafx.stage.Stage;

    public VBox createSidebar() {
        VBox sidebar = new VBox(60);
        sidebar.setPadding(new Insets(30, 20, 20, 20));
        applySidebarStyles(sidebar);
        sidebar.setPrefWidth(260);
        //sidebar.setStyle("-fx-background-color: #292929ff;");

        Label welcome = new Label("Welcome Admin");
        welcome.setTextFill(Color.WHITE);
        welcome.setFont(Font.font("Arial",FontWeight.BOLD, 24));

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

        // ⬇️ Sidebar Navigation Events
        dashboardBtn.setOnAction(e -> {
            DashBoard dash = new DashBoard();
            bp.setCenter(dash.createDashboard());  // 👈 Navigate to dashboard
        });

        manageBtn.setOnAction(e ->{
            RequestUI rui = new RequestUI();
            bp.setCenter(rui.createUI());
        });

        settingsBtn.setOnAction(e -> {
            DashBoard db = new DashBoard();
            bp.setCenter(db.createSetting());
        });

        // VBox menuItems = new VBox(20);
        // menuItems.setPadding(new Insets(20, 0, 0, 0));
        // Label lb = new Label();
        // applyNavItemStyles(lb);
        // menuItems.getChildren().addAll(
        //         createSidebarItem("Dashboard", "🏠", null),
        //         createSidebarItem("Management", "🛠️", null),
        //         createSidebarItem("Analytics", "📈", null),
        //         createSidebarItem("Settings", "⚙️", null),
        //         createSidebarItem("LogOut", null, null)
        // );

        sidebar.getChildren().addAll(welcome, dashboardBtn,analyticsBtn,manageBtn,settingsBtn,logoutBtn);
        return sidebar;
    }

    private void styleButton(Button btn) {
        btn.setPrefWidth(200);
        btn.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        btn.setStyle("-fx-background-color: #000000ff; -fx-text-fill: white;");
    }
     
    //-fx-background-color: #393E46;
    // public VBox createSidebar() {
    // VBox sidebar = new VBox(30); // spacing between items
    // sidebar.setPadding(new Insets(30, 10, 10, 20));
    // sidebar.setPrefWidth(230);
    // sidebar.setStyle("-fx-background-color: #000000;"); // Black background

    // // Title
    // Label welcome = new Label("Welcome Admin");
    // welcome.setTextFill(Color.WHITE);
    // welcome.setFont(Font.font("Arial", 20));

    // // Menu items
    // VBox menuItems = new VBox(40);
    // menuItems.setPadding(new Insets(40, 0, 0, 0));

    // DashBoard dash = new DashBoard();
    // //dash.getDashboardPage();

    // menuItems.getChildren().addAll(
    // createSidebarItem("Dashboard", "🏠", () ->
    // bp.setCenter(dash.getDashboardPage())),
    // createSidebarItem("Management", "🛠️", () ->
    // bp.setCenter(dash.getDashboardPage())),
    // createSidebarItem("Analytics", "📈", () ->
    // bp.setCenter(dash.getDashboardPage())),
    // createSidebarItem("Settings", "⚙️", () ->
    // bp.setCenter(dash.getDashboardPage())),
    // createSidebarItem("Logout", "", () -> System.exit(0)) // or navigate to login
    // );

    // sidebar.getChildren().addAll(welcome, menuItems);
    // return sidebar;
    // }

    private HBox createSidebarItem(String text, String emoji, Runnable onClick) {
        // Label iconPlaceholder = new Label("🔹"); // Use emoji or image icon if needed
        // iconPlaceholder.setTextFill(Color.WHITE);
        // iconPlaceholder.setFont(Font.font(24));

        Label iconLabel = new Label(emoji);
        iconLabel.setTextFill(Color.WHITE);
        iconLabel.setFont(Font.font(20));

        Label label = new Label(text);
        label.setTextFill(Color.WHITE);
        label.setFont(Font.font("Arial", 18));

        HBox item = new HBox(10, iconLabel, label);
        item.setAlignment(Pos.CENTER_LEFT);

        item.setOnMouseClicked(e -> onClick.run()); // Add click event
        item.setStyle("-fx-cursor: hand;");
        return item;
    }

    // private HBox createSidebarItem(String text, String emoji, Runnable onClick) {
    // Label iconLabel = new Label(emoji);
    // iconLabel.setTextFill(Color.WHITE);
    // iconLabel.setFont(Font.font(20));

    // Label label = new Label(text);
    // label.setTextFill(Color.WHITE);
    // label.setFont(Font.font("Arial", 18));

    // HBox item = new HBox(10, iconLabel, label);
    // item.setAlignment(Pos.CENTER_LEFT);

    // item.setOnMouseClicked(e -> onClick.run()); // Add click event
    // item.setStyle("-fx-cursor: hand;"); // Makes it look clickable

    // return item;
    // }

    // private HBox createSidebarItem(String text, String emoji, Runnable onClick) {
    // Label iconLabel = new Label(emoji);
    // iconLabel.setTextFill(Color.WHITE);
    // iconLabel.setFont(Font.font(20));

    // Label label = new Label(text);
    // label.setTextFill(Color.WHITE);
    // label.setFont(Font.font("Arial", 18));

    // HBox item = new HBox(10, iconLabel, label);
    // item.setAlignment(Pos.CENTER_LEFT);
    // item.setPadding(new Insets(10));

    // item.setOnMouseClicked(event -> onClick.run());

    // return item;
    // }

    // public void start(Stage stage) {
    // BorderPane root = new BorderPane();
    // root.setLeft(createSidebar());

    // Scene scene = new Scene(root, 800, 600);
    // stage.setScene(scene);
    // stage.setTitle("Admin Sidebar UI");
    // stage.show();
    // }

    private VBox createDashboardPage() {
        DashBoard dash = new DashBoard();
        VBox box = new VBox(new Label("📊 Dashboard Page"));
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(40));
        return box;
    }

    // private VBox createManagementPage() {
    // VBox box = new VBox(new Label("🛠️ Management Page"));
    // box.setAlignment(Pos.CENTER);
    // box.setPadding(new Insets(40));
    // return box;
    // }

    // private VBox createAnalyticsPage() {
    // VBox box = new VBox(new Label("📈 Analytics Page"));
    // box.setAlignment(Pos.CENTER);
    // box.setPadding(new Insets(40));
    // return box;
    // }

    // private VBox createSettingsPage() {
    // VBox box = new VBox(new Label("⚙️ Settings Page"));
    // box.setAlignment(Pos.CENTER);
    // box.setPadding(new Insets(40));
    // return box;
    // }

    private void applySidebarStyles(VBox sidebar) {
        sidebar.setStyle("-fx-background-color: #060707ff;" + // Black background
                "-fx-background-radius: 0 10px 10px 0;"); // Rounded right corners
    }

    private void applyNavItemStyles(Label label) {
        label.setFont(Font.font("System", 16)); // Default system font, 16px
        label.setTextFill(Color.WHITE);
        label.setPadding(new Insets(8, 15, 8, 15));
        label.setStyle("-fx-background-radius: 8px;");
        // Add hover effect using event handlers
        label.setOnMouseEntered(e -> label.setStyle("-fx-background-color: #374151; -fx-background-radius: 8px;"));
        label.setOnMouseExited(e -> label.setStyle("-fx-background-color: transparent; -fx-background-radius: 8px;"));
    }

}
