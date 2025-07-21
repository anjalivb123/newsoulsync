package com.meshminds.View;

import com.meshminds.Controller.SignInController;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
<<<<<<< HEAD
=======
//import javafx.scene.Node;
>>>>>>> 9047abdf78330e85df55e70fc9dcba78a9a87166
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class SignUP {
    Scene SignUpScene, LoginPageScene,OrgScene;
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
        Label title = new Label("Signup");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 22));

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


        //usercombo
        ComboBox<String> userTypeCombo = new ComboBox<>();
                userTypeCombo.getItems().addAll("User", "Old Age Home", "Orphanage");
                userTypeCombo.setValue("User");
               
                VBox.setMargin(userTypeCombo, new Insets(10, 0, 0, 0));

        // Signup button
        Button signupButton = new Button("Signup");
        Text resText = new Text();
        signupButton.setPrefWidth(300);
        signupButton.setStyle("-fx-background-color: rgb(187,6,130); -fx-text-fill: white;");
        signupButton.setOnAction(e -> {
    String role = userTypeCombo.getValue();
    if (role.equals("Orphanage")) {
        System.out.println("Button Cliked");
        initialize();
        SignUPStage.setScene(OrgScene);
       
    } else if (role.equals("Old Age Home")) {
       
    } else {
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
}
});

        Text SignUp = new Text("Dont't have an account?-SignUp");
        SignUp.setOnMouseClicked(event -> {
            back.run();
        });
         

        // Already have an account? Login
        Text loginText = new Text("Already have an account? ");
        Hyperlink loginLink = new Hyperlink("Login");

        HBox loginBox = new HBox(loginText, loginLink);
        loginBox.setAlignment(Pos.CENTER);

        // Vertical layout
        VBox layout = new VBox(10, title, emailField, passwordField, confirmPasswordField, signupButton, loginBox,
                resText,userTypeCombo);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(30));
        layout.setStyle("-fx-background-color: white;");
        return layout;

    }
    private void initialize(){
        OrganizationRegistration org=new OrganizationRegistration();
            org.setOrgStage(SignUPStage);
            OrgScene=new Scene(org.createScene(this::handlebtn),500,500);
            org.setOrgScene(OrgScene);

    }
    private void handlebtn() {
                SignUPStage.setScene(SignUpScene);
            }


}
