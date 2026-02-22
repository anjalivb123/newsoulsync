package com.meshminds.View;


import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class QRpage{
  public VBox createQRPaymentVBox() {
    Text tx1 = new Text("Pay Here");
    tx1.setFont(new Font(25));
    tx1.setStyle("-fx-font-weight:bold");

    Image img = new Image("assets\\Images\\Homepage\\qr.jpg"); // Make sure the image path is correct
    ImageView iv1 = new ImageView(img);
    iv1.setFitHeight(300);
    iv1.setFitWidth(250);
    iv1.setVisible(true);

    Button payButton = new Button("PAY NOW ");
    payButton.setBackground(Background.fill(Color.rgb(193, 34, 105, 1)));
    payButton.setTextFill(Color.WHITE);
    payButton.setStyle("-fx-font-weight:bold");

    Text successMsg = new Text();
    successMsg.setFont(new Font(16));
    successMsg.setFill(Color.GREEN);

    payButton.setOnAction((ActionEvent event) -> {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Payment Status");
        alert.setContentText("Do you want to continue Payment?");
        alert.showAndWait();

        successMsg.setText("Payment successful");
    });

    VBox qr = new VBox(20, tx1, iv1, payButton, successMsg);
    qr.setAlignment(Pos.CENTER);
    return qr;
}
}