package com.opah.activities;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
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
public class OtherSurvey extends AppCompatActivity {

    private RadioGroup backseat_a_group, backseat_b_group, backseat_c_group, backseat_d_group, backseat_e_group, backseat_f_group, backseat_car_group, helmet_vehicle_group, helmet_number_group, helmet_belted_group, truck_number_group, truck_belted_group;
    private RadioButton truck_passenger_button, truck_both_button, helmet_passenger_button, helmet_both_button;
    private String code, island, weather, time;
    private Utilities.CSVWriter truckWriter, helmetWriter, backseatWriter;
    private File truckFile, helmetFile, backseatFile;
    private Calendar cal;
    private int truckCount, helmetCount, backseatCount;
    private TextView truckFilenameView, truckEntryView, helmetFilenameView, helmetEntryView, backseatFilenameView, backseatEntryView;
    private Calendar calendar;

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.other_survey);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Truckbed/Helmet/Backseat Survey");
        }
        initVariables();
    }
    
    @Override
    public void onPause() {
        super.onPause();
        closeHelmetCSVWriter();
        closeBackseatCSVWriter();
        closeTruckCSVWriter();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Re-open CSV writers if they were closed in onPause
        if (truckFile != null && truckWriter == null) {
            try {
                truckWriter = new Utilities.CSVWriter(new FileWriter(truckFile, true));
            } catch (IOException e) {
                Utilities.raiseErrorMessage(e.toString(), OtherSurvey.this);
            }
        }
        if (helmetFile != null && helmetWriter == null) {
            try {
                helmetWriter = new Utilities.CSVWriter(new FileWriter(helmetFile, true));
            } catch (IOException e) {
                Utilities.raiseErrorMessage(e.toString(), OtherSurvey.this);
            }
        }
        if (backseatFile != null && backseatWriter == null) {
            try {
                backseatWriter = new Utilities.CSVWriter(new FileWriter(backseatFile, true));
            } catch (IOException e) {
                Utilities.raiseErrorMessage(e.toString(), OtherSurvey.this);
            }
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        closeHelmetCSVWriter();
        closeBackseatCSVWriter();
        closeTruckCSVWriter();
    }

    private void closeTruckCSVWriter() {
        if (truckWriter != null) {
            try {
                truckWriter.writeNext(Utilities.CSV.truckbedCsvColumns);
                truckWriter.close();
                truckWriter = null;
            } catch (Exception e) {
                Log.e("SeatbeltSurvey", "Error closing CSV writer", e);
            }
        }
    }

    private void closeHelmetCSVWriter() {
        if (helmetWriter != null) {
            try {
                helmetWriter.writeNext(Utilities.CSV.helmetCsvColumns);
                helmetWriter.close();
                helmetWriter = null;
            } catch (Exception e) {
                Log.e("SeatbeltSurvey", "Error closing CSV writer", e);
            }
        }
    }

    private void closeBackseatCSVWriter() {
        if (backseatWriter != null) {
            try {
                backseatWriter.writeNext(Utilities.CSV.backseatCsvColumns);
                backseatWriter.close();
                backseatWriter = null;
            } catch (Exception e) {
                Log.e("SeatbeltSurvey", "Error closing CSV writer", e);
            }
        }
    }


    public void initVariables() {
        //Unpack Intent Variables
        if (getIntent().getExtras() != null) {
            code = getIntent().getStringExtra("code");
            island = getIntent().getStringExtra("island");
            time = getIntent().getStringExtra("time");
            if (time.equalsIgnoreCase("Day")) {
                weather = getIntent().getStringExtra("weather");
            } else {
                weather = "4";
            }
        }

        truckFilenameView = (TextView) findViewById(R.id.truck_filename_view);
        truckEntryView = (TextView) findViewById(R.id.truck_entry_view);
        helmetFilenameView = (TextView) findViewById(R.id.helmet_filename_view);
        helmetEntryView = (TextView) findViewById(R.id.helmet_entry_view);
        backseatFilenameView = (TextView) findViewById(R.id.backseat_filename_view);
        backseatEntryView = (TextView) findViewById(R.id.backseat_entry_view);

        //Backseat Items
        backseat_car_group = (RadioGroup)findViewById(R.id.backseat_car_group);
        backseat_a_group = (RadioGroup)findViewById(R.id.backseat_a_group);
        backseat_b_group = (RadioGroup)findViewById(R.id.backseat_b_group);
        backseat_c_group = (RadioGroup)findViewById(R.id.backseat_c_group);
        backseat_d_group = (RadioGroup)findViewById(R.id.backseat_d_group);
        backseat_e_group = (RadioGroup)findViewById(R.id.backseat_e_group);
        backseat_f_group = (RadioGroup)findViewById(R.id.backseat_f_group);

        //Helmet Items
        helmet_vehicle_group = (RadioGroup)findViewById(R.id.helmet_vehicle_group);
        helmet_number_group = (RadioGroup)findViewById(R.id.helmet_number_group);
        helmet_belted_group = (RadioGroup)findViewById(R.id.helmet_belted_group);

        //Truck Items
        truck_number_group = (RadioGroup)findViewById(R.id.truck_number_group);
        truck_belted_group = (RadioGroup)findViewById(R.id.truck_belted_group);
        truck_passenger_button = (RadioButton)findViewById(R.id.truck_passenger_button);
        truck_both_button = (RadioButton)findViewById(R.id.truck_both_button);
        helmet_passenger_button = (RadioButton)findViewById(R.id.helmet_passenger_button);
        helmet_both_button = (RadioButton)findViewById(R.id.helmet_both_button);

        if (Utilities.isExternalStorageWritable(this)) {
            File file = Utilities.getAlbumStorageDir(this, "opah");
            calendar = Calendar.getInstance();
            String truckFilename = String.format("tb%s_%d%d_%d%d.csv",
                    code,
                    (calendar.get(Calendar.MONTH) + 1),
                    calendar.get(Calendar.DAY_OF_MONTH),
                    calendar.get(Calendar.HOUR_OF_DAY),
                    calendar.get(Calendar.MINUTE)
            );
            truckFilenameView.setText(truckFilename);
            truckEntryView.setText("Entries: 0");
            String helmetFilename = String.format("hlm%s_%d%d_%d%d.csv",
                    code,
                    (calendar.get(Calendar.MONTH) + 1),
                    calendar.get(Calendar.DAY_OF_MONTH),
                    calendar.get(Calendar.HOUR_OF_DAY),
                    calendar.get(Calendar.MINUTE)
            );
            helmetFilenameView.setText(helmetFilename);
            helmetEntryView.setText("Entries: 0");
            String backseatFilename = String.format("bss%s_%d%d_%d%d.csv",
                    code,
                    (calendar.get(Calendar.MONTH) + 1),
                    calendar.get(Calendar.DAY_OF_MONTH),
                    calendar.get(Calendar.HOUR_OF_DAY),
                    calendar.get(Calendar.MINUTE)
            );
            backseatFilenameView.setText(backseatFilename);
            backseatEntryView.setText("Entries: 0");
            truckFile = new File(file, truckFilename);
            helmetFile = new File(file, helmetFilename);
            backseatFile = new File(file, backseatFilename);
            try {
                truckWriter = new Utilities.CSVWriter(new FileWriter(truckFile, true));
                helmetWriter = new Utilities.CSVWriter(new FileWriter(helmetFile, true));
                backseatWriter = new Utilities.CSVWriter(new FileWriter(backseatFile, true));
            }
            catch (IOException e){
                Utilities.raiseErrorMessage(e.toString(), OtherSurvey.this);
            }
        }
    }

    public void addBackseatRecord(View view) {
        // Validate that vehicle type is selected
        if (backseat_car_group.getCheckedRadioButtonId() == -1) {
            new AlertDialog.Builder(this)
                .setTitle("Selection Required")
                .setMessage("Please select a vehicle type.")
                .setPositiveButton("OK", null)
                .show();
            return;
        }

        // Validate that at least one position has a selection
        if (backseat_a_group.getCheckedRadioButtonId() == -1 &&
            backseat_b_group.getCheckedRadioButtonId() == -1 &&
            backseat_c_group.getCheckedRadioButtonId() == -1 &&
            backseat_d_group.getCheckedRadioButtonId() == -1 &&
            backseat_e_group.getCheckedRadioButtonId() == -1 &&
            backseat_f_group.getCheckedRadioButtonId() == -1) {
            new AlertDialog.Builder(this)
                .setTitle("Selection Required")
                .setMessage("Please select at least one backseat position.")
                .setPositiveButton("OK", null)
                .show();
            return;
        }

        if (cal == null) {
            cal = Calendar.getInstance();
        }
        RadioButton backseatCarButton = (RadioButton)findViewById(backseat_car_group.getCheckedRadioButtonId());
        RadioButton aButton = (RadioButton)findViewById(backseat_a_group.getCheckedRadioButtonId());
        RadioButton bButton = (RadioButton)findViewById(backseat_b_group.getCheckedRadioButtonId());
        RadioButton cButton = (RadioButton)findViewById(backseat_c_group.getCheckedRadioButtonId());
        RadioButton dButton = (RadioButton)findViewById(backseat_d_group.getCheckedRadioButtonId());
        RadioButton eButton = (RadioButton)findViewById(backseat_e_group.getCheckedRadioButtonId());
        RadioButton fButton = (RadioButton)findViewById(backseat_f_group.getCheckedRadioButtonId());

        String [] entry = {
                Integer.toString(backseatCount + 1),
                code,
                Utilities.CSV.islandToInt(island, this),
                Utilities.CSV.weekdayToInt(cal.get(Calendar.DAY_OF_WEEK)),
                Utilities.CSV.daytimeToInt(cal.get(Calendar.HOUR_OF_DAY)),
                Utilities.CSV.weatherToInt(weather, this),
                Utilities.CSV.vehicleToInt(backseatCarButton.getText().toString(), this),
                Utilities.CSV.backseatGetCode(aButton),
                Utilities.CSV.backseatGetCode(bButton),
                Utilities.CSV.backseatGetCode(cButton),
                Utilities.CSV.backseatGetCode(dButton),
                Utilities.CSV.backseatGetCode(eButton),
                Utilities.CSV.backseatGetCode(fButton),
        };
        backseatWriter.writeNext(entry);
        backseatCount++;
        backseatEntryView.setText(String.format("Entries: %d", backseatCount));

        // Clear all backseat radio group selections
        backseat_car_group.clearCheck();
        backseat_a_group.clearCheck();
        backseat_b_group.clearCheck();
        backseat_c_group.clearCheck();
        backseat_d_group.clearCheck();
        backseat_e_group.clearCheck();
        backseat_f_group.clearCheck();
    }

    public void addHelmetRecord(View view) {
        // Validate that all required radio groups have selections
        if (helmet_vehicle_group.getCheckedRadioButtonId() == -1) {
            new AlertDialog.Builder(this)
                .setTitle("Selection Required")
                .setMessage("Please select a vehicle type.")
                .setPositiveButton("OK", null)
                .show();
            return;
        }

        if (helmet_number_group.getCheckedRadioButtonId() == -1) {
            new AlertDialog.Builder(this)
                .setTitle("Selection Required")
                .setMessage("Please select the number of occupants.")
                .setPositiveButton("OK", null)
                .show();
            return;
        }

        if (helmet_belted_group.getCheckedRadioButtonId() == -1) {
            new AlertDialog.Builder(this)
                .setTitle("Selection Required")
                .setMessage("Please select who has a helmet.")
                .setPositiveButton("OK", null)
                .show();
            return;
        }

        if (cal == null) {
            cal = Calendar.getInstance();
        }
        RadioButton helmetVehicleButton = (RadioButton)findViewById(helmet_vehicle_group.getCheckedRadioButtonId());
        RadioButton helmetNumberButton = (RadioButton)findViewById(helmet_number_group.getCheckedRadioButtonId());
        RadioButton helmetBeltedButton = (RadioButton)findViewById(helmet_belted_group.getCheckedRadioButtonId());

        String [] entry = {
                Integer.toString(helmetCount + 1),
                code,
                Utilities.CSV.weekdayToInt(cal.get(Calendar.DAY_OF_WEEK)),
                Utilities.CSV.daytimeToInt(cal.get(Calendar.HOUR_OF_DAY)),
                Utilities.CSV.weatherToInt(weather, this),
                Utilities.CSV.islandToInt(island, this),
                Utilities.CSV.helmetVehicleToInt(helmetVehicleButton.getText().toString()),
                Utilities.CSV.getDriverHelmetCode(helmetBeltedButton.getText().toString()),
                Utilities.CSV.getPassengerHelmetPresenceCode(helmetNumberButton.getText().toString()),
                Utilities.CSV.getPassengerHelmetCode(helmetBeltedButton.getText().toString()),
        };
        helmetWriter.writeNext(entry);
        helmetCount++;
        helmetEntryView.setText(String.format("Entries: %d", helmetCount));

        // Clear all radio button selections
        helmet_vehicle_group.clearCheck();
        helmet_number_group.clearCheck();
        helmet_belted_group.clearCheck();

        // Re-enable passenger and both buttons
        helmet_passenger_button.setEnabled(true);
        helmet_both_button.setEnabled(true);
    }

    public void addTruckRecord(View view) {
        // Validate that all required radio groups have selections
        if (truck_number_group.getCheckedRadioButtonId() == -1) {
            new AlertDialog.Builder(this)
                .setTitle("Selection Required")
                .setMessage("Please select the number of occupants in the cab.")
                .setPositiveButton("OK", null)
                .show();
            return;
        }

        if (truck_belted_group.getCheckedRadioButtonId() == -1) {
            new AlertDialog.Builder(this)
                .setTitle("Selection Required")
                .setMessage("Please select who has a helmet in the cab.")
                .setPositiveButton("OK", null)
                .show();
            return;
        }

        if (cal == null) {
            cal = Calendar.getInstance();
        }
        RadioButton truckNumberButton = (RadioButton)findViewById(truck_number_group.getCheckedRadioButtonId());
        RadioButton truckBeltedButton = (RadioButton)findViewById(truck_belted_group.getCheckedRadioButtonId());

        Spinner truckbedPeopleSpinner = (Spinner)findViewById(R.id.truckbed_people_spinner);
        Spinner numberChildrenSpinner = (Spinner)findViewById(R.id.number_children_spinner);
        String truckbedPeople = truckbedPeopleSpinner.getSelectedItem().toString();
        String numberChildren = numberChildrenSpinner.getSelectedItem().toString();


        String [] entry = {
                Integer.toString(truckCount + 1),
                code,
                Utilities.CSV.islandToInt(island, this),
                Utilities.CSV.weekdayToInt(cal.get(Calendar.DAY_OF_WEEK)),
                Utilities.CSV.daytimeToInt(cal.get(Calendar.HOUR_OF_DAY)),
                Utilities.CSV.weatherToInt(weather, this),

                Utilities.CSV.getPassengerHelmetPresenceCode(truckNumberButton.getText().toString()),
                Utilities.CSV.getDriverHelmetCode(truckBeltedButton.getText().toString()),
                Utilities.CSV.getPassengerHelmetCode(truckBeltedButton.getText().toString()),
                truckbedPeople,
                numberChildren
        };
        truckWriter.writeNext(entry);
        truckCount++;
        truckEntryView.setText(String.format("Entries: %d", truckCount));

        // Clear all radio button selections and reset spinners
        truck_number_group.clearCheck();
        truck_belted_group.clearCheck();
        truckbedPeopleSpinner.setSelection(0);
        numberChildrenSpinner.setSelection(0);

        // Re-enable passenger and both buttons
        truck_passenger_button.setEnabled(true);
        truck_both_button.setEnabled(true);
    }

    public void add_truck_record(View view) {
        addTruckRecord(view);
    }

    public void add_helmet_record(View view) {
        addHelmetRecord(view);
    }

    public void add_backseat_record(View view) {
        addBackseatRecord(view);
    }

    public void disable_belted_options(View view) {
        truck_passenger_button.setEnabled(false);
        truck_both_button.setEnabled(false);
        helmet_passenger_button.setEnabled(false);
        helmet_both_button.setEnabled(false);

        // Clear selections if they were previously selected
        if (truck_belted_group.getCheckedRadioButtonId() == R.id.truck_passenger_button ||
            truck_belted_group.getCheckedRadioButtonId() == R.id.truck_both_button) {
            truck_belted_group.clearCheck();
        }
        if (helmet_belted_group.getCheckedRadioButtonId() == R.id.helmet_passenger_button ||
            helmet_belted_group.getCheckedRadioButtonId() == R.id.helmet_both_button) {
            helmet_belted_group.clearCheck();
        }
    }

    public void enable_belted_buttons(View view) {
        truck_passenger_button.setEnabled(true);
        truck_both_button.setEnabled(true);
        helmet_passenger_button.setEnabled(true);
        helmet_both_button.setEnabled(true);
    }

    public void clear_truck_form(View view) {
        // Clear all truck radio group selections
        truck_number_group.clearCheck();
        truck_belted_group.clearCheck();

        // Reset spinners to first position (0)
        Spinner truckbedPeopleSpinner = (Spinner)findViewById(R.id.truckbed_people_spinner);
        Spinner numberChildrenSpinner = (Spinner)findViewById(R.id.number_children_spinner);
        truckbedPeopleSpinner.setSelection(0);
        numberChildrenSpinner.setSelection(0);

        // Re-enable passenger and both buttons
        truck_passenger_button.setEnabled(true);
        truck_both_button.setEnabled(true);
    }

    public void clear_helmet_form(View view) {
        // Clear all helmet radio group selections
        helmet_vehicle_group.clearCheck();
        helmet_number_group.clearCheck();
        helmet_belted_group.clearCheck();

        // Re-enable passenger and both buttons
        helmet_passenger_button.setEnabled(true);
        helmet_both_button.setEnabled(true);
    }

    public void clear_backseat_form(View view) {
        // Clear backseat car group selection
        backseat_car_group.clearCheck();

        // Clear all backseat code selections
        backseat_a_group.clearCheck();
        backseat_b_group.clearCheck();
        backseat_c_group.clearCheck();
        backseat_d_group.clearCheck();
        backseat_e_group.clearCheck();
        backseat_f_group.clearCheck();
    }

    @Override
    public void onBackPressed() {
        new AlertDialog.Builder(this)
            .setTitle("Exit Survey")
            .setMessage("Are you sure you want to exit this survey? Any unsaved data will be lost.")
            .setPositiveButton("Exit", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    OtherSurvey.super.onBackPressed();
                }
            })
            .setNegativeButton("Cancel", null)
            .show();
    }
}