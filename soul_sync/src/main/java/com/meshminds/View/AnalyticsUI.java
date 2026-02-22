package com.meshminds.View;

import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.meshminds.Configuration.Initialization;
import com.meshminds.Controller.Dataservice;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.StackedBarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.control.Separator;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.stream.Collectors;

public class AnalyticsUI {

    private Dataservice initialization = new Dataservice();
    private VBox mainAnalyticsContainer; // Container to hold all dynamically loaded charts/summaries

    public VBox createAnalyticsPage() {
        VBox root = new VBox(20);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.TOP_CENTER);
        root.setStyle("-fx-background-color: #f0f2f5;"); // Light background for analytics page

        Label title = new Label("Analytics Dashboard");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        title.setTextFill(Color.web("#333333"));

        Label subtitle = new Label("Comprehensive Insights from Your Data");
        subtitle.setFont(Font.font("Arial", 16));
        subtitle.setTextFill(Color.GRAY);

        Button refreshButton = new Button("Refresh Data");
        refreshButton.setStyle("-fx-background-color: #007bff; -fx-text-fill: white; -fx-background-radius: 5px; -fx-padding: 8 15; -fx-cursor: hand;");
        refreshButton.setOnAction(e -> loadAndDisplayAnalytics());
        VBox.setMargin(refreshButton, new Insets(10, 0, 0, 0));

        mainAnalyticsContainer = new VBox(30); // Container for dynamically loaded content (charts, summaries)
        mainAnalyticsContainer.setAlignment(Pos.TOP_CENTER);
        VBox.setVgrow(mainAnalyticsContainer, Priority.ALWAYS); // Allow it to grow

        root.getChildren().addAll(title, subtitle, refreshButton, mainAnalyticsContainer);

        loadAndDisplayAnalytics(); // Initial load when page is created

        return root;
    }

    // --- Method to handle all data fetching and UI updates ---
    private void loadAndDisplayAnalytics() {
        mainAnalyticsContainer.getChildren().clear(); // Clear previous charts/summaries

        ProgressIndicator progress = new ProgressIndicator();
        Label loadingLabel = new Label("Loading data...");
        VBox loadingBox = new VBox(10, progress, loadingLabel);
        loadingBox.setAlignment(Pos.CENTER);
        mainAnalyticsContainer.getChildren().add(loadingBox);

        Thread dataFetchThread = new Thread(() -> {
            try {
                // --- Fetch data from all relevant collections ---
                System.out.println("Fetching data for analytics...");
                List<QueryDocumentSnapshot> organizations = initialization.getAllData("Organization");
                List<QueryDocumentSnapshot> events = initialization.getAllData("Orphanage Event Details");
                List<QueryDocumentSnapshot> admissions = initialization.getAllData("Admission");
                System.out.println("Fetched " + organizations.size() + " organizations, " + events.size() + " events, " + admissions.size() + " admissions.");

                // --- Process Organization data ---
                System.out.println("Processing Organization data...");
                Map<String, Long> orgTypeCounts = organizations.stream()
                        .collect(Collectors.groupingBy(
                                doc -> {
                                    String type = doc.getString("Organazation Type");
                                    System.out.println("Org ID: " + doc.getId() + ", Type: " + type); // DEBUG: Check actual type
                                    return type != null ? type : "Unknown Type";
                                },
                                Collectors.counting()
                        ));
                System.out.println("Org Type Counts: " + orgTypeCounts); // DEBUG: Verify map content

                Map<String, Long> requestStatusCounts = organizations.stream()
                        .collect(Collectors.groupingBy(
                                doc -> {
                                    String status = doc.getString("Status");
                                    System.out.println("Org ID: " + doc.getId() + ", Status: " + status); // DEBUG: Check actual status
                                    return status != null ? status : "Unknown Status";
                                },
                                Collectors.counting()
                        ));
                System.out.println("Request Status Counts: " + requestStatusCounts); // DEBUG: Verify map content
                
                Map<String, Map<String, Long>> statusByTypeCounts = organizations.stream()
                    .collect(Collectors.groupingBy(
                        doc -> doc.getString("Organazation Type") != null ? doc.getString("Organazation Type") : "Unknown Type",
                        Collectors.groupingBy(
                            doc -> doc.getString("Status") != null ? doc.getString("Status") : "Unknown Status",
                            Collectors.counting()
                        )
                    ));
                    System.out.println("Status by Type Counts: " + statusByTypeCounts); // DEBUG: Verify map content
                    
                Map<String, Long> orgCityCounts = organizations.stream()
                        .collect(Collectors.groupingBy(
                                doc -> doc.getString("City") != null ? doc.getString("City") : "Unknown City",
                                Collectors.counting()
                        ));
                System.out.println("Org City Counts: " + orgCityCounts); // DEBUG: Verify map content
                
                // --- Process Events data ---
                System.out.println("Processing Events data...");
                Map<String, Long> eventCategoryCounts = events.stream()
                        .collect(Collectors.groupingBy(
                                doc -> doc.getString("category") != null ? doc.getString("category") : "Unknown Category",
                                Collectors.counting()
                        ));
                System.out.println("Event Category Counts: " + eventCategoryCounts); // DEBUG: Verify map content
                
                Map<String, Long> eventLocationCounts = events.stream()
                        .collect(Collectors.groupingBy(
                                doc -> doc.getString("location") != null ? doc.getString("location") : "Unknown Location",
                                Collectors.counting()
                        ));
                System.out.println("Event Location Counts: " + eventLocationCounts); // DEBUG: Verify map content
                
                double totalPotentialEntryFees = events.stream()
                    .mapToDouble(doc -> {
                        try {
                            String entryFeeStr = doc.getString("entryFess"); // "entryFess" as string
                            double fee = 0.0;
                            if (entryFeeStr != null && !entryFeeStr.isEmpty()) {
                                fee = Double.parseDouble(entryFeeStr);
                            }
                            System.out.println("Event ID: " + doc.getId() + ", entryFess: " + entryFeeStr + ", Parsed: " + fee); // DEBUG: Check parsing
                            return fee;
                        } catch (NumberFormatException e) {
                            System.err.println("Warning: Could not parse entryFess for event: " + doc.getId() + " - " + doc.getString("entryFess") + " - " + e.getMessage());
                            return 0.0;
                        }
                    })
                    .sum();
                System.out.println("Total Potential Entry Fees: " + totalPotentialEntryFees); // DEBUG: Verify sum

                // --- Process Admission data ---
                System.out.println("Processing Admission data...");
                Map<String, Long> admissionGenderCounts = admissions.stream()
                        .collect(Collectors.groupingBy(
                                doc -> doc.getString("Gender") != null ? doc.getString("Gender") : "Unknown Gender",
                                Collectors.counting()
                        ));
                System.out.println("Admission Gender Counts: " + admissionGenderCounts); // DEBUG: Verify map content
                
                Map<String, Long> admissionBloodGroupCounts = admissions.stream()
                        .collect(Collectors.groupingBy(
                                doc -> doc.getString("Blood Group") != null ? doc.getString("Blood Group") : "Unknown Blood Group",
                                Collectors.counting()
                        ));
                System.out.println("Admission Blood Group Counts: " + admissionBloodGroupCounts); // DEBUG: Verify map content

                // Update UI on JavaFX Application Thread
                Platform.runLater(() -> {
                    mainAnalyticsContainer.getChildren().clear(); // Clear loading indicator

                    if (organizations.isEmpty() && events.isEmpty() && admissions.isEmpty()) {
                        Label noDataLabel = new Label("No data found across all collections for analytics.");
                        noDataLabel.setFont(Font.font("Arial", 16));
                        noDataLabel.setTextFill(Color.DARKRED);
                        mainAnalyticsContainer.getChildren().add(noDataLabel);
                    } else {
                        // Add charts and summaries for Organizations
                        mainAnalyticsContainer.getChildren().add(createSectionHeader("Organization Insights"));
                        if (!organizations.isEmpty()) {
                            mainAnalyticsContainer.getChildren().add(createTypeDistributionChart(orgTypeCounts));
                            mainAnalyticsContainer.getChildren().add(createStatusDistributionChart(requestStatusCounts));
                            mainAnalyticsContainer.getChildren().add(createStatusByTypeStackedBarChart(statusByTypeCounts));
                            mainAnalyticsContainer.getChildren().add(createTopCitiesBarChart(orgCityCounts));
                        } else {
                             mainAnalyticsContainer.getChildren().add(new Label("No Organization data available."));
                        }
                        
                        // Add charts and summaries for Events
                        mainAnalyticsContainer.getChildren().add(createSectionHeader("Event Insights"));
                        if (!events.isEmpty()) {
                            mainAnalyticsContainer.getChildren().add(createEventCategoryChart(eventCategoryCounts));
                            mainAnalyticsContainer.getChildren().add(createEventLocationChart(eventLocationCounts));
                            mainAnalyticsContainer.getChildren().add(createSummaryStatsEvents(events.size(), totalPotentialEntryFees));
                        } else {
                            mainAnalyticsContainer.getChildren().add(new Label("No Event data available."));
                        }
                        
                        // Add charts and summaries for Admissions
                        mainAnalyticsContainer.getChildren().add(createSectionHeader("Admission Insights"));
                        if (!admissions.isEmpty()) {
                            mainAnalyticsContainer.getChildren().add(createAdmissionGenderChart(admissionGenderCounts));
                            mainAnalyticsContainer.getChildren().add(createAdmissionBloodGroupChart(admissionBloodGroupCounts));
                            mainAnalyticsContainer.getChildren().add(createSummaryStatsAdmissions(admissions.size()));
                        } else {
                            mainAnalyticsContainer.getChildren().add(new Label("No Admission data available."));
                        }
                        
                        // Overall Summary at the very bottom
                        mainAnalyticsContainer.getChildren().add(createSectionHeader("Overall Summary"));
                        mainAnalyticsContainer.getChildren().add(createSummaryStatsOverall(organizations.size(), events.size(), admissions.size(), orgTypeCounts, requestStatusCounts, totalPotentialEntryFees));
                    }
                });

            } catch (Exception e) {
                e.printStackTrace();
                Platform.runLater(() -> {
                    mainAnalyticsContainer.getChildren().clear(); // Clear loading indicator
                    Label errorLabel = new Label("Failed to load analytics data: " + e.getMessage());
                    errorLabel.setFont(Font.font("Arial", 16));
                    errorLabel.setTextFill(Color.RED);
                    mainAnalyticsContainer.getChildren().add(errorLabel);
                });
            }
        });
        dataFetchThread.setDaemon(true); 
        dataFetchThread.start();
    }

    // --- Helper for consistent section headers in analytics ---
    private VBox createSectionHeader(String title) {
        VBox headerBox = new VBox(5);
        Label headerLabel = new Label(title);
        headerLabel.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        headerLabel.setTextFill(Color.web("#333333"));
        headerBox.getChildren().addAll(headerLabel, new Separator());
        VBox.setMargin(headerBox, new Insets(30, 0, 10, 0)); // Top margin for sections
        return headerBox;
    }


    // --- Chart Creation Methods (Existing) ---

    private PieChart createTypeDistributionChart(Map<String, Long> typeCounts) {
        PieChart pieChart = new PieChart();
        pieChart.setTitle("Organization Type Distribution");
        
        typeCounts.forEach((type, count) -> {
            pieChart.getData().add(new PieChart.Data(type + " (" + count + ")", count));
        });

        pieChart.setPrefSize(400, 300);
        pieChart.setLabelsVisible(true);
        VBox.setMargin(pieChart, new Insets(20, 0, 0, 0));
        return pieChart;
    }

    private BarChart<String, Number> createStatusDistributionChart(Map<String, Long> statusCounts) {
        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();
        BarChart<String, Number> barChart = new BarChart<>(xAxis, yAxis);
        barChart.setTitle("Request Status Distribution");
        xAxis.setLabel("Status");
        yAxis.setLabel("Count");

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Request Counts");
        statusCounts.forEach((status, count) -> {
            series.getData().add(new XYChart.Data<>(status, count));
        });
        barChart.getData().add(series);

        barChart.setPrefSize(600, 400);
        barChart.setLegendVisible(false);
        VBox.setMargin(barChart, new Insets(20, 0, 0, 0));
        return barChart;
    }

    private StackedBarChart<String, Number> createStatusByTypeStackedBarChart(Map<String, Map<String, Long>> statusByTypeCounts) {
        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();
        StackedBarChart<String, Number> stackedBarChart = new StackedBarChart<>(xAxis, yAxis);
        stackedBarChart.setTitle("Request Status by Organization Type");
        xAxis.setLabel("Organization Type");
        yAxis.setLabel("Count");
        stackedBarChart.setCategoryGap(50);

        XYChart.Series<String, Number> pendingSeries = new XYChart.Series<>();
        pendingSeries.setName("Pending Verification");
        XYChart.Series<String, Number> verifiedSeries = new XYChart.Series<>();
        verifiedSeries.setName("Verified");
        XYChart.Series<String, Number> rejectedSeries = new XYChart.Series<>();
        rejectedSeries.setName("Rejected/Other");

        List<String> categories = statusByTypeCounts.keySet().stream().sorted().collect(Collectors.toList());
        
        for (String type : categories) {
            Map<String, Long> statusMap = statusByTypeCounts.get(type);
            pendingSeries.getData().add(new XYChart.Data<>(type, statusMap.getOrDefault("Pending Verification", 0L)));
            verifiedSeries.getData().add(new XYChart.Data<>(type, statusMap.getOrDefault("Verified", 0L) + statusMap.getOrDefault("Accepted", 0L)));
            long otherStatusCount = statusMap.entrySet().stream()
                                    .filter(entry -> !entry.getKey().equals("Pending Verification") && 
                                                     !entry.getKey().equals("Verified") &&
                                                     !entry.getKey().equals("Accepted"))
                                    .mapToLong(Map.Entry::getValue).sum();
            rejectedSeries.getData().add(new XYChart.Data<>(type, otherStatusCount));
        }

        stackedBarChart.getData().addAll(pendingSeries, verifiedSeries, rejectedSeries);

        stackedBarChart.setPrefSize(700, 450);
        VBox.setMargin(stackedBarChart, new Insets(20, 0, 0, 0));
        return stackedBarChart;
    }

    private BarChart<String, Number> createTopCitiesBarChart(Map<String, Long> cityCounts) {
        List<Map.Entry<String, Long>> sortedCities = cityCounts.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(5)
                .collect(Collectors.toList());

        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();
        BarChart<String, Number> barChart = new BarChart<>(xAxis, yAxis);
        barChart.setTitle("Top 5 Cities by Organizations");
        xAxis.setLabel("City");
        yAxis.setLabel("Number of Organizations");

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Organizations per City");
        sortedCities.forEach(entry -> series.getData().add(new XYChart.Data<>(entry.getKey(), entry.getValue())));
        barChart.getData().add(series);

        barChart.setPrefSize(600, 400);
        barChart.setLegendVisible(false);
        VBox.setMargin(barChart, new Insets(20, 0, 0, 0));
        return barChart;
    }

    // --- NEW CHART: Event Categories Distribution ---
    private PieChart createEventCategoryChart(Map<String, Long> categoryCounts) {
        PieChart pieChart = new PieChart();
        pieChart.setTitle("Event Category Distribution");
        categoryCounts.forEach((category, count) -> {
            pieChart.getData().add(new PieChart.Data(category + " (" + count + ")", count));
        });
        pieChart.setPrefSize(400, 300);
        pieChart.setLabelsVisible(true);
        VBox.setMargin(pieChart, new Insets(20, 0, 0, 0));
        return pieChart;
    }

    // --- NEW CHART: Event Locations Distribution ---
    private BarChart<String, Number> createEventLocationChart(Map<String, Long> locationCounts) {
        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();
        BarChart<String, Number> barChart = new BarChart<>(xAxis, yAxis);
        barChart.setTitle("Events by Location");
        xAxis.setLabel("Location");
        yAxis.setLabel("Number of Events");

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        locationCounts.forEach((location, count) -> {
            series.getData().add(new XYChart.Data<>(location, count));
        });
        barChart.getData().add(series);

        barChart.setPrefSize(600, 400);
        barChart.setLegendVisible(false);
        VBox.setMargin(barChart, new Insets(20, 0, 0, 0));
        return barChart;
    }

    // --- NEW CHART: Admission Gender Distribution ---
    private PieChart createAdmissionGenderChart(Map<String, Long> genderCounts) {
        PieChart pieChart = new PieChart();
        pieChart.setTitle("Admission Gender Distribution");
        genderCounts.forEach((gender, count) -> {
            pieChart.getData().add(new PieChart.Data(gender + " (" + count + ")", count));
        });
        pieChart.setPrefSize(400, 300);
        pieChart.setLabelsVisible(true);
        VBox.setMargin(pieChart, new Insets(20, 0, 0, 0));
        return pieChart;
    }

    // --- NEW CHART: Admission Blood Group Distribution ---
    private BarChart<String, Number> createAdmissionBloodGroupChart(Map<String, Long> bloodGroupCounts) {
        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();
        BarChart<String, Number> barChart = new BarChart<>(xAxis, yAxis);
        barChart.setTitle("Admission Blood Group Distribution");
        xAxis.setLabel("Blood Group");
        yAxis.setLabel("Number of Admissions");

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        bloodGroupCounts.forEach((bloodGroup, count) -> {
            series.getData().add(new XYChart.Data<>(bloodGroup, count));
        });
        barChart.getData().add(series);

        barChart.setPrefSize(600, 400);
        barChart.setLegendVisible(false);
        VBox.setMargin(barChart, new Insets(20, 0, 0, 0));
        return barChart;
    }

    // --- Summary Statistics Methods (Existing and New) ---

    // Overall Summary Stats
    private VBox createSummaryStatsOverall(int totalOrgs, int totalEvents, int totalAdmissions, Map<String, Long> typeCounts, Map<String, Long> statusCounts, double totalPotentialEntryFees) {
        VBox summaryBox = new VBox(10);
        summaryBox.setPadding(new Insets(15));
        summaryBox.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 8px; -fx-border-radius: 8px; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 10, 0, 0, 2);");
        summaryBox.setMaxWidth(600);

        Label heading = new Label("Overall Application Summary");
        heading.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        heading.setTextFill(Color.web("#333333"));

        summaryBox.getChildren().addAll(heading, new Separator());

        summaryBox.getChildren().add(createSummaryRow("Total Organizations Registered", String.valueOf(totalOrgs)));
        summaryBox.getChildren().add(createSummaryRow("Orphanages", String.valueOf(typeCounts.getOrDefault("Orphanage", 0L))));
        summaryBox.getChildren().add(createSummaryRow("Old Age Homes", String.valueOf(typeCounts.getOrDefault("Old Age Home", 0L))));
        summaryBox.getChildren().add(new Separator());

        summaryBox.getChildren().add(createSummaryRow("Requests Pending Verification", String.valueOf(statusCounts.getOrDefault("Pending Verification", 0L))));
        summaryBox.getChildren().add(createSummaryRow("Requests Verified/Accepted", String.valueOf(statusCounts.getOrDefault("Verified", 0L) + statusCounts.getOrDefault("Accepted", 0L))));
        summaryBox.getChildren().add(createSummaryRow("Requests Rejected/Other", String.valueOf(totalOrgs - statusCounts.getOrDefault("Pending Verification", 0L) - statusCounts.getOrDefault("Verified", 0L) - statusCounts.getOrDefault("Accepted", 0L))));
        summaryBox.getChildren().add(new Separator());

        summaryBox.getChildren().add(createSummaryRow("Total Events Recorded", String.valueOf(totalEvents)));
        summaryBox.getChildren().add(createSummaryRow("Total Potential Event Revenue", "₹" + String.format("%,.2f", totalPotentialEntryFees)));
        summaryBox.getChildren().add(new Separator());

        summaryBox.getChildren().add(createSummaryRow("Total Admissions Recorded", String.valueOf(totalAdmissions)));


        VBox.setMargin(summaryBox, new Insets(20, 0, 0, 0));
        return summaryBox;
    }

    // Summary Stats for Events Section
    private VBox createSummaryStatsEvents(int totalEvents, double totalPotentialEntryFees) {
        VBox summaryBox = new VBox(10);
        summaryBox.setPadding(new Insets(15));
        summaryBox.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 8px; -fx-border-radius: 8px; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 10, 0, 0, 2);");
        summaryBox.setMaxWidth(600);
        Label heading = new Label("Event Overview");
        heading.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        heading.setTextFill(Color.web("#333333"));
        summaryBox.getChildren().addAll(heading, new Separator());
        summaryBox.getChildren().add(createSummaryRow("Total Events", String.valueOf(totalEvents)));
        summaryBox.getChildren().add(createSummaryRow("Estimated Total Revenue", "₹" + String.format("%,.2f", totalPotentialEntryFees)));
        VBox.setMargin(summaryBox, new Insets(20, 0, 0, 0));
        return summaryBox;
    }

    // Summary Stats for Admissions Section
    private VBox createSummaryStatsAdmissions(int totalAdmissions) {
        VBox summaryBox = new VBox(10);
        summaryBox.setPadding(new Insets(15));
        summaryBox.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 8px; -fx-border-radius: 8px; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 10, 0, 0, 2);");
        summaryBox.setMaxWidth(600);
        Label heading = new Label("Admission Overview");
        heading.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        heading.setTextFill(Color.web("#333333"));
        summaryBox.getChildren().addAll(heading, new Separator());
        summaryBox.getChildren().add(createSummaryRow("Total Admissions", String.valueOf(totalAdmissions)));
        VBox.setMargin(summaryBox, new Insets(20, 0, 0, 0));
        return summaryBox;
    }


    private HBox createSummaryRow(String labelText, String valueText) {
        HBox row = new HBox();
        Label label = new Label(labelText);
        label.setFont(Font.font("Arial", 14));
        label.setTextFill(Color.web("#444444"));
        
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label value = new Label(valueText);
        value.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        value.setTextFill(Color.web("#333333"));
        
        row.getChildren().addAll(label, spacer, value);
        return row;
    }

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
            //createSettingItem("Set Default Capacity"),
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