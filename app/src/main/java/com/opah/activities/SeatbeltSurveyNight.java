package com.opah.activities;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.ToggleButton;
import com.opah.utilities.Utilities;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Calendar;

/**
 * Created by brandon on 4/16/14.
 */
public class SeatbeltSurveyNight extends Activity {
    
    private Utilities.CSVWriter csvwriter;
    private Calendar calendar;
    private int entry_count;
    private File out_put;
    private String code, description, island, time;
    private TextView filename_view, entry_count_view;
    private RadioGroup car_group, number_group, belted_group, driver_gender_group, passenger_gender_group;
    private RadioButton passenger_button, both_button, male_passenger_button, male_driver_button;
    private static final String weather = "1";


    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.seatbelt_survey_night);
        if (getActionBar() != null) {
            getActionBar().setTitle("Seatbelt Survey Night");
        }
        initVariables();
    }

    @Override
    public void onPause(){
        super.onPause();
        csvwriter.writeNext(Utilities.CSV.seatbelt_night_csv_columns);
        csvwriter.close();
    }
    
    public void initVariables(){
        entry_count = 0; // Initialize entry_count to 0
        
        if (getIntent().getExtras() != null){
            code = getIntent().getStringExtra("code");
            description = getIntent().getStringExtra("description");
            island = getIntent().getStringExtra("island");
            time = getIntent().getStringExtra("time");
        }

        filename_view = (TextView)findViewById(R.id.filename);
        entry_count_view = (TextView)findViewById(R.id.entry_count);
        entry_count_view.setText("Entries: 0"); // Always initialize the entry count display
        
        // Always generate and display the filename
        calendar = Calendar.getInstance();
        String filename = String.format("sbn%s_%d%d_%d%d.csv",
                code,
                (calendar.get(Calendar.MONTH)+1),
                calendar.get(Calendar.DAY_OF_MONTH),
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE));
        filename_view.setText(filename);
        
        if (Utilities.isExternalStorageWritable(this)){
            File file = Utilities.getAlbumStorageDir("opah");
            out_put = new File(file, filename);
            try{
                csvwriter = new Utilities.CSVWriter(new FileWriter(out_put, true));
            }
            catch (IOException e){
                Utilities.raiseErrorMessage(e.toString(), SeatbeltSurveyNight.this);
            }
        }
        car_group = (RadioGroup)findViewById(R.id.car_group);
        number_group = (RadioGroup)findViewById(R.id.number_group);
        belted_group = (RadioGroup)findViewById(R.id.belted_group);
        driver_gender_group = (RadioGroup)findViewById(R.id.driver_gender_group);
        passenger_gender_group = (RadioGroup)findViewById(R.id.passenger_gender_group);
        passenger_button = (RadioButton)findViewById(R.id.passenger_button);
        male_driver_button = (RadioButton)findViewById(R.id.male_driver_button);
        male_driver_button.setChecked(true);
        both_button = (RadioButton)findViewById(R.id.both_button);
        male_passenger_button = (RadioButton)findViewById(R.id.male_passenger_button);

    }

    public void add_record(View view){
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
        RadioButton driver_gender_button = (RadioButton)findViewById(driver_gender_group.getCheckedRadioButtonId());
        ToggleButton cell_button = (ToggleButton)findViewById(R.id.cell_button);
        String pass_gender;
        if (passenger_gender_group.getCheckedRadioButtonId() == -1){
            pass_gender = "1";
        }else{
           RadioButton pass_gender_button = (RadioButton)findViewById(passenger_gender_group.getCheckedRadioButtonId());
            pass_gender = Utilities.CSV.genderToInt(pass_gender_button.getText().toString());
        }
        String [] entry = {
                Integer.toString(entry_count),
                code,
                Utilities.CSV.weekdayToInt(calendar.get(Calendar.DAY_OF_WEEK)),
                Utilities.CSV.daytimeToInt(calendar.get(Calendar.HOUR_OF_DAY)),
                weather,
                Utilities.CSV.vehicleToInt(car_button.getText().toString(), this),
                Utilities.CSV.cellToInt(cell_button.isChecked(), this),
                Utilities.CSV.genderToInt(driver_gender_button.getText().toString()),
                pass_gender,
                "code placeholder"

        };
        return entry;
    }


    public void disable_belted_options(View view) {
        passenger_button.setEnabled(false);
        both_button.setEnabled(false);
        for(int i = 0; i < passenger_gender_group.getChildCount(); i++){
            ((RadioButton)passenger_gender_group.getChildAt(i)).setEnabled(false);
        }
    }

    public void enable_belted_buttons(View view) {
        passenger_button.setEnabled(true);
        both_button.setEnabled(true);
        for(int i = 0; i < passenger_gender_group.getChildCount(); i++){
            ((RadioButton)passenger_gender_group.getChildAt(i)).setEnabled(true);
        }
        male_passenger_button.setChecked(true);
    }
}