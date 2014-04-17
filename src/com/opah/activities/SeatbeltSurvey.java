package com.opah.activities;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.ToggleButton;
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
    private TextView filename_view, entry_count_view;
    private String code, description, island, time, weather;
    private File out_put;
    private CSVWriter csvwriter;
    private Calendar cal;
    private int entry_count;
    private RadioButton passenger_button, both_button;


    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.seatbelt_survey);
        getActionBar().setTitle("Seatbelt Survey");
        initVariables();
    }


    private void initVariables() {
        filename_view = (TextView)findViewById(R.id.filename);
        entry_count_view = (TextView)findViewById(R.id.entry_count);
        if (Utilities.isExternalStorageWritable()){
            File file = Utilities.getAlbumStorageDir("opah");
            cal = Calendar.getInstance();
            String filename = String.format("sb_%d%d%d_%d%d.csv",
                    (cal.get(Calendar.MONTH)+1),
                    cal.get(Calendar.DAY_OF_MONTH),
                    cal.get(Calendar.YEAR),
                    cal.get(Calendar.HOUR_OF_DAY),
                    cal.get(Calendar.MINUTE));
            filename_view.setText(filename);
            entry_count_view.setText("Entries: 0");
            out_put = new File(file, filename);
            try{
                csvwriter = new CSVWriter(new FileWriter(out_put, true));
            }
            catch (IOException e){
                Utilities.raiseErrorMessage(e.toString(), SeatbeltSurvey.this);
            }
        }
        car_group = (RadioGroup)findViewById(R.id.car_group);
        number_group = (RadioGroup)findViewById(R.id.number_group);
        belted_group = (RadioGroup)findViewById(R.id.belted_group);
        passenger_button = (RadioButton)findViewById(R.id.passenger_button);
        both_button = (RadioButton)findViewById(R.id.both_button);
        if (getIntent().getExtras() != null){
            code = getIntent().getStringExtra("code");
            description = getIntent().getStringExtra("description");
            island = getIntent().getStringExtra("island");
            time = getIntent().getStringExtra("time");
            weather = getIntent().getStringExtra("weather");
        }
    }


    public void add_record(View view) {
        RadioButton number_button = (RadioButton)findViewById(number_group.getCheckedRadioButtonId());
        RadioButton belted_button = (RadioButton)findViewById(belted_group.getCheckedRadioButtonId());
        String [] entry = create_entry();
        entry[entry.length-1] = Utilities.CSV.seatbelt_get_code(number_button.getText().toString(), belted_button.getText().toString());
        csvwriter.writeNext(entry);
        entry_count++;
        entry_count_view.setText(String.format("Entries: %d", entry_count));
    }

    public void add_common_record(View view){
        String [] entry = create_entry();
        entry[entry.length-1] = Utilities.CSV.common_case_code;
        csvwriter.writeNext(entry);
        entry_count++;
        entry_count_view.setText(String.format("Entries: %d", entry_count));
    }

    public void add_unsure_record(View view){
        String [] entry = create_entry();
        entry[entry.length-1] = Utilities.CSV.unsure_code;
        csvwriter.writeNext(entry);
        entry_count++;
        entry_count_view.setText(String.format("Entries: %d", entry_count));
    }

    public String [] create_entry(){
        RadioButton car_button = (RadioButton)findViewById(car_group.getCheckedRadioButtonId());
        RadioButton number_button = (RadioButton)findViewById(number_group.getCheckedRadioButtonId());
        RadioButton belted_button = (RadioButton)findViewById(belted_group.getCheckedRadioButtonId());
        ToggleButton cell_button = (ToggleButton)findViewById(R.id.cell_button);
        String [] entry = {
                Integer.toString(entry_count),
                code,
                Utilities.CSV.weekdayToInt(cal.get(Calendar.DAY_OF_WEEK)),
                Utilities.CSV.daytimeToInt(cal.get(Calendar.HOUR_OF_DAY)),
                Utilities.CSV.weatherToInt(weather, this),
                Utilities.CSV.islandToInt(island, this),
                Utilities.CSV.vehicleToInt(car_button.getText().toString(), this),
                Utilities.CSV.cellToInt(cell_button.isChecked(), this),
                "code placeholder",
        };
        return entry;
    }

    @Override
    public void onPause(){
        super.onPause();
        try {
            csvwriter.writeNext(Utilities.CSV.seatbelt_csv_columns);
            csvwriter.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void disable_belted_options(View view) {
        passenger_button.setEnabled(false);
        both_button.setEnabled(false);

    }

    public void enable_belted_buttons(View view) {
        passenger_button.setEnabled(true);
        both_button.setEnabled(true);

    }
}