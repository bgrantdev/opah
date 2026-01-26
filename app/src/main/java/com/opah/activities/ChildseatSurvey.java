package com.opah.activities;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.*;
import com.opah.utilities.Utilities;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Calendar;

/**
 * Created by brandon on 4/16/14.
 */
public class ChildseatSurvey extends AppCompatActivity {

    private TextView filenameView, entryCountView;
    private String code, island, time, weather;
    private File outPut;
    private Utilities.CSVWriter csvwriter;
    private Calendar cal;
    private int entryCount;
    private RadioGroup numberGroup, beltedGroup, childGroup, locationGroup, positionGroup, childseatGroup;
    private RadioButton passengerButton, bothButton, frontButton;

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.childseat_survey);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Childseat Survey");
        }
        initVariables();
    }

    @Override
    public void onPause() {
        super.onPause();
        closeCSVWriter();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Re-open CSV writer if it was closed in onPause
        if (outPut != null && csvwriter == null) {
            try {
                csvwriter = new Utilities.CSVWriter(new FileWriter(outPut, true));
            } catch (IOException e) {
                Utilities.raiseErrorMessage(e.toString(), ChildseatSurvey.this);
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
                csvwriter.writeNext(Utilities.CSV.childseatCsvColumns);
                csvwriter.close();
                csvwriter = null;
            } catch (Exception e) {
                android.util.Log.e("ChildseatSurvey", "Error closing CSV writer", e);
            }
        }
    }

    private void initVariables() {
        //        Unpack Bundle
        if (getIntent().getExtras() != null) {
            code = getIntent().getStringExtra("code");
            island = getIntent().getStringExtra("island");
            time = getIntent().getStringExtra("time");
            weather = getIntent().getStringExtra("weather");
        }

//      File Init
        filenameView = (TextView) findViewById(R.id.filename);
        entryCountView = (TextView) findViewById(R.id.entry_count);
        if (Utilities.isExternalStorageWritable(this)) {
            File file = Utilities.getAlbumStorageDir(this, "opah");
            cal = Calendar.getInstance();
            String filename = String.format("css%s_%d%d_%d%d.csv",
                    code,
                    (cal.get(Calendar.MONTH) + 1),
                    cal.get(Calendar.DAY_OF_MONTH),
                    cal.get(Calendar.HOUR_OF_DAY),
                    cal.get(Calendar.MINUTE));
            filenameView.setText(filename);
            entryCountView.setText("Entries: 0");
            outPut = new File(file, filename);
            try {
                csvwriter = new Utilities.CSVWriter(new FileWriter(outPut, true));
            } catch (IOException e) {
                Utilities.raiseErrorMessage(e.toString(), ChildseatSurvey.this);
            }
        }

//      Views Init
        numberGroup = (RadioGroup) findViewById(R.id.number_group);

        beltedGroup = (RadioGroup) findViewById(R.id.belted_group);

        childGroup = (RadioGroup) findViewById(R.id.child_group);

        positionGroup = (RadioGroup) findViewById(R.id.position_group);

        locationGroup = (RadioGroup) findViewById(R.id.location_group);

        childseatGroup = (RadioGroup) findViewById(R.id.childseat_group);

        passengerButton = (RadioButton) findViewById(R.id.passenger_button);
        bothButton = (RadioButton) findViewById(R.id.both_button);
        frontButton = (RadioButton) findViewById(R.id.front_button);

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

    }

    public void addRecord(View view) {
        // Validate that all required radio groups have selections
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

        if (childGroup.getCheckedRadioButtonId() == -1) {
            new AlertDialog.Builder(this)
                .setTitle("Selection Required")
                .setMessage("Please select the child type.")
                .setPositiveButton("OK", null)
                .show();
            return;
        }

        if (positionGroup.getCheckedRadioButtonId() == -1) {
            new AlertDialog.Builder(this)
                .setTitle("Selection Required")
                .setMessage("Please select the position.")
                .setPositiveButton("OK", null)
                .show();
            return;
        }

        if (locationGroup.getCheckedRadioButtonId() == -1) {
            new AlertDialog.Builder(this)
                .setTitle("Selection Required")
                .setMessage("Please select the location.")
                .setPositiveButton("OK", null)
                .show();
            return;
        }

        if (childseatGroup.getCheckedRadioButtonId() == -1) {
            new AlertDialog.Builder(this)
                .setTitle("Selection Required")
                .setMessage("Please select the child seat status.")
                .setPositiveButton("OK", null)
                .show();
            return;
        }

        String[] entry = createEntry("Standard");
        csvwriter.writeNext(entry);
        entryCount++;
        entryCountView.setText(String.format("Entries: %d", entryCount));

        // Flash animation
        Animation flash = AnimationUtils.loadAnimation(this, R.anim.flash_animation);
        entryCountView.startAnimation(flash);

        // Clear all radio button selections
        numberGroup.clearCheck();
        beltedGroup.clearCheck();
        childGroup.clearCheck();
        positionGroup.clearCheck();
        locationGroup.clearCheck();
        childseatGroup.clearCheck();

        // Re-enable passenger, both, and front buttons
        passengerButton.setEnabled(true);
        bothButton.setEnabled(true);
        frontButton.setEnabled(true);
    }

    public void addUnsureRecord(View view) {
        String[] entry = createEntry("Unsure");
        csvwriter.writeNext(entry);
        entryCount++;
        entryCountView.setText(String.format("Entries: %d", entryCount));

        // Flash animation
        Animation flash = AnimationUtils.loadAnimation(this, R.anim.flash_animation);
        entryCountView.startAnimation(flash);
    }

    public String[] createEntry(String type) {
        RadioButton numberButton = (RadioButton) findViewById(numberGroup.getCheckedRadioButtonId());
        RadioButton beltedButton = (RadioButton) findViewById(beltedGroup.getCheckedRadioButtonId());
        RadioButton childButton = (RadioButton) findViewById(childGroup.getCheckedRadioButtonId());
        RadioButton locationButton = (RadioButton) findViewById(locationGroup.getCheckedRadioButtonId());
        RadioButton positionButton = (RadioButton) findViewById(positionGroup.getCheckedRadioButtonId());
        RadioButton childseatButton = (RadioButton) findViewById(childseatGroup.getCheckedRadioButtonId());
        String driverCode;

        if (type.equalsIgnoreCase("Standard")) {
            driverCode = Utilities.CSV.seatbeltGetCode(numberButton.getText().toString(), beltedButton.getText().toString());
        } else {
            driverCode = Utilities.CSV.unsureCode;
        }
        String[] entry = {
                Integer.toString(entryCount + 1),
                code,
                Utilities.CSV.weekdayToInt(cal.get(Calendar.DAY_OF_WEEK)),
                Utilities.CSV.daytimeToInt(cal.get(Calendar.HOUR_OF_DAY)),
                Utilities.CSV.weatherToInt(weather, this),
                Utilities.CSV.islandToInt(island, this),
                driverCode,
                Utilities.CSV.childToInt(childButton.getText().toString()),
                Utilities.CSV.locationToInt(locationButton.getText().toString()),
                Utilities.CSV.childseatCodeToInt(childseatButton.getText().toString()),
                Utilities.CSV.positionToInt(positionButton.getText().toString())
        };
        return entry;
    }

    public void disable_belted_options(View view) {
        passengerButton.setEnabled(false);
        bothButton.setEnabled(false);
        frontButton.setEnabled(false);

        // Clear selections if they were previously selected
        if (beltedGroup.getCheckedRadioButtonId() == R.id.passenger_button ||
            beltedGroup.getCheckedRadioButtonId() == R.id.both_button) {
            beltedGroup.clearCheck();
        }
        if (locationGroup.getCheckedRadioButtonId() == R.id.front_button) {
            locationGroup.clearCheck();
        }
    }

    public void enable_belted_buttons(View view) {
        passengerButton.setEnabled(true);
        bothButton.setEnabled(true);
        frontButton.setEnabled(true);

    }

    @Override
    public void onBackPressed() {
        new AlertDialog.Builder(this)
            .setTitle("Exit Survey")
            .setMessage("Are you sure you want to exit this survey? Any unsaved data will be lost.")
            .setPositiveButton("Exit", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    ChildseatSurvey.super.onBackPressed();
                }
            })
            .setNegativeButton("Cancel", null)
            .show();
    }

}