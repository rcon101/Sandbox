package com.example.calculator;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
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
import java.util.ArrayList;
import java.util.Collections;

import javax.net.ssl.HttpsURLConnection;

public class MainActivity extends AppCompatActivity {
    Button menu_btn, hit_btn, stand_btn, double_btn, split_btn, increase_btn, decrease_btn, max_btn;
    TextView menu_label, dealer_label, you_label, bet_label, bankroll_label;
    String mTag = this.getClass().toString();

    String main_content = "";

    int dealerValue=0;
    int youValue=0;
    int bet=50;
    int bankroll=500;
    String [] suits = {"♠", "♥", "♦", "♣"};
    String[] ranks = {"A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"};

    ArrayList<String> currentDeck;
    int numDecks=1;

    String tag;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tag = "MainActivity";

        dealer_label = findViewById(R.id.dealer_label);
        you_label = findViewById(R.id.you_label);
        bet_label = findViewById(R.id.bet_label);
        bet_label.setText("Bet: " + bet);
        bankroll_label = findViewById(R.id.bankroll_label);
        bankroll_label.setText("Bankroll: " + bankroll);

        hit_btn = findViewById(R.id.hit_btn);
        hit_btn.setOnClickListener(view -> hitBtnClicked());
        stand_btn = findViewById(R.id.stand_btn);
        double_btn = findViewById(R.id.double_btn);
        split_btn = findViewById(R.id.split_btn);
        increase_btn = findViewById(R.id.increase_btn);
        decrease_btn = findViewById(R.id.decrease_btn);
        max_btn = findViewById(R.id.max_btn);

        menu_label = findViewById(R.id.menu_label);
        menu_label.setOnClickListener(v -> createEparkSessionPopupEvent(v));

        createShoe(numDecks);
    }

    public void createEparkSessionPopupEvent(View v) {
            String method = "createEparkSessionPopupEvent";
            CharSequence viewText = ((TextView) v).getText();
            Log.d(tag, (String) viewText);

            PopupMenu popup = new PopupMenu(this, v);
            popup.inflate(R.menu.popup_menu);
            popup.setOnMenuItemClickListener(item -> {
                if(item.getItemId() == R.id.action_issueTicket) {
                    Log.d(tag, "issueTicket");
                    Intent intent = new Intent(this, IssueTicket.class);
                    startActivity(intent);
                    return true;
                }
                else if (item.getItemId() == R.id.action_overtime ) {
                    Log.d(tag, "overtime");
                    ArrayList<String> epark_data = new ArrayList<>();
                    epark_data.add("3XD179");
                    epark_data.add("Lot: Church St");
                    epark_data.add("Spot: 22");
                    epark_data.add("12:00pm");
                    epark_data.add("1:00pm");
                    OverTime.startFromEparkSession(this, epark_data);
                    return true;
                }
                return false;
            });
            popup.show();
    }

    public void createShoe(int numDecks) {
        ArrayList<String> deck = new ArrayList<>();
        for(int i=0; i<numDecks; i++) {
            for(String suit : suits) {
                for(String rank : ranks) {
                    deck.add(rank+suit);
                }
            }
        }
        Collections.shuffle(deck);
        currentDeck = deck;
    }

    public String drawNextCard() {
        String card = currentDeck.remove(0);
        if(currentDeck.size() < 1) {
            createShoe(numDecks);
        }
        return card;
    }

    public int getCardValueFromText(String s) {
        int output = 0;
        char c = s.charAt(0);
        if(s.charAt(1) == '0' || c == 'K' || c == 'Q' || c == 'J') {
            output = 10;
            return output;
        }
        if(c == 'A') {
            output = 11;
            return output;
        }
        output = c - '0';
        return output;

    }

    public void hitBtnClicked() {
        String currentHandText = (String) you_label.getText();
        String newCard = drawNextCard();
        currentHandText += "" + newCard;
        int newCardValue = getCardValueFromText(newCard);
        you_label.setText("" + currentHandText + "  " + youValue);
    }
    public void standBtnClicked() {

    }
    public void doubleBtnClicked() {

    }
    public void splitBtnClicked() {

    }
    public void increaseBtnClicked() {

    }
    public void decreaseBtnClicked() {

    }
    public void maxBtnClicked() {

    }

}