package com.meshminds.View;

import com.meshminds.Controller.SignInController;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class LoginPage extends Application{
    Scene LoginPageScene, HomeScene,SignUpScene;
        Stage LoginPageStage;
        

       

        @Override
        public void start(Stage mystage) throws Exception {

                Label errorLabel = new Label("Incorrect Username or Password");
                errorLabel.setTextFill(Color.RED);
                errorLabel.setVisible(false);
                Label usernameLabel = new Label("Username:");
                usernameLabel.setPadding(new Insets(0, 240, 0, 0));
                usernameLabel.setFont(Font.font("Arial", 12));
                TextField usernameField = new TextField();
                usernameField.setPromptText("User name");
                usernameField.setMaxWidth(300);

                Label passwordLabel = new Label("Password:");
                passwordLabel.setFont(Font.font("Arial", 12));
                passwordLabel.setPadding(new Insets(10, 240, 0, 0));
                PasswordField passwordField = new PasswordField();

                passwordField.setPromptText("Password");
                passwordField.setMaxWidth(300);
                Text forgot = new Text("Forgot Password ?");
                forgot.setUnderline(true);
                HBox hb = new HBox(forgot);
                hb.setAlignment(Pos.BASELINE_RIGHT);
                hb.setMaxWidth(300);
                VBox vb = new VBox(passwordField, hb);
                vb.setAlignment(Pos.CENTER);

                ComboBox<String> userTypeCombo = new ComboBox<>();
                userTypeCombo.getItems().addAll("User", "Admin", "Old Age Home", "Orphanage");
                userTypeCombo.setValue("User");
                VBox.setMargin(userTypeCombo, new Insets(10, 0, 0, 0));
                Label titleLabel = new Label(userTypeCombo.getValue() + " Login");
                titleLabel.setFont(Font.font("Arial", 24));

                Button loginButton = new Button("LOGIN");
                loginButton.setStyle("-fx-background-color: #f0ddecff; -fx-text-fill: black;");
                VBox.setMargin(loginButton, new Insets(15, 0, 15, 0));
                loginButton.setOnAction(e -> {
                        String username = usernameField.getText();
                        String password = passwordField.getText();
                        String role = userTypeCombo.getValue();

                        if (username.equals("admin") && password.equals("admin123") && role.equals("Admin")) {
                                errorLabel.setVisible(false);

                                initialize();
                                LoginPageStage.setScene(HomeScene);
                        }  else {
                                SignInController controller = new SignInController();
        boolean isSignedIn = controller.SignInWithEmailPassword(username, password);

        if (isSignedIn) {
            errorLabel.setVisible(false);
            initialize(); // Load appropriate home
            LoginPageStage.setScene(HomeScene);
        } else {
            errorLabel.setVisible(true); // Show invalid login
        }
                        }
                });

                Text SignUp=new Text("Dont't have an account?-SignUp");
                SignUp.setOnMouseClicked(event -> {
                        initialize1();
                        LoginPageStage.setScene(SignUpScene);
                });
            

                VBox layout = new VBox(5, titleLabel, errorLabel, usernameLabel, usernameField, passwordLabel, vb,
                                userTypeCombo, loginButton,SignUp);
                layout.setPadding(new Insets(30));
                layout.setAlignment(Pos.CENTER);
                layout.setStyle("""
                                    -fx-background-color: radial-gradient(radius 100%, #df99b0ff, #984672ff);
                                    -fx-background-radius: 10;
                                """);

                Scene sc = new Scene(layout);

                mystage.setWidth(1550);
                mystage.setHeight(825);
                mystage.setResizable(true);
                mystage.setScene(sc);
                LoginPageScene = sc;
                LoginPageStage = mystage;
                mystage.show();
        }

        // private void showAlert(String title, String message) {
        // Alert alert = new Alert(Alert.AlertType.INFORMATION);
        // alert.setHeaderText(title);
        // alert.setContentText(message);
        // alert.showAndWait();
        // }

        private void initialize() {
                HomePage HomePage = new HomePage();
                HomePage.setHomeStage(LoginPageStage);
                HomeScene = new Scene(HomePage.createScene(this::handlebtn), 500, 500);
                HomePage.setHomeScene(HomeScene);
        }
        private void initialize1(){
            SignUP signUPpage=new SignUP();
            signUPpage.setSignUPStage(LoginPageStage);
            SignUpScene=new Scene(signUPpage.createScene(this::handlebtn),500,500);
            signUPpage.setSignUpScene(SignUpScene);

        }

        private void handlebtn() {
                LoginPageStage.setScene(LoginPageScene);
            }

    
}
