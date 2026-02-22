package com.meshminds.View;

import com.meshminds.Controller.SignInController;

import javafx.animation.FadeTransition;
import javafx.animation.KeyFrame;
import javafx.animation.RotateTransition;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
//import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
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

public class SignUP {
    static String variable;
    Scene SignUpScene, OrgScene;
    Stage SignUPStage;
    SignInController controller = new SignInController();

    public void setSignUpScene(Scene signUpScene) {
        SignUpScene = signUpScene;
    }

    public void setSignUPStage(Stage signUPStage) {
        SignUPStage = signUPStage;
    }

    public VBox createScene(Runnable back) {
        // Title
        Label title1 = new Label("Signup");
        title1.setFont(Font.font("Arial", FontWeight.BOLD, 22));

        // Email
        TextField emailField = new TextField();
        emailField.setPromptText("Email");
        emailField.setMaxWidth(300);

        // Password
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Create password");
        passwordField.setMaxWidth(300);

        // Confirm Password
        PasswordField confirmPasswordField = new PasswordField();
        confirmPasswordField.setPromptText("Confirm password");
        confirmPasswordField.setMaxWidth(300);

        Button oldOrphan = new Button("SignUP for OldAge/Orphanage");
        oldOrphan.setOnAction(new EventHandler<ActionEvent>() {

            @Override
            public void handle(ActionEvent arg0) {
                initialize();
                SignUPStage.setScene(OrgScene);
            }

        });

        // Signup button
        Button signupButton = new Button("Signup");
        Text resText = new Text();
        signupButton.setPrefWidth(150);
        signupButton.setStyle("-fx-background-color: rgba(210, 196, 205, 1); -fx-text-fill: black;");
        signupButton.setOnAction(e -> {

            System.out.println("Button Clicked");
            String email = emailField.getText();
            String password = passwordField.getText();
            String confirm = confirmPasswordField.getText();

            if (password.equals(confirm)) {
                System.out.println("Checked");

                boolean success = controller.SignUpWithEmailPassword(email, password);
                if (success) {
                    resText.setText(" Sign-up successful!");
                    back.run();
                } else {
                    resText.setText(" Sign-up failed.");
                }

            }

        });

        // Text SignUp = new Text("Dont't have an account?-SignUp");
        // SignUp.setOnMouseClicked(event -> {
        //     back.run();
        // });

        // Already have an account? Login
        Text loginText = new Text("Already have an account? ");
        Hyperlink loginLink = new Hyperlink("Login");
        loginLink.setOnAction(new EventHandler<ActionEvent>() {

            @Override
            public void handle(ActionEvent arg0) {
                back.run();
            }

        });

        HBox loginBox = new HBox(loginText, loginLink);
        loginBox.setAlignment(Pos.CENTER);

        // Vertical layout
        // VBox layout = new VBox(10, title, emailField, passwordField,
        // confirmPasswordField, signupButton, loginBox,
        // resText, oldOrphan);
        // layout.setAlignment(Pos.CENTER);
        // layout.setPadding(new Insets(30));
        // layout.setStyle("-fx-background-color: rgba(168, 52, 131, 1);");
        // return layout;

        // Background image
        Image bgImage = new Image("assets\\Images\\Homepage\\backgrnd.jpg"); // Update path as needed
        ImageView backgroundView = new ImageView(bgImage);
        backgroundView.setFitWidth(1550); // or match your scene width
        backgroundView.setFitHeight(850);
        backgroundView.setPreserveRatio(false);
        // Headline (biggest)
        Text headline = new Text("Where young hearts find care");
        headline.setFont(Font.font("Segoe UI", FontWeight.BOLD, 50));
        headline.setFill(Color.web("#faa9a9ff")); // Dark pink
        headline.setOpacity(0);

        // Subheadline
        Text subheadline = new Text("Aged souls rediscover belonging");
        subheadline.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 40));
        subheadline.setFill(Color.web("#faa9a9ff"));
        subheadline.setOpacity(0);

        // Supporting line (smallest)
        Text supportText = new Text("A shared haven of love, dignity, and togetherness.");
        supportText.setFont(Font.font("Segoe UI", FontWeight.NORMAL, 30));
        supportText.setFill(Color.web("#faa9a9ff"));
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

        // Image circleImg = new Image("assets\\Images\\Homepage\\Image.jpeg");
        // ImageView circleView = new ImageView(circleImg);
        // circleView.setFitWidth(300);
        // circleView.setFitHeight(300);
        // Circle clip = new Circle(150, 150, 150);
        // circleView.setClip(clip);

        // 🔹 Logo
        Image logo = new Image("assets\\Images\\Homepage\\logo1.png");
        ImageView lView = new ImageView(logo);
        lView.setFitWidth(200); // Set the width of the logo
        lView.setPreserveRatio(true); // Maintain the logo's aspect ratio
        VBox.setMargin(lView, new Insets(0, 0, 20, 0));

        // Update title
        Label title = new Label("User Sign Up");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        title.setStyle("-fx-text-fill: black;");

        // Update login link layout
        HBox loginBox1 = new HBox();
        Label loginText1 = new Label("Already have an account?");
        Hyperlink loginLink1 = new Hyperlink("Login");
        loginLink.setOnAction(e -> back.run());
        loginBox1.getChildren().addAll(loginText1, loginLink1);
        loginBox1.setSpacing(5);
        loginBox1.setAlignment(Pos.CENTER);
        loginLink1.setOnAction(new EventHandler<ActionEvent>() {

            @Override
            public void handle(ActionEvent arg0) {
                back.run();
            }
        });

        // Create right-side form
        VBox formBox = new VBox(10, lView, title, emailField, passwordField, confirmPasswordField,
                signupButton, resText, oldOrphan, loginBox1);
        formBox.setAlignment(Pos.CENTER);
        // Center horizontally, layout starts top-down
        formBox.setMaxHeight(500);
        ;
        formBox.setPrefHeight(400);
        formBox.setPrefWidth(400);
        formBox.setPadding(new Insets(30));
        formBox.setStyle("-fx-background-color: rgba(255, 255, 255, 0.5);  -fx-border-radius: 15;");

        // Combine left and right
        HBox root = new HBox(animatedPane, formBox);
        root.setAlignment(Pos.CENTER);
        root.setSpacing(50);
        root.setPadding(new Insets(30));

        // Stack background and layout
        StackPane finalLayout = new StackPane(backgroundView, root);

        return new VBox(finalLayout);

    }

    private void initialize() {
        OrganizationRegistration org = new OrganizationRegistration();
        org.setOrgStage(SignUPStage);
        OrgScene = new Scene(org.createScene(this::handlebtn), 1550, 850);
        org.setOrgScene(OrgScene);

    }


    private void handlebtn() {
        SignUPStage.setScene(SignUpScene);
    }

}