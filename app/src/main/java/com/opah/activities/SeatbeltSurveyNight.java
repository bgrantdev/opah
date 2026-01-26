package com.opah.activities;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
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
public class SeatbeltSurveyNight extends AppCompatActivity {
    
    private Utilities.CSVWriter csvwriter;
    private Calendar calendar;
    private int entryCount;
    private File output;
    private String code, description, island, time;
    private TextView filenameView, entryCountView;
    private RadioGroup carGroup, numberGroup, beltedGroup, driverGenderGroup, passengerGenderGroup;
    private RadioButton passengerButton, bothButton, malePassengerButton, maleDriverButton;
    private Button unsureButton, nextButton;
    private static final String weather = "4";


    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.seatbelt_survey_night);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Seatbelt Survey Night");
        }
        initVariables();
    }

    @Override
    public void onPause(){
        super.onPause();
        closeCSVWriter();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Re-open CSV writer if it was closed in onPause
        if (output != null && csvwriter == null) {
            try {
                csvwriter = new Utilities.CSVWriter(new FileWriter(output, true));
            } catch (IOException e) {
                Utilities.raiseErrorMessage(e.toString(), SeatbeltSurveyNight.this);
            }
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        closeCSVWriter();
    }
    
    private void closeCSVWriter() {
        if (csvwriter != null) {
            try {
                csvwriter.writeNext(Utilities.CSV.seatbeltNightCsvColumns);
                csvwriter.close();
                csvwriter = null;
            } catch (Exception e) {
                android.util.Log.e("SeatbeltSurveyNight", "Error closing CSV writer", e);
            }
        }
    }
    
    public void initVariables(){
        entryCount = 0; // Initialize entryCount to 0
        
        if (getIntent().getExtras() != null){
            code = getIntent().getStringExtra("code");
            description = getIntent().getStringExtra("description");
            island = getIntent().getStringExtra("island");
            time = getIntent().getStringExtra("time");
        }

        filenameView = (TextView)findViewById(R.id.filename);
        entryCountView = (TextView)findViewById(R.id.entry_count);
        entryCountView.setText("Entries: 0"); // Always initialize the entry count display
        
        // Always generate and display the filename
        calendar = Calendar.getInstance();
        String filename = String.format("sbn%s_%d%d_%d%d.csv",
                code,
                (calendar.get(Calendar.MONTH)+1),
                calendar.get(Calendar.DAY_OF_MONTH),
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE));
        filenameView.setText(filename);
        
        if (Utilities.isExternalStorageWritable(this)){
            File file = Utilities.getAlbumStorageDir(this, "opah");
            output = new File(file, filename);
            try{
                csvwriter = new Utilities.CSVWriter(new FileWriter(output, true));
            }
            catch (IOException e){
                Utilities.raiseErrorMessage(e.toString(), SeatbeltSurveyNight.this);
            }
        }
        carGroup = (RadioGroup)findViewById(R.id.car_group);
        numberGroup = (RadioGroup)findViewById(R.id.number_group);
        beltedGroup = (RadioGroup)findViewById(R.id.belted_group);
        driverGenderGroup = (RadioGroup)findViewById(R.id.driver_gender_group);
        passengerGenderGroup = (RadioGroup)findViewById(R.id.passenger_gender_group);
        passengerButton = (RadioButton)findViewById(R.id.passenger_button);
        maleDriverButton = (RadioButton)findViewById(R.id.male_driver_button);
        bothButton = (RadioButton)findViewById(R.id.both_button);
        malePassengerButton = (RadioButton)findViewById(R.id.male_passenger_button);

        // Set up listeners for one and two buttons
        RadioButton oneButton = (RadioButton)findViewById(R.id.one_button);
        RadioButton twoButton = (RadioButton)findViewById(R.id.two_button);

        oneButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                disable_belted_options(v);
            }
        });

        twoButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                enable_belted_buttons(v);
            }
        });

        // Initialize buttons and set click listeners
        unsureButton = (Button)findViewById(R.id.unsure_button);
        nextButton = (Button)findViewById(R.id.next_button);

        unsureButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                add_unsure_record(v);
            }
        });

        nextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                add_record(v);
            }
        });

    }

    public void add_record(View view){
        // Validate that all required radio groups have selections
        if (carGroup.getCheckedRadioButtonId() == -1) {
            new AlertDialog.Builder(this)
                .setTitle("Selection Required")
                .setMessage("Please select a vehicle type.")
                .setPositiveButton("OK", null)
                .show();
            return;
        }

        if (numberGroup.getCheckedRadioButtonId() == -1) {
            new AlertDialog.Builder(this)
                .setTitle("Selection Required")
                .setMessage("Please select the number of occupants.")
                .setPositiveButton("OK", null)
                .show();
            return;
        }

        if (beltedGroup.getCheckedRadioButtonId() == -1) {
            new AlertDialog.Builder(this)
                .setTitle("Selection Required")
                .setMessage("Please select who is belted.")
                .setPositiveButton("OK", null)
                .show();
            return;
        }

        if (driverGenderGroup.getCheckedRadioButtonId() == -1) {
            new AlertDialog.Builder(this)
                .setTitle("Selection Required")
                .setMessage("Please select the driver's gender.")
                .setPositiveButton("OK", null)
                .show();
            return;
        }

        // Only validate passenger gender if there are 2 occupants
        if (numberGroup.getCheckedRadioButtonId() == R.id.two_button &&
            passengerGenderGroup.getCheckedRadioButtonId() == -1) {
            new AlertDialog.Builder(this)
                .setTitle("Selection Required")
                .setMessage("Please select the passenger's gender.")
                .setPositiveButton("OK", null)
                .show();
            return;
        }

        RadioButton numberButton = (RadioButton)findViewById(numberGroup.getCheckedRadioButtonId());
        RadioButton beltedButton = (RadioButton)findViewById(beltedGroup.getCheckedRadioButtonId());
        String [] entry = createEntry();
        entry[entry.length-1] = Utilities.CSV.seatbeltGetCode(numberButton.getText().toString(), beltedButton.getText().toString());
        csvwriter.writeNext(entry);
        entryCount++;
        entryCountView.setText(String.format("Entries: %d", entryCount));

        // Flash animation
        Animation flash = AnimationUtils.loadAnimation(this, R.anim.flash_animation);
        entryCountView.startAnimation(flash);

        // Clear all radio button selections
        carGroup.clearCheck();
        numberGroup.clearCheck();
        beltedGroup.clearCheck();
        driverGenderGroup.clearCheck();
        passengerGenderGroup.clearCheck();

        // Re-enable passenger and both buttons and passenger gender group
        passengerButton.setEnabled(true);
        bothButton.setEnabled(true);
        for(int i = 0; i < passengerGenderGroup.getChildCount(); i++){
            ((RadioButton)passengerGenderGroup.getChildAt(i)).setEnabled(true);
        }

        // Set cellphone button to No
        ToggleButton cellButton = (ToggleButton)findViewById(R.id.cell_button);
        cellButton.setChecked(false);
    }


    public void add_unsure_record(View view){
        // Validate that vehicle type is selected
        if (carGroup.getCheckedRadioButtonId() == -1) {
            new AlertDialog.Builder(this)
                .setTitle("Selection Required")
                .setMessage("Please select a vehicle type.")
                .setPositiveButton("OK", null)
                .show();
            return;
        }

        RadioButton carButton = (RadioButton)findViewById(carGroup.getCheckedRadioButtonId());
        ToggleButton cellButton = (ToggleButton)findViewById(R.id.cell_button);

        String [] entry = {
                Integer.toString(entryCount + 1),
                code,
                Utilities.CSV.weekdayToInt(calendar.get(Calendar.DAY_OF_WEEK)),
                Utilities.CSV.daytimeToInt(calendar.get(Calendar.HOUR_OF_DAY)),
                weather,
                Utilities.CSV.islandToInt(island, this),
                Utilities.CSV.vehicleToInt(carButton.getText().toString(), this),
                Utilities.CSV.cellToInt(cellButton.isChecked(), this),
                "0",  // Default driver gender code for unsure
                "1",  // Default passenger gender code for unsure (no passenger)
                Utilities.CSV.unsureCode,
        };

        if (csvwriter != null) {
            csvwriter.writeNext(entry);
        }
        entryCount++;
        entryCountView.setText(String.format("Entries: %d", entryCount));

        // Flash animation
        Animation flash = AnimationUtils.loadAnimation(this, R.anim.flash_animation);
        entryCountView.startAnimation(flash);

        // Clear all radio button selections
        carGroup.clearCheck();
        numberGroup.clearCheck();
        beltedGroup.clearCheck();
        driverGenderGroup.clearCheck();
        passengerGenderGroup.clearCheck();

        // Re-enable passenger and both buttons and passenger gender group
        passengerButton.setEnabled(true);
        bothButton.setEnabled(true);
        for(int i = 0; i < passengerGenderGroup.getChildCount(); i++){
            ((RadioButton)passengerGenderGroup.getChildAt(i)).setEnabled(true);
        }

        // Set cellphone button to No
        cellButton.setChecked(false);
    }

    public String [] createEntry(){
        RadioButton carButton = (RadioButton)findViewById(carGroup.getCheckedRadioButtonId());
        RadioButton numberButton = (RadioButton)findViewById(numberGroup.getCheckedRadioButtonId());
        RadioButton beltedButton = (RadioButton)findViewById(beltedGroup.getCheckedRadioButtonId());
        RadioButton driverGenderButton = (RadioButton)findViewById(driverGenderGroup.getCheckedRadioButtonId());
        ToggleButton cellButton = (ToggleButton)findViewById(R.id.cell_button);
        String passGender;
        if (passengerGenderGroup.getCheckedRadioButtonId() == -1){
            passGender = "1";
        }else{
           RadioButton passGenderButton = (RadioButton)findViewById(passengerGenderGroup.getCheckedRadioButtonId());
            passGender = Utilities.CSV.genderToInt(passGenderButton.getText().toString());
        }
        String [] entry = {
                Integer.toString(entryCount + 1),
                code,
                Utilities.CSV.weekdayToInt(calendar.get(Calendar.DAY_OF_WEEK)),
                Utilities.CSV.daytimeToInt(calendar.get(Calendar.HOUR_OF_DAY)),
                weather,
                Utilities.CSV.islandToInt(island, this),
                Utilities.CSV.vehicleToInt(carButton.getText().toString(), this),
                Utilities.CSV.cellToInt(cellButton.isChecked(), this),
                Utilities.CSV.genderToInt(driverGenderButton.getText().toString()),
                passGender,
                Utilities.CSV.seatbeltGetCode(numberButton.getText().toString(), beltedButton.getText().toString()),
        };
        return entry;
    }

    public void disable_belted_options(View view) {
        passengerButton.setEnabled(false);
        bothButton.setEnabled(false);
        for(int i = 0; i < passengerGenderGroup.getChildCount(); i++){
            ((RadioButton)passengerGenderGroup.getChildAt(i)).setEnabled(false);
        }

        // Clear selections if they were previously selected
        if (beltedGroup.getCheckedRadioButtonId() == R.id.passenger_button ||
            beltedGroup.getCheckedRadioButtonId() == R.id.both_button) {
            beltedGroup.clearCheck();
        }
        passengerGenderGroup.clearCheck();
    }

    public void enable_belted_buttons(View view) {
        passengerButton.setEnabled(true);
        bothButton.setEnabled(true);
        for(int i = 0; i < passengerGenderGroup.getChildCount(); i++){
            ((RadioButton)passengerGenderGroup.getChildAt(i)).setEnabled(true);
        }
    }

    @Override
    public void onBackPressed() {
        new AlertDialog.Builder(this)
            .setTitle("Exit Survey")
            .setMessage("Are you sure you want to exit this survey? Any unsaved data will be lost.")
            .setPositiveButton("Exit", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    SeatbeltSurveyNight.super.onBackPressed();
                }
            })
            .setNegativeButton("Cancel", null)
            .show();
    }
}