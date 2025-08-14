package com.example.calculator;

import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;

public class IssueTicket extends AppCompatActivity {
    String tag;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        tag = "IssueTicket";
        Log.d(tag, "onCreate called");
        super.onCreate(savedInstanceState);
        Log.d(tag, "super.onCreate called");
        setContentView(R.layout.issue_ticket);
        Log.d(tag, "setContentView called");
        Log.d(tag, "IssueTicket activity started successfully");
    }
}
