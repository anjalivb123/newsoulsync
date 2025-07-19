package com.meshminds.Controller;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class SignInController {
    String APIKEY = "AIzaSyDIAGkYy66eGA6gOpzffQ2FJ1zI-BKFhLM";

    public boolean SignUpWithEmailPassword(String email, String password) {
        try {
            URL url = new URL(
                    "https://identitytoolkit.googleapis.com/v1/accounts:signUp?key=" + APIKEY);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("POST");
            con.setRequestProperty("Content-Type", "application/json");
            con.setDoOutput(true);
            String Payload = String.format("{\"email\":\"%s\",\"password\":\"%s\",\"returnSecureToken\":true}", email,
                    password);
            OutputStream os = null;
            os = con.getOutputStream();
            os.write(Payload.getBytes());
            int respondCode = con.getResponseCode();
            if (respondCode == 200) {
                return true;
            } else {
                try (BufferedReader br = new BufferedReader(new InputStreamReader(con.getErrorStream()))) {
                    String line;
                    while ((line = br.readLine()) != null) {
                        System.out.println(line);
                    }

                }
                return false;

            }

        } catch (Exception e) {

        }
        return false;

    }

    public boolean SignInWithEmailPassword(String email, String password) {
        try {
            URL url = new URL(
                    "https://identitytoolkit.googleapis.com/v1/accounts:signInWithPassword?key=AIzaSyDIAGkYy66eGA6gOpzffQ2FJ1zI-BKFhLM");
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("POST");
            con.setRequestProperty("Content-Type", "application/json");
            con.setDoOutput(true);
            String Payload = String.format("{\"email\":\"%s\",\"password\":\"%s\",\"returnSecureToken\":true}", email,
                    password);
            OutputStream os = null;
            os = con.getOutputStream();
            os.write(Payload.getBytes());
            int respondCode = con.getResponseCode();
            if (respondCode == 200) {
                return true;
            } else {
                try (BufferedReader br = new BufferedReader(new InputStreamReader(con.getErrorStream()))) {
                    String line;
                    while ((line = br.readLine()) != null) {
                        System.out.println(line);
                    }

                }
                return false;

            }

        } catch (Exception e) {

        }
        return false;

    }

}
