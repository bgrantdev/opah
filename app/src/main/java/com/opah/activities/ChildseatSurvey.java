package com.opah.activities;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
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
    private RadioButton passengerButton, bothButton;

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
        csvwriter.writeNext(Utilities.CSV.childseatCsvColumns);
        csvwriter.close();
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
        numberGroup.check(R.id.one_button);

        beltedGroup = (RadioGroup) findViewById(R.id.belted_group);
        beltedGroup.check(R.id.not_button);

        childGroup = (RadioGroup) findViewById(R.id.child_group);
        childGroup.check(R.id.infant_button);

        positionGroup = (RadioGroup) findViewById(R.id.position_group);
        positionGroup.check(R.id.front_button);

        locationGroup = (RadioGroup) findViewById(R.id.location_group);
        locationGroup.check(R.id.forward_button);

        childseatGroup = (RadioGroup) findViewById(R.id.childseat_group);
        childseatGroup.check(R.id.unrestrained_button);

        passengerButton = (RadioButton) findViewById(R.id.passenger_button);
        bothButton = (RadioButton) findViewById(R.id.both_button);


    }

    public void addRecord(View view) {
        String[] entry = createEntry("Standard");
        csvwriter.writeNext(entry);
        entryCount++;
        entryCountView.setText(String.format("Entries: %d", entryCount));
    }

    public void addUnsureRecord(View view) {
        String[] entry = createEntry("Unsure");
        csvwriter.writeNext(entry);
        entryCount++;
        entryCountView.setText(String.format("Entries: %d", entryCount));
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
                Integer.toString(entryCount),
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

    }

    public void enable_belted_buttons(View view) {
        passengerButton.setEnabled(true);
        bothButton.setEnabled(true);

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