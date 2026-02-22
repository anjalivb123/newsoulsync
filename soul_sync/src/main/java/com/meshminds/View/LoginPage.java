package com.meshminds.View;

import java.util.List;

import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.meshminds.Configuration.Initialization;
import com.meshminds.Controller.Dataservice;
import com.meshminds.Controller.SignInController;

import javafx.animation.FadeTransition;
import javafx.animation.KeyFrame;
import javafx.animation.RotateTransition;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;
import javafx.util.Duration;

public class LoginPage extends Application {
    Scene LoginPageScene, HomeScene, SignUpScene, RequestScene, orphanDetails_Scene, oldAgeDetails_Scene, OrphLandScene,
            OldLandScene;
    Stage LoginPageStage;
    List<QueryDocumentSnapshot> getdatalist;
    private String storedEmail;
    private String storedPassword;
    private boolean isRegistered;

    Dataservice dl = new Dataservice();

    public void setLoginPageScene(Scene loginPageScene) {
        LoginPageScene = loginPageScene;
    }

    public void setLoginPageStage(Stage loginPageStage) {
        LoginPageStage = loginPageStage;
    }

    @Override
    public void start(Stage mystage) throws Exception {

        // Load organization data
        getdatalist = dl.getAllData("Organization");

        // 🔹 Error Label
        Label errorLabel = new Label("Incorrect Username or Password");
        errorLabel.setTextFill(Color.RED);
        errorLabel.setVisible(false);

        // 🔹 Username
        Label usernameLabel = new Label("Username:");
        usernameLabel.setPadding(new Insets(10, 240, 0, 0));
        usernameLabel.setFont(Font.font("Arial", 13));
        TextField usernameField = new TextField();
        usernameField.setPromptText("User name");
        usernameField.setStyle("-fx-background-radius: 10; -fx-border-radius: 5;");
        usernameField.setMaxWidth(300);
        usernameField.setMaxHeight(30);

        // 🔹 Logo
        Image logo = new Image("assets\\Images\\Homepage\\logo1.png"); // logo 5 image
        ImageView lView = new ImageView(logo);
        lView.setFitWidth(200);
        // Set the width of the logo
        lView.setPreserveRatio(true); // Maintain the logo's aspect ratio
        VBox.setMargin(lView, new Insets(0, 0, 20, 0));

        // 🔹 Password
        Label passwordLabel = new Label("Password:");
        passwordLabel.setFont(Font.font("Arial", 13));
        // passwordLabel.setPadding(new Insets(10, 240, 0, 0));
        PasswordField passwordField = new PasswordField();
        passwordField.setStyle("-fx-background-radius: 10; -fx-border-radius: 5;");
        passwordField.setPromptText("Password");
        passwordField.setMaxWidth(300);
        passwordField.setFocusTraversable(false);

        // 🔹 Forgot password
        Text forgot = new Text("Forgot Password ?");
        forgot.setUnderline(true);
        HBox hb = new HBox(forgot);
        hb.setAlignment(Pos.BASELINE_RIGHT);
        hb.setMaxWidth(300);
        VBox vb = new VBox(passwordField, hb);
        vb.setAlignment(Pos.CENTER);

        // 🔹 User type ComboBox
        ComboBox<String> userTypeCombo = new ComboBox<>();
        userTypeCombo.getItems().addAll("User", "Admin", "OldAge", "Orphanage");
        userTypeCombo.setValue("User");
        userTypeCombo.setStyle("-fx-background-radius: 10; -fx-border-radius: 5;");
        userTypeCombo.setFocusTraversable(false);

        // 🔹 Title
        Label titleLabel = new Label(userTypeCombo.getValue() + " Login");
        titleLabel.setFont(Font.font("Arial", 24));
        userTypeCombo.setOnAction(e -> titleLabel.setText(userTypeCombo.getValue() + " Login"));

        // 🔹 Login Button
        Button loginButton = new Button("LOGIN");
        loginButton.setStyle(
                "-fx-background-color: rgb(250,169,169); -fx-text-fill: black; -fx-background-radius: 10; -fx-border-radius: 5;");
        // loginButton.setStyle("-fx-background-radius: 10; -fx-border-radius: 5;");
        loginButton.setFocusTraversable(false);
        VBox.setMargin(loginButton, new Insets(15, 0, 15, 0));

        // 🔹 SignUp
        Text SignUp = new Text("Don't have an account? - Sign Up");
        SignUp.setOnMouseClicked(event -> {
            initialize1();
            LoginPageStage.setScene(SignUpScene);
        });

        VBox formBox = new VBox(10); // spacing between components
        formBox.setPadding(new Insets(20));
        formBox.setAlignment(Pos.CENTER); // Center horizontally, layout starts top-down
        formBox.setMaxHeight(500);

        formBox.setPrefHeight(400); // Changed height to 400
        formBox.setStyle("-fx-background-color: rgba(255, 255, 255, 0.5); " + " -fx-border-radius: 15;" +
        // Added box shadow
                "-fx-cursor: hand;");

        // Top: Title
        titleLabel.setFont(Font.font("Arial", 28));
        VBox.setMargin(titleLabel, new Insets(0, 0, 20, 0)); // margin below title

        // Username Section
        VBox usernameSection = new VBox(10, usernameLabel, usernameField);
        usernameSection.setAlignment(Pos.CENTER_LEFT);
        usernameField.setMaxWidth(300);
        usernameField.setFocusTraversable(false);

        // Password Section (with forgot link)
        VBox passwordSection = new VBox(10, passwordLabel, vb);
        passwordSection.setAlignment(Pos.CENTER_LEFT);
        passwordSection.setMaxWidth(300);
        passwordSection.setFocusTraversable(false);

        // ComboBox & Button Centered
        HBox comboRow = new HBox(userTypeCombo);
        comboRow.setAlignment(Pos.CENTER);
        userTypeCombo.setMaxWidth(160);
        comboRow.setFocusTraversable(false);

        HBox loginBtnRow = new HBox(loginButton);
        loginBtnRow.setAlignment(Pos.CENTER);
        loginBtnRow.setFocusTraversable(false);

        // Sign up center
        HBox signupRow = new HBox(SignUp);
        signupRow.setAlignment(Pos.CENTER);

        // Error label
        errorLabel.setAlignment(Pos.CENTER);

        // Add all elements
        formBox.getChildren().addAll(
                lView,
                titleLabel,
                errorLabel,
                usernameSection,
                passwordSection,
                comboRow,
                loginBtnRow,
                signupRow);

        // 🔹 Right-side form layout (login)
        // VBox formBox = new VBox(15, titleLabel, errorLabel, usernameLabel,
        // usernameField,
        // passwordLabel, vb, userTypeCombo, loginButton, SignUp);
        // formBox.setPadding(new Insets(30));
        // formBox.setAlignment(Pos.CENTER_RIGHT);
        // formBox.setPrefHeight(400);
        // formBox.setPrefWidth(400);
        // formBox.setStyle("-fx-background-color: transparent; -fx-background-radius:
        // 10;");

        // Headline (biggest)
        Text headline = new Text("Where young hearts find care");
        headline.setFont(Font.font("Segoe UI", FontWeight.BOLD, 50));
        headline.setFill(Color.web("#d1008d")); // Dark pink
        headline.setOpacity(0);

        // Subheadline
        Text subheadline = new Text("Aged souls rediscover belonging");
        subheadline.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 40));
        subheadline.setFill(Color.web("#d1008d"));
        subheadline.setOpacity(0);

        // Supporting line (smallest)
        Text supportText = new Text("A shared haven of love, dignity, and togetherness.");
        supportText.setFont(Font.font("Segoe UI", FontWeight.NORMAL, 30));
        supportText.setFill(Color.web("#d1008d"));
        supportText.setOpacity(0);
        supportText.setWrappingWidth(400);

        // Animate all 3 with fade-in/out
        FadeTransition fade1 = new FadeTransition(Duration.seconds(2), headline);
        fade1.setFromValue(0);
        fade1.setToValue(1);
        fade1.setCycleCount(FadeTransition.INDEFINITE);
        fade1.setAutoReverse(true);
        fade1.play();

        FadeTransition fade2 = new FadeTransition(Duration.seconds(3), subheadline);
        fade2.setFromValue(0);
        fade2.setToValue(1);
        fade2.setCycleCount(FadeTransition.INDEFINITE);
        fade2.setAutoReverse(true);
        fade2.play();

        FadeTransition fade3 = new FadeTransition(Duration.seconds(4), supportText);
        fade3.setFromValue(0);
        fade3.setToValue(1);
        fade3.setCycleCount(FadeTransition.INDEFINITE);
        fade3.setAutoReverse(true);
        fade3.play();

        // Stack in VBox
        VBox animatedTextBox = new VBox(10, headline, subheadline, supportText);
        animatedTextBox.setAlignment(Pos.CENTER);
        animatedTextBox.setPrefSize(500, 500);

        StackPane animatedPane = new StackPane(animatedTextBox);
        animatedPane.setPrefSize(500, 500);
        animatedPane.setAlignment(Pos.CENTER);

        HBox mainContent = new HBox(100, animatedPane, formBox);
        // new layout
        mainContent.setAlignment(Pos.CENTER);

        // 🔹 Image Flip Animation (Left side)
        // Image img1 = new Image("assets\\Images\\Homepage\\Image.jpeg");
        // Image img2 = new Image("assets\\Images\\Homepage\\poster4.jpg");

        // ImageView flipImageView = new ImageView(img1);
        // flipImageView.setFitWidth(500);
        // flipImageView.setFitHeight(500);
        // flipImageView.setPreserveRatio(true);
        // // Circle clip = new Circle(250, 250, 250);
        // // flipImageView.setClip(clip);

        // flipImageView.layoutBoundsProperty().addListener((obs, oldVal, newVal) -> {
        // double centerX = newVal.getWidth() / 2;
        // double centerY = newVal.getHeight() / 2;
        // double radius = Math.min(centerX, centerY);
        // Circle clip = new Circle(centerX, centerY, radius);
        // flipImageView.setClip(clip);
        // });

        // StackPane flipPane = new StackPane(flipImageView);
        // flipPane.setPrefSize(500, 500);
        // flipPane.setMinSize(500, 500);
        // flipPane.setMaxSize(500, 500);
        // flipPane.setAlignment(Pos.CENTER);
        // flipPane.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 20, 0.5,
        // 0, 0);");
        // flipPane.setAlignment(Pos.CENTER);

        // final boolean[] showingFirst = {true};
        // Timeline flipTimeline = new Timeline(new KeyFrame(Duration.seconds(2), e -> {
        // RotateTransition rotateOut = new RotateTransition(Duration.seconds(0.3),
        // flipImageView);
        // rotateOut.setFromAngle(0);
        // rotateOut.setToAngle(90);
        // rotateOut.setAxis(Rotate.Y_AXIS);

        // RotateTransition rotateIn = new RotateTransition(Duration.seconds(0.3),
        // flipImageView);
        // rotateIn.setFromAngle(270);
        // rotateIn.setToAngle(360);
        // rotateIn.setAxis(Rotate.Y_AXIS);

        // rotateOut.setOnFinished(event -> {
        // flipImageView.setImage(showingFirst[0] ? img2 : img1);
        // showingFirst[0] = !showingFirst[0];
        // rotateIn.play();
        // });

        // rotateOut.play();
        // }));
        // flipTimeline.setCycleCount(Timeline.INDEFINITE);
        // flipTimeline.play();

        // ✅ Main Layout (HBox containing image + form)
        // HBox mainContent = new HBox(200, flipPane, formBox);
        // mainContent.setAlignment(Pos.CENTER);
        // mainContent.setSpacing(100); // Instead of 200

        // 🔹 Full background image
        Image bgImage = new Image("assets\\Images\\Homepage\\backgrnd.jpg"); // back12.jpg image
        ImageView bgImageView = new ImageView(bgImage);
        bgImageView.setPreserveRatio(false);
        bgImageView.setFitWidth(1550);
        bgImageView.setFitHeight(850);

        // 🔹 Root Layout with StackPane
        StackPane root = new StackPane();
        root.getChildren().addAll(bgImageView, mainContent);

        // 🔹 Scene & Stage
        Scene sc = new Scene(root);
        mystage.setWidth(1550);
        mystage.setHeight(850);
        mystage.setScene(sc);
        mystage.setResizable(false);
        mystage.setTitle("Login");
        mystage.show();

        LoginPageScene = sc;
        LoginPageStage = mystage;

        // 🔁 Set login button logic (moved at end to preserve existing logic)
        loginButton.setOnAction(e -> {
            String username = usernameField.getText().trim();
            String password = passwordField.getText().trim();
            String role = userTypeCombo.getValue();

            if (username.equals("admin") && password.equals("admin123") && role.equals("Admin")) {
                errorLabel.setVisible(false);
                requi();
                LoginPageStage.setScene(RequestScene);
                return;
            }

            if (role.equals("User")) {
                SignInController controller = new SignInController();
                boolean isSignedIn = controller.SignInWithEmailPassword(username, password);

                if (isSignedIn) {
                    errorLabel.setVisible(false);
                    initialize();
                    LoginPageStage.setScene(HomeScene);
                } else {
                    errorLabel.setText("Invalid Email or Password.");
                    errorLabel.setVisible(true);
                }
                return;
            }

            boolean found = false;
            if (getdatalist != null) {
                for (QueryDocumentSnapshot doc : getdatalist) {
                    String email = doc.getString("Email");
                    String pass = doc.getString("Password");
                    String type = doc.getString("Organazation Type");
                    Boolean registered = doc.getBoolean("isRegistered");

                    if (email != null && pass != null && type != null &&
                            email.equalsIgnoreCase(username) &&
                            pass.equals(password) &&
                            type.equalsIgnoreCase(role)) {
                        storedEmail = email;
                        storedPassword = pass;
                        isRegistered = registered != null ? registered : false;
                        found = true;
                        break;
                    }
                }
            }

            if (found) {
                errorLabel.setVisible(false);
                if (role.equals("Orphanage")) {
                    initOrphanageLanding();
                    LoginPageStage.setScene(OrphLandScene);
                } else {
                    initOldAgeLanding();
                    LoginPageStage.setScene(OldLandScene);
                }
            } else {
                errorLabel.setText("Incorrect credentials or role.");
                errorLabel.setVisible(true);
            }
        });
    }

    // 🔽 Supporting methods (unchanged)
    private void initialize() {
        HomePage homePage = new HomePage();
        homePage.setHomeStage(LoginPageStage);
        HomeScene = new Scene(homePage.createScene(), 500, 500);
        homePage.setHomeScene(HomeScene);
    }

    private void initialize1() {
        SignUP signUpPage = new SignUP();
        signUpPage.setSignUPStage(LoginPageStage);
        SignUpScene = new Scene(signUpPage.createScene(this::handlebtn), 500, 500);
        signUpPage.setSignUpScene(SignUpScene);
    }

    private void requi() {
        RequestUI rui = new RequestUI();
        rui.setRequestStage(LoginPageStage);
        RequestScene = new Scene(rui.createscene(this::handlebtn), 500, 500);
        rui.setRequestScene(RequestScene);
    }

    private void initOrphanageLanding() {
        // OrphanageDetails orphanDetails = new OrphanageDetails();
        // orphanDetails.setOrphanDetails_Stage(LoginPageStage);
        // orphanDetails_Scene = new
        // Scene(orphanDetails.getOrphanageDetailsContent(this::handlebtn), 1000, 800);
        // orphanDetails.setOrphanDetails_Scene(orphanDetails_Scene);

        OrphanageLanding orphLand = new OrphanageLanding();
        orphLand.setOrphanageLandStage(LoginPageStage);
        OrphLandScene = new Scene(orphLand.createOrphanageLandingPage(this::handlebtn), 1000, 800);
        orphLand.setOrphanageLandScene(OrphLandScene);

    }

    private void initOldAgeLanding() {
        // OldAgeDetails oldAgeDetails = new OldAgeDetails();
        // oldAgeDetails.setOldAgeDetailsStage(LoginPageStage);
        // oldAgeDetails_Scene = new
        // Scene(oldAgeDetails.getOldAgeDetailsPane(this::handlebtn), 1000, 800);
        // oldAgeDetails.setOldAgeDetailsScene(oldAgeDetails_Scene);

        OldLanding oldLanding = new OldLanding();
        oldLanding.setOldLandStage(LoginPageStage);
        OldLandScene = new Scene(oldLanding.createOldLandingPage(this::handlebtn), 1000, 800);
        oldLanding.setOldLandScene(OldLandScene);

    }

    private void handlebtn() {
        LoginPageStage.setScene(LoginPageScene);
    }
}