package com.opah.activities;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Spinner;

/**
 * Created by brandon on 4/8/14.
 */
public class SelectSurvey extends Activity {

    private Spinner weather_spinner;
    private String code, description, island, time;
    private Bundle bundle;

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.select_survey);
        weather_spinner = (Spinner)findViewById(R.id.weather_spinner);
        bundle = getIntent().getExtras();
    }

    public void launch_seatbelt_survey(View view) {
        String weather = weather_spinner.getSelectedItem().toString();
        bundle.putString("weather", weather);
        Intent intent = new Intent(this, SeatbeltSurvey.class);
        startActivity(intent);
    }

    public void launch_seatbelt_night_survey(View view) {
        String weather = weather_spinner.getSelectedItem().toString();
        bundle.putString("weather", weather);
        Intent intent = new Intent(this, SeatbeltSurvey.class);
        startActivity(intent);
    }

    public void launch_misc_survey(View view) {
        String weather = weather_spinner.getSelectedItem().toString();
        bundle.putString("weather", weather);
        Intent intent = new Intent(this, SeatbeltSurvey.class);
        startActivity(intent);
    }

    public void launch_childseat_survey(View view) {
        String weather = weather_spinner.getSelectedItem().toString();
        bundle.putString("weather", weather);
        Intent intent = new Intent(this, SeatbeltSurvey.class);
        startActivity(intent);
    }

}