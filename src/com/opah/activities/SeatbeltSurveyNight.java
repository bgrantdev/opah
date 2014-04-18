package com.opah.activities;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import au.com.bytecode.opencsv.CSVWriter;
import com.opah.utilities.Utilities;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Calendar;

/**
 * Created by brandon on 4/16/14.
 */
public class SeatbeltSurveyNight extends Activity {
    
    private CSVWriter csvwriter;
    private Calendar calendar;
    private int entry_count;
    private File out_put;
    private String code, description, island, time, weather;
    private TextView filename_view, entry_count_view;
    private RadioGroup car_group, number_group, belted_group, passenger_gender_group;
    private RadioButton passenger_button, both_button, no_passenger_button;



    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.seatbelt_survey_night);
        getActionBar().setTitle("Seatbelt Survey Night");
        initVariables();
    }
    
    public void initVariables(){
        filename_view = (TextView)findViewById(R.id.filename);
        entry_count_view = (TextView)findViewById(R.id.entry_count);
        if (Utilities.isExternalStorageWritable()){
            File file = Utilities.getAlbumStorageDir("opah");
            calendar = Calendar.getInstance();
            String filename = String.format("sbn_%d%d%d_%d%d.csv",
                    (calendar.get(Calendar.MONTH)+1),
                    calendar.get(Calendar.DAY_OF_MONTH),
                    calendar.get(Calendar.YEAR),
                    calendar.get(Calendar.HOUR_OF_DAY),
                    calendar.get(Calendar.MINUTE));
            filename_view.setText(filename);
            entry_count_view.setText("Entries: 0");
            out_put = new File(file, filename);
            try{
                csvwriter = new CSVWriter(new FileWriter(out_put, true));
            }
            catch (IOException e){
                Utilities.raiseErrorMessage(e.toString(), SeatbeltSurveyNight.this);
            }
        }
        car_group = (RadioGroup)findViewById(R.id.car_group);
        number_group = (RadioGroup)findViewById(R.id.number_group);
        belted_group = (RadioGroup)findViewById(R.id.belted_group);
        passenger_gender_group = (RadioGroup)findViewById(R.id.passenger_gender_group);
        passenger_button = (RadioButton)findViewById(R.id.passenger_button);
        both_button = (RadioButton)findViewById(R.id.both_button);
        no_passenger_button = (RadioButton)findViewById(R.id.no_passenger_button);
        if (getIntent().getExtras() != null){
            code = getIntent().getStringExtra("code");
            description = getIntent().getStringExtra("description");
            island = getIntent().getStringExtra("island");
            time = getIntent().getStringExtra("time");
            weather = getIntent().getStringExtra("weather");
        }
    }

    public void disable_belted_options(View view) {
        passenger_button.setEnabled(false);
        both_button.setEnabled(false);
        passenger_gender_group.setEnabled(false);
        no_passenger_button.setChecked(true);

    }

    public void enable_belted_buttons(View view) {
        passenger_button.setEnabled(true);
        both_button.setEnabled(true);
        passenger_gender_group.setEnabled(false);
    }
}