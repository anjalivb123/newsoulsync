package com.meshminds;


import com.meshminds.View.OrphanageDetails;
import com.meshminds.Configuration.Initialization;
import com.meshminds.View.LoginPage;
import javafx.application.*;

public class Main {
    public static void main(String[] args) {
        try {
            Initialization.initializefirebase();
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("In main exception");

        }

        System.out.println("Hello world!");
        Application.launch(LoginPage.class, args);

    }

}