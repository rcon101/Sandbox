package com.example.calculator;

import androidx.appcompat.app.AppCompatActivity;

import android.nfc.Tag;
import android.os.Bundle;
import android.text.Layout;
import android.util.Log;
import android.view.View;
import android.widget.*;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

import javax.net.ssl.HttpsURLConnection;

public class MainActivity extends AppCompatActivity {
    Button main_btn;
    TextView result_view;
    String mTag = this.getClass().toString();

    String main_content = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        main_btn = findViewById(R.id.main_btn);
        main_btn.setOnClickListener(view -> displayContent(main_content));

        result_view = findViewById(R.id.result_view);
    }

    private void displayContent(String s) {
        try {
            main_content = getUrlContent();
        } catch (Exception e) {
            Log.d(mTag, e.getLocalizedMessage() + "");
        }
        result_view.setText(main_content);
    }

    private String getUrlContent() throws Exception {
        URL url = new URL("https://www.google.com");
        HttpsURLConnection conn = (HttpsURLConnection) url.openConnection();
        Log.d(mTag, "connection created");
        conn.setRequestMethod("GET");
        conn.setConnectTimeout(5000);
        conn.setReadTimeout(5000);
        Log.d(mTag, "setReadTimeout");
        int responseCode = conn.getResponseCode();
        Log.d(mTag, "response code: " + responseCode);
        InputStream in = conn.getInputStream();
        BufferedReader reader = new BufferedReader(new InputStreamReader(in));
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            sb.append(line).append("\n");
        }
        reader.close();
        conn.disconnect();
        return sb.toString();

    }
}