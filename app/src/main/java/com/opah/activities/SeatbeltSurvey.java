package com.opah.activities;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Log;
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
import java.util.Date;

/**
 * Created by brandon on 4/10/14.
 */
public class SeatbeltSurvey extends AppCompatActivity {

    private RadioGroup carGroup, numberGroup, beltedGroup;
    private TextView filenameView, entryCountView;
    private String code, description, island, time, weather;
    private File outPut;
    private Utilities.CSVWriter csvwriter;
    private Calendar cal;
    private int entryCount;
    private RadioButton passengerButton, bothButton;
    private Button unsureButton, nextButton;
    private Button car1dButton, truck1dButton, van1dButton, suv1dButton, car2dButton;
    private Button truck2dButton, van2dButton, suv2dButton;


    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.seatbelt_survey);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Seatbelt Survey");
        }
        initVariables();
    }


    private void initVariables() {
        filenameView = (TextView)findViewById(R.id.filename);
        entryCountView = (TextView)findViewById(R.id.entry_count);
        entryCount = 0;

        if (getIntent().getExtras() != null){
            code = getIntent().getStringExtra("code");
            description = getIntent().getStringExtra("description");
            island = getIntent().getStringExtra("island");
            time = getIntent().getStringExtra("time");
            weather = getIntent().getStringExtra("weather");
        }

        // Initialize calendar regardless of storage availability
        cal = Calendar.getInstance();

        Log.d("SeatbeltSurvey", "Checking external storage availability...");
        if (Utilities.isExternalStorageWritable(this)){
            Log.d("SeatbeltSurvey", "External storage is writable, creating CSV file...");
            File file = Utilities.getAlbumStorageDir(this, "opah");
            String filename = String.format("sb%s_%d%d_%d%d.csv",
                    code,
                    (cal.get(Calendar.MONTH)+1),
                    cal.get(Calendar.DAY_OF_MONTH),
                    cal.get(Calendar.HOUR_OF_DAY),
                    cal.get(Calendar.MINUTE));
            Log.d("SeatbeltSurvey", "Generated filename: " + filename);
            filenameView.setText(filename);
            entryCountView.setText("Entries: 0");
            outPut = new File(file, filename);
            Log.d("SeatbeltSurvey", "Full file path: " + outPut.getAbsolutePath());
            Log.d("SeatbeltSurvey", "File parent exists: " + outPut.getParentFile().exists());
            Log.d("SeatbeltSurvey", "File parent canWrite: " + outPut.getParentFile().canWrite());
            try{
                Log.d("SeatbeltSurvey", "Creating CSV writer...");
                csvwriter = new Utilities.CSVWriter(new FileWriter(outPut, true));
                Log.d("SeatbeltSurvey", "CSV writer created successfully");
                Log.d("SeatbeltSurvey", "File exists after creation: " + outPut.exists());
                Log.d("SeatbeltSurvey", "File length: " + outPut.length());
            }
            catch (IOException e){
                Log.e("SeatbeltSurvey", "Failed to create CSV writer: " + e.getMessage(), e);
                Utilities.raiseErrorMessage(e.toString(), SeatbeltSurvey.this);
            }
        } else {
            Log.w("SeatbeltSurvey", "External storage not writable");
            // External storage not available - notify user
            filenameView.setText("Storage unavailable - data not saved");
            entryCountView.setText("Entries: 0");
        }
        carGroup = (RadioGroup)findViewById(R.id.car_group);
        numberGroup = (RadioGroup)findViewById(R.id.number_group);
        beltedGroup = (RadioGroup)findViewById(R.id.belted_group);
        passengerButton = (RadioButton)findViewById(R.id.passenger_button);
        bothButton = (RadioButton)findViewById(R.id.both_button);

        // Set up listeners for one and two buttons
        RadioButton oneButton = (RadioButton)findViewById(R.id.one_button);
        RadioButton twoButton = (RadioButton)findViewById(R.id.two_button);

        oneButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                disableBeltedOptions(v);
            }
        });

        twoButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                enableBeltedButtons(v);
            }
        });
        
        // Initialize buttons and set click listeners
        unsureButton = (Button)findViewById(R.id.unsure_button);
        nextButton = (Button)findViewById(R.id.next_button);
        car1dButton = (Button)findViewById(R.id.car1d_button);
        truck1dButton = (Button)findViewById(R.id.truck1d_button);
        van1dButton = (Button)findViewById(R.id.van1d_button);
        suv1dButton = (Button)findViewById(R.id.suv1d_button);
        car2dButton = (Button)findViewById(R.id.car2d_button);
        truck2dButton = (Button)findViewById(R.id.truck2d_button);
        van2dButton = (Button)findViewById(R.id.van2d_button);
        suv2dButton = (Button)findViewById(R.id.suv2d_button);

        unsureButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addUnsureRecord(v);
            }
        });

        nextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addRecord(v);
            }
        });

        car1dButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addCar1dRecord(v);
            }
        });

        truck1dButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addTruck1dRecord(v);
            }
        });

        van1dButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addVan1dRecord(v);
            }
        });

        suv1dButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addSuv1dRecord(v);
            }
        });

        car2dButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addCar2dRecord(v);
            }
        });

        truck2dButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addTruck2dRecord(v);
            }
        });

        van2dButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addVan2dRecord(v);
            }
        });

        suv2dButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addSuv2dRecord(v);
            }
        });

    }


    public void addRecord(View view) {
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

        RadioButton numberButton = (RadioButton)findViewById(numberGroup.getCheckedRadioButtonId());
        RadioButton beltedButton = (RadioButton)findViewById(beltedGroup.getCheckedRadioButtonId());
        String [] entry = createEntry();
        entry[entry.length-1] = Utilities.CSV.seatbeltGetCode(numberButton.getText().toString(), beltedButton.getText().toString());
        Log.d("SeatbeltSurvey", "Writing record entry: " + java.util.Arrays.toString(entry));
        if (csvwriter != null) {
            Log.d("SeatbeltSurvey", "CSV writer is available, writing entry...");
            csvwriter.writeNext(entry);
            Log.d("SeatbeltSurvey", "Entry written successfully");
            if (outPut != null) {
                Log.d("SeatbeltSurvey", "File size after write: " + outPut.length());
            }
        } else {
            Log.w("SeatbeltSurvey", "CSV writer is null - entry not saved to file");
        }
        entryCount++;
        entryCountView.setText(String.format("Entries: %d", entryCount));
        Log.d("SeatbeltSurvey", "Entry count updated to: " + entryCount);

        // Flash animation
        Animation flash = AnimationUtils.loadAnimation(this, R.anim.flash_animation);
        entryCountView.startAnimation(flash);

        // Clear all radio button selections
        carGroup.clearCheck();
        numberGroup.clearCheck();
        beltedGroup.clearCheck();

        // Re-enable passenger and both buttons
        passengerButton.setEnabled(true);
        bothButton.setEnabled(true);

        // Set cellphone button to No
        ToggleButton cellButton = (ToggleButton)findViewById(R.id.cell_button);
        cellButton.setChecked(false);
    }



    public void addUnsureRecord(View view){
        // Validate that vehicle type is selected
        if (carGroup.getCheckedRadioButtonId() == -1) {
            new AlertDialog.Builder(this)
                .setTitle("Selection Required")
                .setMessage("Please select a vehicle type.")
                .setPositiveButton("OK", null)
                .show();
            return;
        }

        // Ensure calendar is initialized
        if (cal == null) {
            cal = Calendar.getInstance();
        }

        RadioButton carButton = (RadioButton)findViewById(carGroup.getCheckedRadioButtonId());
        ToggleButton cellButton = (ToggleButton)findViewById(R.id.cell_button);

        String [] entry = {
                Integer.toString(entryCount + 1),
                code,
                Utilities.CSV.weekdayToInt(cal.get(Calendar.DAY_OF_WEEK)),
                Utilities.CSV.daytimeToInt(cal.get(Calendar.HOUR_OF_DAY)),
                Utilities.CSV.weatherToInt(weather, this),
                Utilities.CSV.islandToInt(island, this),
                Utilities.CSV.vehicleToInt(carButton.getText().toString(), this),
                Utilities.CSV.cellToInt(cellButton.isChecked(), this),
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

        // Clear radio group selections
        carGroup.clearCheck();
        numberGroup.clearCheck();
        beltedGroup.clearCheck();

        // Re-enable passenger and both buttons
        passengerButton.setEnabled(true);
        bothButton.setEnabled(true);

        // Set cellphone button to No
        cellButton.setChecked(false);
    }

    public String [] createEntry(){
        RadioButton carButton = (RadioButton)findViewById(carGroup.getCheckedRadioButtonId());
        RadioButton numberButton = (RadioButton)findViewById(numberGroup.getCheckedRadioButtonId());
        RadioButton beltedButton = (RadioButton)findViewById(beltedGroup.getCheckedRadioButtonId());
        ToggleButton cellButton = (ToggleButton)findViewById(R.id.cell_button);

        // Ensure calendar is initialized
        if (cal == null) {
            cal = Calendar.getInstance();
        }

        String [] entry = {
                Integer.toString(entryCount + 1),
                code,
                Utilities.CSV.weekdayToInt(cal.get(Calendar.DAY_OF_WEEK)),
                Utilities.CSV.daytimeToInt(cal.get(Calendar.HOUR_OF_DAY)),
                Utilities.CSV.weatherToInt(weather, this),
                Utilities.CSV.islandToInt(island, this),
                Utilities.CSV.vehicleToInt(carButton.getText().toString(), this),
                Utilities.CSV.cellToInt(cellButton.isChecked(), this),
                Utilities.CSV.seatbeltGetCode(numberButton.getText().toString(), beltedButton.getText().toString()),
        };
        return entry;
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
        if (outPut != null && csvwriter == null) {
            try {
                csvwriter = new Utilities.CSVWriter(new FileWriter(outPut, true));
            } catch (IOException e) {
                Utilities.raiseErrorMessage(e.toString(), SeatbeltSurvey.this);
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
                csvwriter.writeNext(Utilities.CSV.seatbeltCsvColumns);
                csvwriter.close();
                csvwriter = null;
            } catch (Exception e) {
                Log.e("SeatbeltSurvey", "Error closing CSV writer", e);
            }
        }
    }

    public void disableBeltedOptions(View view) {
        passengerButton.setEnabled(false);
        bothButton.setEnabled(false);

    }

    public void enableBeltedButtons(View view) {
        passengerButton.setEnabled(true);
        bothButton.setEnabled(true);

    }

    public void addCar1dRecord(View view) {
        // Set radio button selections
        RadioButton carButton = (RadioButton)findViewById(R.id.car_button);
        RadioButton oneButton = (RadioButton)findViewById(R.id.one_button);
        RadioButton driverButton = (RadioButton)findViewById(R.id.driver_button);

        carButton.setChecked(true);
        oneButton.setChecked(true);
        driverButton.setChecked(true);
        disableBeltedOptions(view);

    }

    public void addTruck1dRecord(View view) {
        RadioButton truckButton = (RadioButton)findViewById(R.id.truck_button);
        RadioButton oneButton = (RadioButton)findViewById(R.id.one_button);
        RadioButton driverButton = (RadioButton)findViewById(R.id.driver_button);

        truckButton.setChecked(true);
        oneButton.setChecked(true);
        driverButton.setChecked(true);
        disableBeltedOptions(view);

    }

    public void addVan1dRecord(View view) {
        RadioButton vanButton = (RadioButton)findViewById(R.id.van_button);
        RadioButton oneButton = (RadioButton)findViewById(R.id.one_button);
        RadioButton driverButton = (RadioButton)findViewById(R.id.driver_button);

        vanButton.setChecked(true);
        oneButton.setChecked(true);
        driverButton.setChecked(true);
        disableBeltedOptions(view);

    }

    public void addSuv1dRecord(View view) {
        RadioButton suvButton = (RadioButton)findViewById(R.id.suv_button);
        RadioButton oneButton = (RadioButton)findViewById(R.id.one_button);
        RadioButton driverButton = (RadioButton)findViewById(R.id.driver_button);

        suvButton.setChecked(true);
        oneButton.setChecked(true);
        driverButton.setChecked(true);
        disableBeltedOptions(view);

    }

    public void addCar2dRecord(View view) {
        RadioButton carButton = (RadioButton)findViewById(R.id.car_button);
        RadioButton twoButton = (RadioButton)findViewById(R.id.two_button);
        RadioButton bothButton = (RadioButton)findViewById(R.id.both_button);

        carButton.setChecked(true);
        twoButton.setChecked(true);
        enableBeltedButtons(view);
        bothButton.setChecked(true);

    }

    public void addTruck2dRecord(View view) {
        RadioButton truckButton = (RadioButton)findViewById(R.id.truck_button);
        RadioButton twoButton = (RadioButton)findViewById(R.id.two_button);
        RadioButton bothButton = (RadioButton)findViewById(R.id.both_button);

        truckButton.setChecked(true);
        twoButton.setChecked(true);
        enableBeltedButtons(view);
        bothButton.setChecked(true);

    }

    public void addVan2dRecord(View view) {
        RadioButton vanButton = (RadioButton)findViewById(R.id.van_button);
        RadioButton twoButton = (RadioButton)findViewById(R.id.two_button);
        RadioButton bothButton = (RadioButton)findViewById(R.id.both_button);

        vanButton.setChecked(true);
        twoButton.setChecked(true);
        enableBeltedButtons(view);
        bothButton.setChecked(true);

    }

    public void addSuv2dRecord(View view) {
        RadioButton suvButton = (RadioButton)findViewById(R.id.suv_button);
        RadioButton twoButton = (RadioButton)findViewById(R.id.two_button);
        RadioButton bothButton = (RadioButton)findViewById(R.id.both_button);

        suvButton.setChecked(true);
        twoButton.setChecked(true);
        enableBeltedButtons(view);
        bothButton.setChecked(true);

    }

    @Override
    public void onBackPressed() {
        new AlertDialog.Builder(this)
            .setTitle("Exit Survey")
            .setMessage("Are you sure you want to exit this survey? Any unsaved data will be lost.")
            .setPositiveButton("Exit", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    SeatbeltSurvey.super.onBackPressed();
                }
            })
            .setNegativeButton("Cancel", null)
            .show();
    }
}