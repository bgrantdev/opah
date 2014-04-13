package com.opah.activities;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import au.com.bytecode.opencsv.CSVWriter;
import com.opah.utilities.Utilities;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Calendar;
import java.util.Date;

/**
 * Created by brandon on 4/10/14.
 */
public class SeatbeltSurvey extends Activity {

    private RadioGroup car_group, number_group, belted_group;
    private String code, description, island, time, weather;
    private File out_put;
    private CSVWriter csvwriter;


    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.seatbelt_survey);
        if (Utilities.isExternalStorageWritable()){
            File file = Utilities.getAlbumStorageDir("opah");
            Date dateTime = new Date();
            Calendar calendar = Calendar.getInstance();
            int date = calendar.get(Calendar.);
            Utilities.raiseErrorMessage(Integer.toString(date), this);
            out_put = new File(file, "opah_file.csv");
            try{
                csvwriter = new CSVWriter(new FileWriter(out_put));
            }
            catch (IOException e){
                Utilities.raiseErrorMessage(e.toString(), SeatbeltSurvey.this);
            }
        }
        car_group = (RadioGroup)findViewById(R.id.car_group);
        number_group = (RadioGroup)findViewById(R.id.number_group);
        belted_group = (RadioGroup)findViewById(R.id.belted_group);
        if (getIntent().getExtras() != null){
            code = getIntent().getStringExtra("code");
            description = getIntent().getStringExtra("description");
            island = getIntent().getStringExtra("island");
            time = getIntent().getStringExtra("time");
            weather = getIntent().getStringExtra("weather");
        }
    }


    public void add_record(View view) {
        RadioButton car_button = (RadioButton)findViewById(car_group.getCheckedRadioButtonId());
        RadioButton number_button = (RadioButton)findViewById(number_group.getCheckedRadioButtonId());
        RadioButton belted_button = (RadioButton)findViewById(belted_group.getCheckedRadioButtonId());
        String [] entry = {car_button.getText().toString(), number_button.getText().toString(), belted_button.getText().toString()};
        csvwriter.writeNext(entry);
    }

}