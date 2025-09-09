package com.opah.activities;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;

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
            seatbeltButton.setVisibility(View.GONE);
            childseatButton.setEnabled(false);

        }
        if(time.equalsIgnoreCase("day")){
            nightButton.setVisibility(View.GONE);
        }
    }

    public void launch_seatbelt_survey(View view) {
        String weather = weatherSpinner.getSelectedItem().toString();
        bundle.putString("weather", weather);
        Intent intent = new Intent(this, SeatbeltSurvey.class);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    public void launch_seatbelt_night_survey(View view) {
        String weather = weatherSpinner.getSelectedItem().toString();
        bundle.putString("weather", weather);
        Intent intent = new Intent(this, SeatbeltSurveyNight.class);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    public void launch_misc_survey(View view) {
        String weather = weatherSpinner.getSelectedItem().toString();
        bundle.putString("weather", weather);
        Intent intent = new Intent(this, OtherSurvey.class);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    public void launch_childseat_survey(View view) {
        String weather = weatherSpinner.getSelectedItem().toString();
        bundle.putString("weather", weather);
        Intent intent = new Intent(this, ChildseatSurvey.class);
        intent.putExtras(bundle);
        startActivity(intent);
    }

}