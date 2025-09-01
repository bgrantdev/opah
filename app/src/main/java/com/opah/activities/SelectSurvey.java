package com.opah.activities;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Spinner;

/**
 * Created by brandon on 4/8/14.
 */
public class SelectSurvey extends AppCompatActivity {

    private Spinner weather_spinner;
    private Bundle bundle;
    private Button seatbelt_button, night_button, childseat_button, other_button;

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.select_survey);
        getActionBar().setTitle("Select Survey");
        seatbelt_button = (Button)findViewById(R.id.seatbelt_button);
        night_button = (Button)findViewById(R.id.night_button);
        childseat_button = (Button)findViewById(R.id.childseat_button);
        other_button = (Button)findViewById(R.id.other_button);
        weather_spinner = (Spinner)findViewById(R.id.weather_spinner);
        bundle = getIntent().getExtras();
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