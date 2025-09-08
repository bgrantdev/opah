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

    private Spinner weather_spinner;
    private Bundle bundle;
    private Button seatbelt_button, night_button, childseat_button, other_button;
    private TextView site_code_display, site_description_display, site_island_display, site_time_display;

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.select_survey);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Select Survey");
        }
        seatbelt_button = (Button)findViewById(R.id.seatbelt_button);
        night_button = (Button)findViewById(R.id.night_button);
        childseat_button = (Button)findViewById(R.id.childseat_button);
        other_button = (Button)findViewById(R.id.other_button);
        weather_spinner = (Spinner)findViewById(R.id.weather_spinner);
        
        // Initialize site information TextViews
        site_code_display = (TextView)findViewById(R.id.site_code_display);
        site_description_display = (TextView)findViewById(R.id.site_description_display);
        site_island_display = (TextView)findViewById(R.id.site_island_display);
        site_time_display = (TextView)findViewById(R.id.site_time_display);
        
        bundle = getIntent().getExtras();
        
        // Populate site information from bundle
        if (bundle != null) {
            String code = bundle.getString("code", "N/A");
            String description = bundle.getString("description", "N/A");
            String island = bundle.getString("island", "N/A");
            String time = bundle.getString("time", "N/A");
            
            site_code_display.setText(code);
            site_description_display.setText(description);
            site_island_display.setText(island);
            site_time_display.setText(time);
        }
        String time = bundle.getString("time");
        if (time.equalsIgnoreCase("night")){
            weather_spinner.setEnabled(false);
            seatbelt_button.setEnabled(false);
            childseat_button.setEnabled(false);

        }
        if(time.equalsIgnoreCase("day")){
            night_button.setEnabled(false);
        }
    }

    public void launch_seatbelt_survey(View view) {
        String weather = weather_spinner.getSelectedItem().toString();
        bundle.putString("weather", weather);
        Intent intent = new Intent(this, SeatbeltSurvey.class);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    public void launch_seatbelt_night_survey(View view) {
        String weather = weather_spinner.getSelectedItem().toString();
        bundle.putString("weather", weather);
        Intent intent = new Intent(this, SeatbeltSurveyNight.class);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    public void launch_misc_survey(View view) {
        String weather = weather_spinner.getSelectedItem().toString();
        bundle.putString("weather", weather);
        Intent intent = new Intent(this, OtherSurvey.class);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    public void launch_childseat_survey(View view) {
        String weather = weather_spinner.getSelectedItem().toString();
        bundle.putString("weather", weather);
        Intent intent = new Intent(this, ChildseatSurvey.class);
        intent.putExtras(bundle);
        startActivity(intent);
    }

}