package com.meshminds.Controller;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.stream.Collectors;

import com.google.api.core.ApiFuture;
import com.google.auth.oauth2.AccessToken;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.cloud.firestore.WriteResult;
import com.google.cloud.storage.Storage;
import com.google.firebase.cloud.FirestoreClient;
import com.meshminds.Configuration.Initialization;

import javafx.scene.control.TextField;

public class Dataservice {
    static Firestore db = FirestoreClient.getFirestore();
    
    // 🔐 Get access token for Firebase Storage upload
    public static String getAccessToken() throws IOException {
        FileInputStream serviceAccount = new FileInputStream("soul_sync\\src\\main\\resources\\Firebase.json");

        GoogleCredentials credentials = GoogleCredentials.fromStream(serviceAccount)
                .createScoped(Collections.singletonList("https://www.googleapis.com/auth/cloud-platform"));

        credentials.refreshIfExpired();
        AccessToken token = credentials.getAccessToken();

        if (token != null) {
            return token.getTokenValue();
        } else {
            throw new RuntimeException("Failed to retrieve access token from credentials.");
        }
    }

    public void adddata(String collection, String Document, Map<String, Object> data)
            throws InterruptedException, ExecutionException {
        DocumentReference docref = db.collection(collection).document(Document);
        ApiFuture<WriteResult> result = docref.set(data);
        result.get();
        System.out.println("Data added");
    }

    public void adddata1(String collection, String Document, Map<String, Object> data)
            throws InterruptedException, ExecutionException {
        DocumentReference docref = db.collection(collection).document(Document);
        ApiFuture<WriteResult> result = docref.set(data);
        result.get();
        System.out.println("Data added");
    }

    public void addmission(String collection, TextField nameField, Map<String, Object> data)
            throws InterruptedException, ExecutionException {
        DocumentReference docref = db.collection(collection).document();
        ApiFuture<WriteResult> result = docref.set(data);
        result.get();
        System.out.println("Data added");
    }

    public void OldAge(String collection, String Document, Map<String, Object> data)
            throws InterruptedException, ExecutionException {
        DocumentReference docref = db.collection(collection).document(Document);
        ApiFuture<WriteResult> result = docref.set(data);
        result.get();
        System.out.println("Data added");
    }

    

    public DocumentSnapshot getData(String collection, String Document)
            throws InterruptedException, ExecutionException {
        DocumentReference docref = db.collection(collection).document(Document);
        ApiFuture<DocumentSnapshot> result = docref.get();
        return result.get();
    }

    public List<QueryDocumentSnapshot> getAllData(String collectionName) throws Exception {
        return db.collection(collectionName).get().get().getDocuments();
    }

    public void handlesignup(String username, String email, String password)
            throws InterruptedException, ExecutionException {
        Dataservice ds = new Dataservice();

        Map<String, Object> signupdata = new HashMap<>();
        signupdata.put("username", username);
        signupdata.put("email", email);
        signupdata.put("password", password);

        ds.adddata("Users", username, signupdata); // Document ID = username
    }

    public void updateDocumentFields(String collection, String documentId, Map<String, Object> updates)
            throws InterruptedException, ExecutionException {
        DocumentReference docRef = db.collection(collection).document(documentId);
        ApiFuture<WriteResult> writeResult = docRef.update(updates);
        writeResult.get();
    }

    public DocumentSnapshot getDocument(String collection, String Document)
            throws InterruptedException, ExecutionException {
        if (db == null) {
            System.err.println("Firestore database is not initialized.");
            throw new IllegalStateException("Firestore is null. Make sure initializefirebase() is called first.");
        }
        DocumentReference docRef = db.collection(collection).document(Document);
        ApiFuture<DocumentSnapshot> future = docRef.get();
        return future.get();
    }

    public void deleteDocument(String collection, String documentId)
            throws InterruptedException, ExecutionException {
        if (db == null) {
            System.err.println("Firestore database is null.");
            throw new IllegalStateException("Firestore is null.");
        }

        System.out.println("Deleting document '" + documentId + "' from collection '" + collection + "'");
        DocumentReference docRef = db.collection(collection).document(documentId);
        ApiFuture<WriteResult> deleteResult = docRef.delete();
        deleteResult.get();
        System.out.println("Document deleted successfully.");
    }
     public static Firestore getFirestoreInstance() {
        if (db == null) { /* handle not initialized or re-init */ }
        return db;
    }

    public static Firestore getStorageInstance() { // This returns com.google.cloud.storage.Storage
        try {
            if (db == null) { /* handle not initialized or re-init */ }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return db;
    }

    public static Firestore getStorageBucketId() {
        if (db == null) { /* handle not initialized or re-init */ }
        return db;
    }

      public List<Map<String, Object>> getDocumentsFromSubcollection(String parentCollectionName, String parentDocumentId, String subCollectionName)
            throws InterruptedException, ExecutionException {
        if (db == null) {
            System.err.println("Firestore database is not initialized.");
            return null;
        }
        ApiFuture<QuerySnapshot> future = db.collection(parentCollectionName)
                .document(parentDocumentId)
                .collection(subCollectionName)
                .get();
        // Convert QueryDocumentSnapshot to Map<String, Object>
        return future.get().getDocuments().stream()
                .map(QueryDocumentSnapshot::getData)
                .collect(Collectors.toList());
    }
    public void addDocumentToSubcollection1(String parentCollectionName, String parentDocumentId,
                                           String subCollectionName, String subDocumentId, Map<String, Object> data)
            throws InterruptedException, ExecutionException {
        if (db == null) {
            System.err.println("Firestore database is not initialized.");
            return;
        }
        db.collection(parentCollectionName).document(parentDocumentId)
                .collection(subCollectionName).document(subDocumentId).set(data).get();
        System.out.println("Document '" + subDocumentId + "' added/updated in subcollection '" + subCollectionName +
                "' under parent document '" + parentDocumentId + "' in collection '" + parentCollectionName + "'.");
    }
     public void addDocument1(String collectionName, String documentId, Map<String, Object> data)
            throws InterruptedException, ExecutionException {
        if (db == null) {
            System.err.println("Firestore database is not initialized.");
            throw new IllegalStateException("Firestore is null. Make sure initializefirebase() is called first.");
        }
        DocumentReference docRef = db.collection(collectionName).document(documentId);
        ApiFuture<WriteResult> result = docRef.set(data);
        result.get(); // Wait for the write to complete
        System.out.println("Document '" + documentId + "' added/updated in collection '" + collectionName + "'.");
    }

    /**
     * Adds a new document to a specified subcollection with an auto-generated ID.
     * This is useful for adding new items (like facilities, gallery images, events)
     * where a unique ID is automatically assigned by Firestore.
     *
     * @param parentCollectionName The name of the parent collection (e.g., "Orphanage Details").
     * @param parentDocumentId The ID of the parent document (e.g., the orphanage's name/ID).
     * @param subCollectionName The name of the subcollection (e.g., "facilities", "gallery", "events").
     * @param data A Map containing the data for the new document.
     * @throws InterruptedException If the current thread is interrupted while waiting.
     * @throws ExecutionException If the computation threw an exception.
     */
    public void addSubcollectionDocument1(String parentCollectionName, String parentDocumentId,
                                         String subCollectionName, Map<String, Object> data)
            throws InterruptedException, ExecutionException {
        if (db == null) {
            System.err.println("Firestore database is not initialized.");
            throw new IllegalStateException("Firestore is null. Make sure initializefirebase() is called first.");
        }
        DocumentReference newDocRef = db.collection(parentCollectionName)
                .document(parentDocumentId)
                .collection(subCollectionName)
                .document(); // This creates a document with an auto-generated ID

        ApiFuture<WriteResult> result = newDocRef.set(data);
        result.get(); // Wait for the write to complete
        System.out.println("Document added to subcollection '" + subCollectionName +
                "' under parent document '" + parentDocumentId + "' with auto-generated ID: " + newDocRef.getId());
    }

    /**
     * Retrieves a single document from a specified collection.
     *
     * @param collectionName The name of the Firestore collection.
     * @param documentId The ID of the document to retrieve.
     * @return A DocumentSnapshot containing the document data, or null if not found.
     * @throws InterruptedException If the current thread is interrupted while waiting.
     * @throws ExecutionException If the computation threw an exception.
     */
    public DocumentSnapshot getDocument1(String collectionName, String documentId)
            throws InterruptedException, ExecutionException {
        if (db == null) {
            System.err.println("Firestore database is not initialized.");
            throw new IllegalStateException("Firestore is null. Make sure initializefirebase() is called first.");
        }
        DocumentReference docRef = db.collection(collectionName).document(documentId);
        ApiFuture<DocumentSnapshot> future = docRef.get();
        return future.get(); // Wait for the read to complete and return the snapshot
    }

    /**
     * Retrieves all documents from a specified subcollection.
     *
     * @param parentCollectionName The name of the parent collection.
     * @param parentDocumentId The ID of the parent document.
     * @param subCollectionName The name of the subcollection to retrieve documents from.
     * @return A List of Maps, where each Map represents a document's data.
     * @throws InterruptedException If the current thread is interrupted while waiting.
     * @throws ExecutionException If the computation threw an exception.
     */
    public List<Map<String, Object>> getDocumentsFromSubcollection1(String parentCollectionName, String parentDocumentId, String subCollectionName)
            throws InterruptedException, ExecutionException {
        if (db == null) {
            System.err.println("Firestore database is not initialized.");
            throw new IllegalStateException("Firestore is null.");
        }
        ApiFuture<QuerySnapshot> future = db.collection(parentCollectionName)
                .document(parentDocumentId)
                .collection(subCollectionName)
                .get();
        // Convert QueryDocumentSnapshot to Map<String, Object>
        return future.get().getDocuments().stream()
                .map(QueryDocumentSnapshot::getData)
                .collect(Collectors.toList());
    }

  

   
    


  
    
}
