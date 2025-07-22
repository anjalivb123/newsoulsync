
package com.meshminds.Configuration;

import java.io.FileInputStream;
import java.io.IOException;
//import java.util.concurrent.ExecutionException;
import java.util.Map;
import java.util.concurrent.ExecutionException;

import com.google.api.core.ApiFuture;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.DocumentReference;
//import com.google.cloud.firestore.Firestore;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
//import com.google.firebase.cloud.FirestoreClient;

public class Initialization {
    // static{
    // try{
    // initializeFirebase();
    // }catch(IOException e){
    // e.printStackTrace();
    // }
    // }
    public static void initializeFirebase() throws IOException {
        // FileInputStream serviceAccount =
        // new FileInputStream("path/to/serviceAccountKey.json");

        // FirebaseOptions options = new FirebaseOptions.Builder()
        // .setCredentials(GoogleCredentials.fromStream(serviceAccount))
        // .build();

        // FirebaseApp.initializeApp(options);

        FileInputStream serviceAccount = new FileInputStream("soul_sync\\src\\main\\resources\\Firebase.json");

        FirebaseOptions options = FirebaseOptions.builder()
                .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                .build();

        FirebaseApp.initializeApp(options);

    }

    public void adddata(String collection, String Document, Map<String, Object> data)throws InterruptedException, ExecutionException {
        DocumentReference docref = db.collection(collection).document(Document);
        ApiFuture<WriteResult> result = docref.set(data);
        result.get();
        System.out.println("data added");
    }
}