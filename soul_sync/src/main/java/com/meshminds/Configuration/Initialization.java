package com.meshminds.Configuration;

import java.io.FileInputStream;
import java.io.IOException;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;




public class Initialization {





    public static void initializefirebase() {
        try {
            FileInputStream serviceAccount = new FileInputStream("soul_sync\\src\\main\\resources\\Firebase.json");

            FirebaseOptions options = FirebaseOptions.builder()
                    .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                    .build();

            FirebaseApp.initializeApp(options);
            

            System.out.println("Firebase initialized successfully");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    



    

   

    
}
