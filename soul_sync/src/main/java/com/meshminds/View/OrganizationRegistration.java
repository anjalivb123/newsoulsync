package com.meshminds.View;

import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutionException;

import com.google.cloud.firestore.Firestore;
import com.meshminds.Configuration.Initialization;
import com.meshminds.Controller.Dataservice;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

// ... (package and imports remain unchanged)

public class OrganizationRegistration {
    private String LogoImage;
    static String mail;
    private final String bucket = "apibinding-80db1.firebasestorage.app";
    private static final String STORAGE_PATH = "Organization/";

    Scene OrgScene, LoginPageScene;
    Stage OrgStage;
    Map<String, Object> data = new HashMap<>();

    public static Firestore db;

    public void setOrgScene(Scene orgScene) {
        OrgScene = orgScene;
    }

    public void setOrgStage(Stage orgStage) {
        OrgStage = orgStage;
    }

    ScrollPane createScene(Runnable back) {

        // Header Section
        Text tx = new Text("Register Organisation");
        tx.setFont(Font.font("Arial", FontWeight.NORMAL, 28));
        tx.setFill(Color.BLACK);

        Image ig1 = null;
        try {
            ig1 = new Image("assets\\Images\\Homepage\\logo1.png");
        } catch (IllegalArgumentException e) {
            System.err.println("Logo not found.");
        }

        ImageView iv1 = null;
        if (ig1 != null && !ig1.isError()) {
            iv1 = new ImageView(ig1);
            iv1.setFitHeight(60);
            iv1.setFitWidth(70);
        }

        HBox hb1;
        if (iv1 != null) {
            hb1 = new HBox(20, iv1, tx);
        } else {
            hb1 = new HBox(20, tx);
        }
        hb1.setAlignment(Pos.CENTER_LEFT);
        hb1.setPadding(new Insets(20, 0, 20, 50));

        final double FIELD_WIDTH = 700;
        final double COLUMN_WIDTH = 600;

        // Left Column
        Text tx2 = new Text("Organization Name");
        tx2.setFont(new Font(18));
        TextField orgname = new TextField();
        orgname.setPromptText("Enter organization name");
        orgname.setStyle("-fx-border-color: #cccccc; -fx-border-width: 1; -fx-background-color: white; -fx-pref-height: 35px; -fx-border-radius: 4;");
        orgname.setMaxWidth(FIELD_WIDTH);

        Text tx4 = new Text("Enter street,village/city");
        tx4.setFont(new Font(18));
        TextField cityaddress = new TextField();
        cityaddress.setPromptText("Enter address");
        cityaddress.setMaxWidth(FIELD_WIDTH);
        cityaddress.setStyle("-fx-border-color: #cccccc; -fx-border-width: 1; -fx-background-color: white; -fx-pref-height: 35px; -fx-border-radius: 4;");

        Text tx6 = new Text("Enter Active Count");
        tx6.setFont(new Font(18));
        TextField count = new TextField();
        count.setPromptText("Enter count");
        count.setStyle("-fx-border-color: #cccccc; -fx-border-width: 1; -fx-background-color: white; -fx-pref-height: 35px; -fx-border-radius: 4;");
        count.setMaxWidth(FIELD_WIDTH);

        Text tx8 = new Text("Enter state");
        tx8.setFont(new Font(18));
        TextField stateaddress = new TextField();
        stateaddress.setPromptText("Enter state");
        stateaddress.setMaxWidth(FIELD_WIDTH);
        stateaddress.setStyle("-fx-border-color: #cccccc; -fx-border-width: 1; -fx-background-color: white; -fx-pref-height: 35px; -fx-border-radius: 4;");

        Text tx16 = new Text("Founder Name");
        tx16.setFont(new Font(18));
        TextField ownername = new TextField();
        ownername.setPromptText("Enter founder name");
        ownername.setStyle("-fx-border-color: #cccccc; -fx-border-width: 1; -fx-background-color: white; -fx-pref-height: 35px; -fx-border-radius: 4;");
        ownername.setMaxWidth(FIELD_WIDTH);

        Text tx18 = new Text("Information");
        tx18.setFont(new Font(18));
        TextArea orgInfoArea = new TextArea();
        orgInfoArea.setPromptText("Enter additional information");
        orgInfoArea.setWrapText(true);
        orgInfoArea.setMaxWidth(FIELD_WIDTH);
        orgInfoArea.setPrefRowCount(4);
        orgInfoArea.setStyle("-fx-border-color: #cccccc; -fx-border-width: 1; -fx-background-color: white; -fx-border-radius: 4;");

        VBox vb1 = new VBox(5, tx2, orgname, tx4, cityaddress, tx6, count, tx8, stateaddress, tx16, ownername, tx18, orgInfoArea);
        vb1.setPadding(new Insets(0, 40, 0, 0));
        vb1.setSpacing(15);
        vb1.setPrefWidth(COLUMN_WIDTH);
        vb1.setAlignment(Pos.TOP_LEFT);

        // Right Column
        Text tx1 = new Text("select organization Type ");
        tx1.setFont(new Font(18));
        ComboBox<String> orgtype = new ComboBox<>();
        orgtype.setPromptText("Select type");
        orgtype.getItems().addAll("Orphanage", "OldAge");
        orgtype.setMaxWidth(FIELD_WIDTH);
        orgtype.setStyle("-fx-border-color: #cccccc; -fx-border-width: 1; -fx-background-color: white; -fx-pref-height: 35px; -fx-border-radius: 4;");

        Text ownrText = new Text("Select owner type");
        ownrText.setFont(new Font(18));
        ComboBox<String> cb2 = new ComboBox<>();
        cb2.setPromptText("Select owner type");
        cb2.getItems().addAll("Private Ownership", "NGOs and charitable Trusts", "Government-run");
        cb2.setMaxWidth(FIELD_WIDTH);
        cb2.setStyle("-fx-border-color: #cccccc; -fx-border-width: 1; -fx-background-color: white; -fx-pref-height: 35px; -fx-border-radius: 4;");

        Text tx10 = new Text("Enter Contact/Gamil");
        tx10.setFont(new Font(18));
        TextField contact = new TextField();
        contact.setPromptText("Enter email");
        contact.setStyle("-fx-border-color: #cccccc; -fx-border-width: 1; -fx-background-color: white; -fx-pref-height: 35px; -fx-border-radius: 4;");
        contact.setMaxWidth(FIELD_WIDTH);

        Text tx12 = new Text("Enter Password");
        tx12.setFont(new Font(18));
        TextField password = new TextField();
        password.setPromptText("Enter password");
        password.setStyle("-fx-border-color: #cccccc; -fx-border-width: 1; -fx-background-color: white; -fx-pref-height: 35px; -fx-border-radius: 4;");
        password.setMaxWidth(FIELD_WIDTH);

        Text tx14 = new Text("Enter Date of Establishment");
        tx14.setFont(new Font(18));
        DatePicker date = new DatePicker();
        date.setMaxWidth(FIELD_WIDTH);
        date.setStyle("-fx-border-color: #cccccc; -fx-border-width: 1; -fx-background-color: white; -fx-pref-height: 35px; -fx-border-radius: 4;");

        // ✅ Take Image Button Below Date
        Button btImage = new Button("Upload Image");
        btImage.setBackground(new Background(new BackgroundFill(Color.rgb(250, 169, 169), new CornerRadii(4), Insets.EMPTY)));
        //btImage.setTextFill(Color.WHITE);
        btImage.setFont(new Font(16));
        btImage.setPrefWidth(150);
        btImage.setPadding(new Insets(10, 20, 10, 20));
        VBox.setMargin(btImage, new Insets(40, 0, 0, 0));
        btImage.setOnAction(event -> handleEventImageUpload());



        VBox vb3 = new VBox(5, tx1, orgtype, ownrText, cb2, tx10, contact, tx12, password, tx14, date, btImage);
        vb3.setSpacing(15);
        vb3.setPrefWidth(COLUMN_WIDTH);
        vb3.setAlignment(Pos.TOP_LEFT);

        HBox hb2 = new HBox(70, vb1, vb3);
        hb2.setAlignment(Pos.TOP_LEFT);
        hb2.setPadding(new Insets(0, 70, 20, 70));

        CheckBox ch1 = new CheckBox("Are You registered on NGO Darpan (NITI Aayog) website");
        ch1.setFont(new Font(18));
        ch1.setAlignment(Pos.CENTER_LEFT);
        ch1.setPadding(new Insets(0, 0, 10, 50));

        TextField webIdfField = new TextField();
        webIdfField.setStyle("-fx-border-color: #cccccc;-fx-border-width: 1; -fx-background-color: white; -fx-pref-height: 35px; -fx-border-radius: 4;");
        webIdfField.setMaxWidth(COLUMN_WIDTH * 2 + 50);
        webIdfField.setPromptText("Enter Registration Number or NGO ID");
        webIdfField.setVisible(false);
        Text webId = new Text();

        ch1.setOnAction(e -> {
            webIdfField.setVisible(ch1.isSelected());
        });

        Text servicesHeader = new Text("Services Provided");
        servicesHeader.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        HBox servicesHeaderBox = new HBox(servicesHeader);
        servicesHeaderBox.setPadding(new Insets(20, 0, 10, 50));

        CheckBox ch2 = new CheckBox("We provide safe & Clean Accommodation");
        ch2.setFont(new Font(16));
        CheckBox ch3 = new CheckBox("Nutritious Food & Clean Kitchen");
        ch3.setFont(new Font(16));
        CheckBox ch4 = new CheckBox("Healthcare & Medical Support");
        ch4.setFont(new Font(16));
        CheckBox ch5 = new CheckBox("Education & Skill Development (for Orphanages)");
        ch5.setFont(new Font(16));
        CheckBox ch6 = new CheckBox("Recreational Facilities");
        ch6.setFont(new Font(16));
        CheckBox ch7 = new CheckBox("Emotional & Social Support");
        ch7.setFont(new Font(16));
        CheckBox ch8 = new CheckBox("Safety & Legal Protection");
        ch8.setFont(new Font(16));
        CheckBox ch9 = new CheckBox("Documentation & Identity");
        ch9.setFont(new Font(16));

        VBox servicesLeftCol = new VBox(5, ch2, ch3, ch4, ch6, ch8);
        VBox servicesRightCol = new VBox(5, ch5, ch7, ch9);

        HBox servicesCheckboxes = new HBox(70, servicesLeftCol, servicesRightCol);
        servicesCheckboxes.setPadding(new Insets(0, 50, 20, 50));

        Button bt1 = new Button("Submit");
        bt1.setBackground(new Background(new BackgroundFill(Color.rgb(250, 169, 169), new CornerRadii(4), Insets.EMPTY)));
       // bt1.setTextFill(Color.WHITE);
        bt1.setFont(new Font(16));
        bt1.setPrefWidth(150);
        bt1.setPadding(new Insets(10, 20, 10, 20));

        Button bt2 = new Button("Back");
        bt2.setBackground(new Background(new BackgroundFill(Color.rgb(250, 169, 169), new CornerRadii(4), Insets.EMPTY)));
       // bt2.setTextFill(Color.WHITE);
        bt2.setFont(new Font(16));
        bt2.setPrefWidth(150);
        bt2.setPadding(new Insets(10, 20, 10, 20));
        bt2.setOnAction(arg0 -> {
            initLogin();
            OrgStage.setScene(LoginPageScene);
        });

        HBox buttonBox = new HBox(20, bt1, bt2);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(20, 0, 50, 0));

        VBox vb4 = new VBox(0, hb1, hb2, ch1, webIdfField, servicesHeaderBox, servicesCheckboxes, buttonBox);
        vb4.setAlignment(Pos.TOP_LEFT);
        vb4.setBackground(new Background(new BackgroundFill(Color.rgb(240, 240, 240), CornerRadii.EMPTY, Insets.EMPTY)));
        vb4.setPadding(new Insets(0));

        bt1.setOnAction(e -> {
            Dataservice ds = new Dataservice();
            String mail = contact.getText();
            Map<String, Object> signupdata = new HashMap<>();

            signupdata.put("Organazation Type", orgtype.getValue());
            signupdata.put("Info", orgInfoArea.getText());
            signupdata.put("NGO ID", webIdfField.getText());
            signupdata.put("Orgname", orgname.getText());
            signupdata.put("City", cityaddress.getText());
            signupdata.put("Email", contact.getText());
            signupdata.put("Password", password.getText());
            signupdata.put("Count", count.getText());
            signupdata.put("isRegistered", false);
            signupdata.put("imageUrl",LogoImage );
            

            try {
                ds.adddata1("Organization", mail, signupdata);
                System.out.println("Organization data submitted successfully!");
            } catch (InterruptedException | ExecutionException ex) {
                ex.printStackTrace();
                System.err.println("Error submitting organization data.");
            }
        });

        ScrollPane scrollPane = new ScrollPane(vb4);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: #f0f0f0;");
        return scrollPane;
    }
    private void handleImageUpload() {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Select Image");
        chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg", "*.gif"));

        File file = chooser.showOpenDialog(OrgStage);
        if (file == null) return;

        try {
            String url = "https://firebasestorage.googleapis.com/v0/b/" + bucket + "/o?uploadType=media&name=" + 
                URLEncoder.encode(STORAGE_PATH + UUID.randomUUID().toString(), "UTF-8");
            
            HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
            conn.setDoOutput(true);
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "image/png");

            try (OutputStream out = conn.getOutputStream(); 
                 FileInputStream in = new FileInputStream(file)) {
                byte[] buffer = new byte[4096];
                int bytesRead;
                while ((bytesRead = in.read(buffer)) != -1) {
                    out.write(buffer, 0, bytesRead);
                }
            }

            if (conn.getResponseCode() == 200) {
                showAlert("Success", "Image uploaded successfully");
            } else {
                showAlert("Error", "Failed to upload image. Response code: " + conn.getResponseCode());
            }
            conn.disconnect();
        } catch (Exception ex) {
            ex.printStackTrace();
            showAlert("Error", "Failed to upload image: " + ex.getMessage());
        }
    }

    private void showAlert(String string, String string2) {
        
    }

    private void handleEventImageUpload() {
    FileChooser chooser = new FileChooser();
    chooser.setTitle("Select Organization  Image");
    chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg", "*.gif"));

    File file = chooser.showOpenDialog(OrgStage);
    if (file == null) return;

    try {
        String fileName = UUID.randomUUID().toString();
        String url = "https://firebasestorage.googleapis.com/v0/b/" + bucket + "/o?uploadType=media&name=" + 
            URLEncoder.encode(STORAGE_PATH + "events/" + fileName, "UTF-8");
        
        HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
        conn.setDoOutput(true);
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "image/png");

        try (OutputStream out = conn.getOutputStream(); 
             FileInputStream in = new FileInputStream(file)) {
            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = in.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
            }
        }

        if (conn.getResponseCode() == 200) {
            // Store the download URL
            LogoImage = "https://firebasestorage.googleapis.com/v0/b/" + bucket + "/o/" + 
                URLEncoder.encode(STORAGE_PATH + "events/" + fileName, "UTF-8") + "?alt=media";
            showAlert("Success", "Event image uploaded successfully");
        } else {
            showAlert("Error", "Failed to upload event image. Response code: " + conn.getResponseCode());
        }
        conn.disconnect();
    } catch (Exception ex) {
        ex.printStackTrace();
        showAlert("Error", "Failed to upload event image: " + ex.getMessage());
    }
}

    

    private void initLogin() {
        LoginPage loginPage = new LoginPage();
        loginPage.setLoginPageStage(OrgStage);
        try {
            loginPage.start(OrgStage);
            LoginPageScene = loginPage.LoginPageScene;
            loginPage.setLoginPageScene(LoginPageScene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
