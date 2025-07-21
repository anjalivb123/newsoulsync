//package com.pranjal.Home;
package com.meshminds.View;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.effect.DropShadow;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class DashBoard {

    public VBox createDashboard() {



        VBox dashboardRoot = new VBox(20); // Main container with spacing
        dashboardRoot.setPadding(new Insets(30));
        dashboardRoot.setStyle("-fx-background-color: #f0f2f5;"); // Light background for the dashboard

        // 1. Welcome Header
        Label welcomeLabel = new Label("Welcome Admin!");
        welcomeLabel.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        welcomeLabel.setTextFill(Color.web("#333333"));

        Label overviewLabel = new Label("Here's an overview of your requests and activities.");
        overviewLabel.setFont(Font.font("Arial", 16));
        overviewLabel.setTextFill(Color.web("#666666"));

        VBox headerBox = new VBox(5, welcomeLabel, overviewLabel);
        headerBox.setAlignment(Pos.TOP_LEFT);
        headerBox.setPadding(new Insets(0, 0, 20, 0)); // Padding at the bottom of the header

        // 2. Key Metrics (Summary Cards)
        HBox metricsRow = new HBox(20); // Spacing between metric cards
        metricsRow.setAlignment(Pos.CENTER_LEFT);
        metricsRow.getChildren().addAll(
                createMetricCard("Total Orphanages", "1,250", "↑ 10%", "#4CAF50"),
                createMetricCard("Total Old Age Homes", "875", "↑ 8%", "#2196F3"),
                createMetricCard("Pending Requests", "124", "↓ 5%", "#FFC107"),
                createMetricCard("Total Volunteers", "5,300", "↑ 12%", "#9C27B0"),
                createMetricCard("Donations Received", "$123,456", "↑ 15%", "#FF5722")
        );

        // 3. Performance Chart (e.g., Monthly Registrations)
        VBox performanceChart = createChartCard("Monthly Registrations", createBarChart());

        // 4. Conversions Chart (e.g., Request Status Distribution)
        VBox statusDistributionChart = createChartCard("Request Status Distribution", createPieChart());

        // 5. Geographical Data (Placeholder for Registrations by City/Region)
        VBox geoDataCard = createGenericCard("Registrations by Region", "Map visualization placeholder.", Color.web("#ffffff"));

        // 6. Recent Activities/Top Pages
        VBox recentActivityCard = createGenericCard("Recent Activities", "List of recent requests and updates.", Color.web("#ffffff"));

        // Combine charts and other sections into a grid for better layout
        GridPane mainGrid = new GridPane();
        mainGrid.setHgap(20);
        mainGrid.setVgap(20);
        mainGrid.setPadding(new Insets(20, 0, 0, 0)); // Padding at the top of the grid

        // Add elements to the grid
        mainGrid.add(performanceChart, 0, 0); // Col 0, Row 0
        mainGrid.add(statusDistributionChart, 1, 0); // Col 1, Row 0
        mainGrid.add(geoDataCard, 0, 1); // Col 0, Row 1
        mainGrid.add(recentActivityCard, 1, 1); // Col 1, Row 1

        // Ensure charts expand
        GridPane.setHgrow(performanceChart, Priority.ALWAYS);
        GridPane.setHgrow(statusDistributionChart, Priority.ALWAYS);
        GridPane.setHgrow(geoDataCard, Priority.ALWAYS);
        GridPane.setHgrow(recentActivityCard, Priority.ALWAYS);

        GridPane.setVgrow(performanceChart, Priority.ALWAYS);
        GridPane.setVgrow(statusDistributionChart, Priority.ALWAYS);
        GridPane.setVgrow(geoDataCard, Priority.ALWAYS);
        GridPane.setVgrow(recentActivityCard, Priority.ALWAYS);


        dashboardRoot.getChildren().addAll(headerBox, metricsRow, mainGrid);

        return dashboardRoot;
    }

    /**
     * Creates a styled card for displaying a single metric.
     *
     * @param title The title of the metric (e.g., "Total Orphanages").
     * @param value The main value of the metric (e.g., "1,250").
     * @param trend The trend indicator (e.g., "↑ 10%").
     * @param color The accent color for the card.
     * @return A VBox representing the metric card.
     */
    private VBox createMetricCard(String title, String value, String trend, String color) {
        VBox card = new VBox(5);
        card.setPadding(new Insets(15));
        card.setPrefWidth(200); // Fixed width for metric cards
        card.setAlignment(Pos.CENTER_LEFT);
        card.setBackground(new Background(new BackgroundFill(Color.WHITE, new CornerRadii(8), Insets.EMPTY)));
        card.setEffect(new DropShadow(5, Color.rgb(0, 0, 0, 0.1))); // Subtle shadow

        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
        titleLabel.setTextFill(Color.web("#666666"));

        Label valueLabel = new Label(value);
        valueLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        valueLabel.setTextFill(Color.web("#333333"));

        Label trendLabel = new Label(trend);
        trendLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 12));
        trendLabel.setTextFill(Color.web(color)); // Use the accent color for trend

        card.getChildren().addAll(titleLabel, valueLabel, trendLabel);
        return card;
    }

    /**
     * Creates a generic card for charts or other content blocks.
     *
     * @param title The title of the card.
     * @param contentNode The Node (e.g., Chart) to place inside the card.
     * @return A VBox representing the chart card.
     */
    private VBox createChartCard(String title, Node contentNode) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(20));
        card.setBackground(new Background(new BackgroundFill(Color.WHITE, new CornerRadii(8), Insets.EMPTY)));
        card.setEffect(new DropShadow(5, Color.rgb(0, 0, 0, 0.1)));

        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        titleLabel.setTextFill(Color.web("#333333"));

        card.getChildren().addAll(titleLabel, contentNode);
        VBox.setVgrow(contentNode, Priority.ALWAYS); // Allow chart to grow vertically
        return card;
    }

    /**
     * Creates a generic card with a title and a simple text message.
     * Useful for placeholder sections like maps or recent activity lists.
     *
     * @param title The title of the card.
     * @param message The message to display inside the card.
     * @param bgColor The background color of the card.
     * @return A VBox representing the generic card.
     */
    private VBox createGenericCard(String title, String message, Color bgColor) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(20));
        card.setBackground(new Background(new BackgroundFill(bgColor, new CornerRadii(8), Insets.EMPTY)));
        card.setEffect(new DropShadow(5, Color.rgb(0, 0, 0, 0.1)));
        card.setAlignment(Pos.CENTER); // Center content for placeholders

        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        titleLabel.setTextFill(Color.web("#333333"));

        Label messageLabel = new Label(message);
        messageLabel.setFont(Font.font("Arial", 14));
        messageLabel.setTextFill(Color.web("#666666"));
        messageLabel.setAlignment(Pos.CENTER);

        card.getChildren().addAll(titleLabel, messageLabel);
        VBox.setVgrow(messageLabel, Priority.ALWAYS); // Allow message to grow
        return card;
    }

    /**
     * Creates a sample BarChart for monthly registrations.
     *
     * @return A BarChart node.
     */
    private BarChart<String, Number> createBarChart() {
        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();
        BarChart<String, Number> barChart = new BarChart<>(xAxis, yAxis);
        barChart.setTitle("Monthly Registrations");
        barChart.setLegendVisible(false); // Hide legend if only one series

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Registrations");
        series.getData().add(new XYChart.Data<>("Jan", 200));
        series.getData().add(new XYChart.Data<>("Feb", 220));
        series.getData().add(new XYChart.Data<>("Mar", 180));
        series.getData().add(new XYChart.Data<>("Apr", 250));
        series.getData().add(new XYChart.Data<>("May", 210));
        series.getData().add(new XYChart.Data<>("Jun", 280));
        series.getData().add(new XYChart.Data<>("Jul", 230));
        series.getData().add(new XYChart.Data<>("Aug", 260));
        series.getData().add(new XYChart.Data<>("Sep", 240));
        series.getData().add(new XYChart.Data<>("Oct", 270));
        series.getData().add(new XYChart.Data<>("Nov", 290));
        series.getData().add(new XYChart.Data<>("Dec", 300));

        barChart.getData().add(series);
        barChart.setPrefHeight(250); // Set preferred height for the chart

          // Change bar color to baby pink
        // This requires iterating through the series data and applying style to each bar
        for (XYChart.Series<String, Number> s : barChart.getData()) {
            for (XYChart.Data<String, Number> data : s.getData()) {
                // Set the style for the node (the bar itself)
                data.getNode().setStyle("-fx-bar-fill: #F4C2C2;"); // Baby pink hex code
            }
        }

        // Optional: Style bars (requires CSS or looking up chart nodes)
        // For simplicity, default styling is used here.

        return barChart;
    }

    /**
     * Creates a sample PieChart for request status distribution.
     *
     * @return A PieChart node.
     */
    private PieChart createPieChart() {
        PieChart pieChart = new PieChart();
        pieChart.setTitle("Request Status Distribution");
        pieChart.setLabelsVisible(true); // Show labels for each slice
        pieChart.setLegendVisible(true); // Show legend for slices

        pieChart.getData().addAll(
                new PieChart.Data("Verified", 60),
                new PieChart.Data("Pending Verification", 25),
                new PieChart.Data("Documents Missing", 15)
        );
        pieChart.setPrefHeight(250); // Set preferred height for the chart


        // Assign data and set custom colors for each slice
        // PieChart.Data verifiedData = new PieChart.Data("Verified", 60);
        // verifiedData.getNode().setStyle("-fx-pie-color: #90EE90;"); // Light Green for Verified

        // PieChart.Data pendingData = new PieChart.Data("Pending Verification", 25);
        // pendingData.getNode().setStyle("-fx-pie-color: #FFD700;"); // Gold for Pending

        // PieChart.Data missingData = new PieChart.Data("Documents Missing", 15);
        // missingData.getNode().setStyle("-fx-pie-color: #FF6347;"); // Tomato for Documents Missing

        // pieChart.getData().addAll(verifiedData, pendingData, missingData);
        // pieChart.setPrefHeight(250); 

        // Optional: Custom colors for slices (can be done via CSS or programmatically)
        // For simplicity, default colors are used here.

        return pieChart;
    }
       




//         VBox dashboardRoot = new VBox(20);
//         dashboardRoot.setPadding(new Insets(20));
//         dashboardRoot.setStyle("-fx-background-color: #f4f6f8;");

//         // Header
//         Label title = new Label("Dashboard Overview");
//         title.setFont(Font.font("Arial", FontWeight.BOLD, 24));

//         // 4 Summary Cards
//         HBox cards = new HBox(20);
//         cards.setAlignment(Pos.CENTER);

//         cards.getChildren().addAll(
//                 createStatCard("Registered Orphanages", "5", "#ffffff"),
//                 createStatCard("Registered Old Age Homes", "5", "#ffffff"),
//                 createStatCard("Total Count of Orphans", "1036", "#ffffff"),
//                 createStatCard("Total Count of Elderly People", "1036", "#ffffff"));

//         Text text = new Text("Last Five Years Data");
//         text.setFont(Font.font("Arial", FontWeight.BOLD, 20));

//                  VBox chart = barChart();

//     //     // Bar Chart (Histogram)
//     //     CategoryAxis xAxis = new CategoryAxis();
//     //     xAxis.setLabel("Year");

//     //     NumberAxis yAxis = new NumberAxis();
//     //     yAxis.setLabel("Count");

//     //     // Create BarChart
//     // BarChart<String, Number> barChart = new BarChart<>(xAxis, yAxis);
//     // barChart.setTitle("Count vs Year");
//     // barChart.setLegendVisible(true);

//     //   // Dummy Data for Year vs Count
//     // XYChart.Series<String, Number> series1 = new XYChart.Series<>();
//     // series1.setName("Revenue");
//     // series1.getData().add(new XYChart.Data<>("2018", 15000));
//     // series1.getData().add(new XYChart.Data<>("2019", 18000));
//     // series1.getData().add(new XYChart.Data<>("2020", 22000));
//     // series1.getData().add(new XYChart.Data<>("2021", 28000));
//     // series1.getData().add(new XYChart.Data<>("2022", 37000));
//     // series1.getData().add(new XYChart.Data<>("2023", 45000));

//     // XYChart.Series<String, Number> series2 = new XYChart.Series<>();
//     // series2.setName("Forecast");
//     // series2.getData().add(new XYChart.Data<>("2018", 16000));
//     // series2.getData().add(new XYChart.Data<>("2019", 17500));
//     // series2.getData().add(new XYChart.Data<>("2020", 20000));
//     // series2.getData().add(new XYChart.Data<>("2021", 30000));
//     // series2.getData().add(new XYChart.Data<>("2022", 35000));
//     // series2.getData().add(new XYChart.Data<>("2023", 47000));

//     // // Add series to chart
//     // barChart.getData().addAll(series1, series2);

//     // // Style the bars after scene is set (CSS won't work until nodes are drawn)
//     // barChart.setCategoryGap(20);
//     // barChart.setBarGap(5);


//     //  VBox chartContainer = new VBox(barChart);
//     // chartContainer.setStyle("-fx-padding: 20;");

//     // // Add color styles after rendering (must be called after chart is displayed)
//     // barChart.getData().forEach(series -> {
//     //     for (XYChart.Data<String, Number> data : series.getData()) {
//     //         Node node = data.getNode();
//     //         if (node != null) {
//     //             if (series.getName().equals("Revenue")) {
//     //                 node.setStyle("-fx-bar-fill: deepskyblue;");
//     //             } else {
//     //                 node.setStyle("-fx-bar-fill: pink;");
//     //             }
//     //         }
//     //     }
//     // });

//         // BarChart<String, Number> barChart = new BarChart<>(xAxis, yAxis);
//         // barChart.setTitle("Last 5 Years Data");
//         // barChart.setLegendVisible(false);
//         // barChart.setPrefHeight(300);

//         // XYChart.Series<String, Number> series = new XYChart.Series<>();
//         // series.getData().add(new XYChart.Data<>("2019", 600));
//         // series.getData().add(new XYChart.Data<>("2020", 700));
//         // series.getData().add(new XYChart.Data<>("2021", 800));
//         // series.getData().add(new XYChart.Data<>("2022", 900));
//         // series.getData().add(new XYChart.Data<>("2023", 1036));

//         // chartContainer.getData().add(series1);
//         //chartContainer.getUserData().add(series1);

//         dashboardRoot.getChildren().addAll(title, cards,text, chart);
//         return dashboardRoot;
//     }


//     //method to create barChart
//     private VBox barChart() {
//     // Define X-axis as CategoryAxis (for years)
//     CategoryAxis xAxis = new CategoryAxis();
//     xAxis.setLabel("Year");

//     // Define Y-axis as NumberAxis (for count)
//     NumberAxis yAxis = new NumberAxis();
//     yAxis.setLabel("Count");

//     // Create BarChart
//     BarChart<String, Number> barChart = new BarChart<>(xAxis, yAxis);
//     barChart.setTitle("Count vs Year");
//     barChart.setLegendVisible(true);

//     // Dummy Data for Year vs Count
//     XYChart.Series<String, Number> series1 = new XYChart.Series<>();
//     series1.setName("Orphanage");
//     // series1.getData().add(new XYChart.Data<>("2018", 15000));
//     series1.getData().add(new XYChart.Data<>("2020", 18000));
//     series1.getData().add(new XYChart.Data<>("2021", 22000));
//     series1.getData().add(new XYChart.Data<>("2022", 28000));
//     series1.getData().add(new XYChart.Data<>("2023", 37000));
//     series1.getData().add(new XYChart.Data<>("2024", 45000));

//     XYChart.Series<String, Number> series2 = new XYChart.Series<>();
//     series2.setName("Old Age Home");
//     // series2.getData().add(new XYChart.Data<>("2018", 16000));
//     series2.getData().add(new XYChart.Data<>("2020", 17500));
//     series2.getData().add(new XYChart.Data<>("2021", 20000));
//     series2.getData().add(new XYChart.Data<>("2022", 30000));
//     series2.getData().add(new XYChart.Data<>("2023", 35000));
//     series2.getData().add(new XYChart.Data<>("2024", 47000));

//     // Add series to chart
//     barChart.getData().addAll(series1, series2);

//     // Style the bars after scene is set (CSS won't work until nodes are drawn)
//     barChart.setCategoryGap(20);
//     barChart.setBarGap(5);

//     // Wrap chart inside VBox
//     VBox chartContainer = new VBox(barChart);
//     chartContainer.setStyle("-fx-padding: 20;");

//     // Add color styles after rendering (must be called after chart is displayed)
//     barChart.getData().forEach(series -> {
//         for (XYChart.Data<String, Number> data : series.getData()) {
//             Node node = data.getNode();
//             if (node != null) {
//                 if (series.getName().equals("Old Age Home")) {
//                     node.setStyle("-fx-bar-fill: deepskyblue;");
//                 } else {
//                     node.setStyle("-fx-bar-fill: pink;");
//                 }
//             }
//         }
//     });

//     return chartContainer;
// }

//     // Method to create individual card
//     private VBox createStatCard(String title, String value, String bgColor) {
//         VBox card = new VBox(5);
//         card.setPadding(new Insets(15));
//         card.setAlignment(Pos.CENTER_LEFT);
//         card.setPrefSize(200, 100);
//         card.setStyle("-fx-background-color: " + bgColor
//                 + "; -fx-background-radius: 10; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 4, 0, 2, 2);");

//         Label titleLabel = new Label(title);
//         titleLabel.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 14));
//         titleLabel.setTextFill(Color.GRAY);

//         Label valueLabel = new Label(value);
//         valueLabel.setFont(Font.font("Arial", FontWeight.BOLD, 28));
//         valueLabel.setTextFill(Color.DARKCYAN);

//         card.getChildren().addAll(titleLabel, valueLabel);
//         return card;
//     }

//    public VBox createSetting(){
//     return null;
    
//    }


 public VBox createSetting() {
        VBox root = new VBox();
        root.setSpacing(20);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #ecececff;"); // Baby pink background

        Label title = new Label("Settings");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        title.setTextFill(Color.BLACK);

        TabPane tabPane = new TabPane();
        tabPane.setTabMinWidth(150);
        tabPane.setTabMinHeight(40);
        tabPane.setStyle("-fx-background-color: #fff0f5;"); // Light pink tabs

        // Orphanage Tab
        Tab orphanageTab = new Tab("Orphanage Settings");
        orphanageTab.setContent(createOrphanageContent());
        orphanageTab.setClosable(false);

        // Old Age Home Tab
        Tab oldAgeTab = new Tab("Old Age Home Settings");
        oldAgeTab.setContent(createOldAgeContent());
        oldAgeTab.setClosable(false);

        tabPane.getTabs().addAll(orphanageTab, oldAgeTab);

        root.getChildren().addAll(title, tabPane);

        return root;
    }

    private VBox createOrphanageContent() {
        VBox orphanageBox = new VBox(40);
        orphanageBox.setPadding(new Insets(15));
        orphanageBox.setStyle("-fx-background-color: #fff5fa; -fx-border-color: #fce5e8ff; -fx-border-radius: 5;");

        orphanageBox.getChildren().addAll(
            createSettingItem("Manage Categories"),
            createSettingItem("Add/Edit Facilities"),
            createSettingItem("Upload Rules/Guidelines"),
            createSettingItem("Set Default Capacity"),
            createSettingItem("Assign Admin Roles"),
            createSettingItem("View Approval Requests")
        );

        return orphanageBox;
    }

    private VBox createOldAgeContent() {
        VBox oldAgeBox = new VBox(40);
        oldAgeBox.setPadding(new Insets(15));
        oldAgeBox.setStyle("-fx-background-color: #fff5fa; -fx-border-color: #fce5e8ff; -fx-border-radius: 5;");

        oldAgeBox.getChildren().addAll(
            createSettingItem("Manage Services"),
            createSettingItem("Add/Edit Facilities"),
            createSettingItem("Upload Medical Info"),
            createSettingItem("Set Default Capacity"),
            createSettingItem("Assign Caretakers"),
            createSettingItem("Review Requests")
        );

        return oldAgeBox;
    }

    private HBox createSettingItem(String labelText) {
        HBox box = new HBox(90);
        Label label = new Label(labelText);
        label.setFont(Font.font("Arial", FontWeight.MEDIUM, 16));
        Button editBtn = new Button("Edit");
        editBtn.setAlignment(Pos.BASELINE_LEFT);
        editBtn.setStyle("-fx-background-color: #cfcacbff; -fx-text-fill: black;");

        box.getChildren().addAll(label, editBtn);
        return box;
    }
}











