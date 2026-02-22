package com.meshminds.View;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Navbar {

    Stage navBar_Stage;
    Scene navBar_Scene, HomeScene, OldAgeList_Scene, OrphanCards_Scene, EventScene, fundraisescene, aboutUs_Scene,
            LoginPageScene;
    Runnable handleback;

    public void setNavBar_Stage(Stage navBar_Stage) {
        this.navBar_Stage = navBar_Stage;
    }

    public void setNavBar_Scene(Scene navBar_Scene) {
        this.navBar_Scene = navBar_Scene;
    }

    public void setHomeScene(Scene homeScene) {
        HomeScene = homeScene;
    }

    public void setOldAgeList_Scene(Scene oldAgeList_Scene) {
        OldAgeList_Scene = oldAgeList_Scene;
    }

    public void setOrphanCards_Scene(Scene orphanCards_Scene) {
        OrphanCards_Scene = orphanCards_Scene;
    }

    public void setEventScene(Scene eventScene) {
        EventScene = eventScene;
    }

    public void setLoginPageScene(Scene loginPageScene) {
        LoginPageScene = loginPageScene;
    }

    public void setFundraisescene(Scene fundraisescene) {
        this.fundraisescene = fundraisescene;
    }

    public void setAboutUs_Scene(Scene aboutUs_Scene) {
        this.aboutUs_Scene = aboutUs_Scene;
    }

    HBox createNavbar() {

        Text nav1 = new Text("HOME");
        nav1.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        //nav1.setFill(Color.WHITE);
        nav1.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        nav1.setOnMouseClicked(e -> {
            initHome();
            navBar_Stage.setScene(HomeScene);
        });

        Text nav2 = new Text("ORPHANAGE");
        //nav2.setFill(Color.WHITE);
        nav2.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        nav2.setOnMouseClicked(e -> {
            initOrphanCard();
            navBar_Stage.setScene(OrphanCards_Scene);
        });

        Text nav3 = new Text("OLD AGE");
        // nav3.setFill(Color.WHITE);
        nav3.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        nav3.setOnMouseClicked(event -> {
            initOldAgeList();
            navBar_Stage.setScene(OldAgeList_Scene);
        });

        Text nav4 = new Text("EVENTS");
        nav4.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        // nav4.setFill(Color.WHITE);
        nav4.setOnMouseClicked(event -> {
            System.out.println("Button clicked");
            initialize();
            navBar_Stage.setScene(EventScene);
        });

        Text nav5 = new Text("FUNDS RAISE");
        nav5.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        // nav5.setFill(Color.WHITE);
        nav5.setOnMouseClicked(event -> {
            System.out.println("Button clicked");
            initialize1();
            navBar_Stage.setScene(fundraisescene);
        });

        Text nav6 = new Text("ABOUT US");
        // nav6.setFill(Color.WHITE);
        nav6.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        nav6.setOnMouseClicked(event -> {
            initAboutUs();
            navBar_Stage.setScene(aboutUs_Scene);
        });

        Text nav7 = new Text("LOG OUT");
        // nav7.setFill(Color.WHITE);
        nav7.setFont(Font.font("Inter", FontWeight.SEMI_BOLD, 20));
        nav7.setOnMouseClicked(event -> {
            System.out.println("Log out button");
            initLogin();
            navBar_Stage.setScene(LoginPageScene);
        });

        HBox NAVR = new HBox(30, nav1, nav2, nav3, nav4, nav5, nav6, nav7);
        NAVR.setAlignment(Pos.CENTER_RIGHT);

        // NAVR.setAlignment(Pos.CENTER);

        // logo hbox
        VBox ib = new VBox(5);
        Image logo = new Image("assets\\Images\\Homepage\\logo1.png");
        ImageView imgv = new ImageView(logo);
        imgv.setFitWidth(100);
        imgv.setFitHeight(100);
        ib.getChildren().addAll(imgv);
        ib.setVisible(true);
        HBox logo1 = new HBox(600, ib, NAVR);// MAIN NAV BAR hBOX
        logo1.setStyle("-fx-background-color: rgb(250, 169, 169)");
        return logo1;
    }

    private void initHome() {
        System.out.println("Home button");
        HomePage homePage = new HomePage();
        homePage.setHomeStage(navBar_Stage);
        HomeScene = new Scene(homePage.createScene(), 1000, 800);
        homePage.setHomeScene(HomeScene);
    }

    private void initOrphanCard() {
        OrphanCards orphanCard = new OrphanCards();
        orphanCard.setOrphanCard_Stage(navBar_Stage);
        OrphanCards_Scene = new Scene(orphanCard.getOrphanCardsPane(), 1000, 800);
        orphanCard.setOrphanCard_Scene(OrphanCards_Scene);
    }

    private void initOldAgeList() {
        OldAgeHomeList oldAgeList = new OldAgeHomeList();
        oldAgeList.setOldAgeHomeList_Stage(navBar_Stage);
        OldAgeList_Scene = new Scene(oldAgeList.getOldAgeHomeListPane(), 1000, 800);
        oldAgeList.setOldAgeHomeList_Scene(OldAgeList_Scene);
    }

    private void initialize() {
        Events event = new Events();
        event.setEventstage(navBar_Stage);
        EventScene = new Scene(event.createScene(handleback), 1000, 800);
        event.setEventScene(EventScene);
    }

    private void initialize1() {
        FundRaise fund = new FundRaise();
        fund.setFundraisestage(navBar_Stage);
        fundraisescene = new Scene(fund.createscene(handleback), 1000, 800);
        fund.setFundraisescene(fundraisescene);
    }

    private void initAboutUs() {
        AboutUs aboutUs = new AboutUs();
        aboutUs.setAboutUs_Stage(navBar_Stage);
        aboutUs_Scene = new Scene(aboutUs.getAboutUsContent(handleback), 1000, 800);
        aboutUs.setAboutUs_Scene(aboutUs_Scene);
    }

    private void initLogin() {
        LoginPage loginPage = new LoginPage();
        loginPage.setLoginPageStage(navBar_Stage);
        try {
            loginPage.start(navBar_Stage);
            LoginPageScene = loginPage.LoginPageScene;
            loginPage.setLoginPageScene(LoginPageScene);
        } catch (Exception e) {
            e.printStackTrace();
}
}
}