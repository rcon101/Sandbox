package com.example.calculator;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class OverTime extends AppCompatActivity {

    TextView main_label;
    String tag;

    ArrayList<String> eparkSessionData;

    public static void startFromEparkSession(Context context, ArrayList<String> epark_data) {
        Intent intent = new Intent(context, OverTime.class);
        intent.putExtra("eparkSessionData", epark_data);
        context.startActivity(intent);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        tag = "Overtime";
        eparkSessionData = new ArrayList<>();
        Log.d(tag, "onCreate called");
        super.onCreate(savedInstanceState);
        Bundle extras = getIntent().getExtras();
        eparkSessionData = (ArrayList<String>)extras.get("eparkSessionData");
        Log.d(tag, "super.onCreate called");
        setContentView(R.layout.overtime);
        Log.d(tag, "setContentView called");
        Log.d(tag, "Overtime activity started successfully");
        Log.d(tag, "eparkSessionData plate: " + eparkSessionData.get(0));
        Log.d(tag, "eparkSessionData lot: " + eparkSessionData.get(1));
        Log.d(tag, "eparkSessionData space: " + eparkSessionData.get(2));
        Log.d(tag, "eparkSessionData time_start: " + eparkSessionData.get(3));
        Log.d(tag, "eparkSessionData time_end: " + eparkSessionData.get(4));
    }
}
