package com.opah.activities;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import java.util.Calendar;

/**
 * Created by brandon on 4/8/14.
 */
public class SelectSurvey extends AppCompatActivity {

    private Spinner weatherSpinner;
    private Bundle bundle;
    private Button seatbeltButton, nightButton, childseatButton, otherButton;
    private TextView siteCodeDisplay, siteDescriptionDisplay, siteIslandDisplay, siteTimeDisplay;

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.select_survey);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Select Survey");
        }
        seatbeltButton = (Button)findViewById(R.id.seatbelt_button);
        nightButton = (Button)findViewById(R.id.night_button);
        childseatButton = (Button)findViewById(R.id.childseat_button);
        otherButton = (Button)findViewById(R.id.other_button);
        weatherSpinner = (Spinner)findViewById(R.id.weather_spinner);
        
        // Initialize site information TextViews
        siteCodeDisplay = (TextView)findViewById(R.id.site_code_display);
        siteDescriptionDisplay = (TextView)findViewById(R.id.site_description_display);
        siteIslandDisplay = (TextView)findViewById(R.id.site_island_display);
        siteTimeDisplay = (TextView)findViewById(R.id.site_time_display);
        
        bundle = getIntent().getExtras();
        
        // Populate site information from bundle
        if (bundle != null) {
            String code = bundle.getString("code", "N/A");
            String description = bundle.getString("description", "N/A");
            String island = bundle.getString("island", "N/A");
            String time = bundle.getString("time", "N/A");
            
            siteCodeDisplay.setText(code);
            siteDescriptionDisplay.setText(description);
            siteIslandDisplay.setText(island);
            siteTimeDisplay.setText(time);
        }
        String time = bundle.getString("time");
        if (time.equalsIgnoreCase("night")){
            weatherSpinner.setEnabled(false);
            childseatButton.setEnabled(false);
        }
    }

    private boolean isWeatherSelected() {
        String time = bundle.getString("time");
        // Skip validation for night surveys since weather is disabled
        if (time != null && time.equalsIgnoreCase("night")) {
            return true;
        }

        String weather = weatherSpinner.getSelectedItem().toString();
        if (weather == null || weather.trim().isEmpty()) {
            Toast.makeText(this, "Please select weather conditions before proceeding", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }

    private boolean isWithinAllowedTime() {
        Calendar calendar = Calendar.getInstance();
        int currentHour = calendar.get(Calendar.HOUR_OF_DAY);
        int currentMinute = calendar.get(Calendar.MINUTE);

        // Check if time is between 7:00 AM (7:00) and 5:29 PM (17:29)
        if (currentHour < 7 || currentHour > 17 || (currentHour == 17 && currentMinute >= 30)) {
            new AlertDialog.Builder(this)
                .setTitle("Survey Not Available")
                .setMessage("This survey can only be launched between 7:00 AM and 5:29 PM.")
                .setPositiveButton("OK", null)
                .show();
            return false;
        }
        return true;
    }

    private boolean isWithinNightSurveyTime() {
        Calendar calendar = Calendar.getInstance();
        int currentHour = calendar.get(Calendar.HOUR_OF_DAY);
        int currentMinute = calendar.get(Calendar.MINUTE);

        // Check if time is between 6:00 PM (18:00) and 11:19 PM (23:19)
        if (currentHour < 18 || currentHour > 23 || (currentHour == 23 && currentMinute >= 20)) {
            new AlertDialog.Builder(this)
                .setTitle("Survey Not Available")
                .setMessage("This survey can only be launched between 6:00 PM and 11:19 PM.")
                .setPositiveButton("OK", null)
                .show();
            return false;
        }
        return true;
    }

    private boolean isWithinChildseatSurveyTime() {
        Calendar calendar = Calendar.getInstance();
        int currentHour = calendar.get(Calendar.HOUR_OF_DAY);

        // Check if time is between 7:00 AM and 9:00 AM
        if (currentHour < 7 || currentHour >= 9) {
            new AlertDialog.Builder(this)
                .setTitle("Survey Not Available")
                .setMessage("This survey can only be launched between 7:00 AM and 9:00 AM.")
                .setPositiveButton("OK", null)
                .show();
            return false;
        }
        return true;
    }

    public void launch_seatbelt_survey(View view) {
        if (!isWithinAllowedTime()) {
            return;
        }
        if (!isWeatherSelected()) {
            return;
        }
        String weather = weatherSpinner.getSelectedItem().toString();
        bundle.putString("weather", weather);
        Intent intent = new Intent(this, SeatbeltSurvey.class);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    public void launch_seatbelt_night_survey(View view) {
        if (!isWithinNightSurveyTime()) {
            return;
        }
        // Night surveys don't require weather selection
        Intent intent = new Intent(this, SeatbeltSurveyNight.class);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    public void launch_misc_survey(View view) {
        if (!isWeatherSelected()) {
            return;
        }
        String weather = weatherSpinner.getSelectedItem().toString();
        bundle.putString("weather", weather);
        Intent intent = new Intent(this, OtherSurvey.class);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    public void launch_childseat_survey(View view) {
        if (!isWithinChildseatSurveyTime()) {
            return;
        }
        if (!isWeatherSelected()) {
            return;
        }
        String weather = weatherSpinner.getSelectedItem().toString();
        bundle.putString("weather", weather);
        Intent intent = new Intent(this, ChildseatSurvey.class);
        intent.putExtras(bundle);
        startActivity(intent);
    }

}