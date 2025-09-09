package com.opah.activities;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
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

        if (Utilities.isExternalStorageWritable(this)){
            File file = Utilities.getAlbumStorageDir("opah");
            cal = Calendar.getInstance();
            String filename = String.format("sb%s_%d%d_%d%d.csv",
                    code,
                    (cal.get(Calendar.MONTH)+1),
                    cal.get(Calendar.DAY_OF_MONTH),
                    cal.get(Calendar.HOUR_OF_DAY),
                    cal.get(Calendar.MINUTE));
            filenameView.setText(filename);
            entryCountView.setText("Entries: 0");
            outPut = new File(file, filename);
            try{
                csvwriter = new Utilities.CSVWriter(new FileWriter(outPut, true));
            }
            catch (IOException e){
                Utilities.raiseErrorMessage(e.toString(), SeatbeltSurvey.this);
            }
        }
        carGroup = (RadioGroup)findViewById(R.id.car_group);
        numberGroup = (RadioGroup)findViewById(R.id.number_group);
        beltedGroup = (RadioGroup)findViewById(R.id.belted_group);
        passengerButton = (RadioButton)findViewById(R.id.passenger_button);
        bothButton = (RadioButton)findViewById(R.id.both_button);
        
        // Initialize buttons and set click listeners
        unsureButton = (Button)findViewById(R.id.unsure_button);
        nextButton = (Button)findViewById(R.id.next_button);
        car1dButton = (Button)findViewById(R.id.car1d_button);
        truck1dButton = (Button)findViewById(R.id.truck1d_button);
        van1dButton = (Button)findViewById(R.id.van1d_button);
        suv1dButton = (Button)findViewById(R.id.suv1d_button);
        car2dButton = (Button)findViewById(R.id.car2d_button);
        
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

    }


    public void addRecord(View view) {
        RadioButton numberButton = (RadioButton)findViewById(numberGroup.getCheckedRadioButtonId());
        RadioButton beltedButton = (RadioButton)findViewById(beltedGroup.getCheckedRadioButtonId());
        String [] entry = createEntry();
        entry[entry.length-1] = Utilities.CSV.seatbeltGetCode(numberButton.getText().toString(), beltedButton.getText().toString());
        csvwriter.writeNext(entry);
        entryCount++;
        entryCountView.setText(String.format("Entries: %d", entryCount));
    }

    public void addCar1dRecord(View view) {
        String [] entry = createEntry();
        entry[entry.length-1] = "CAR1D";
        csvwriter.writeNext(entry);
        entryCount++;
        entryCountView.setText(String.format("Entries: %d", entryCount));
    }

    public void addUnsureRecord(View view){
        String [] entry = createEntry();
        entry[entry.length-1] = Utilities.CSV.unsureCode;
        csvwriter.writeNext(entry);
        entryCount++;
        entryCountView.setText(String.format("Entries: %d", entryCount));
    }

    public String [] createEntry(){
        RadioButton carButton = (RadioButton)findViewById(carGroup.getCheckedRadioButtonId());
        ToggleButton cellButton = (ToggleButton)findViewById(R.id.cell_button);
        String [] entry = {
                Integer.toString(entryCount),
                code,
                Utilities.CSV.weekdayToInt(cal.get(Calendar.DAY_OF_WEEK)),
                Utilities.CSV.daytimeToInt(cal.get(Calendar.HOUR_OF_DAY)),
                Utilities.CSV.weatherToInt(weather, this),
                Utilities.CSV.islandToInt(island, this),
                Utilities.CSV.vehicleToInt(carButton.getText().toString(), this),
                Utilities.CSV.cellToInt(cellButton.isChecked(), this),
                "code placeholder",
        };
        return entry;
    }

    @Override
    public void onPause(){
        super.onPause();
        csvwriter.writeNext(Utilities.CSV.seatbeltCsvColumns);
        csvwriter.close();
    }

    public void disableBeltedOptions(View view) {
        passengerButton.setEnabled(false);
        bothButton.setEnabled(false);

    }

    public void enableBeltedButtons(View view) {
        passengerButton.setEnabled(true);
        bothButton.setEnabled(true);

    }
    
    public void addTruck1dRecord(View view) {
        String [] entry = createEntry();
        entry[entry.length-1] = "TRUCK1D";
        csvwriter.writeNext(entry);
        entryCount++;
        entryCountView.setText(String.format("Entries: %d", entryCount));
    }
    
    public void addVan1dRecord(View view) {
        String [] entry = createEntry();
        entry[entry.length-1] = "VAN1D";
        csvwriter.writeNext(entry);
        entryCount++;
        entryCountView.setText(String.format("Entries: %d", entryCount));
    }
    
    public void addSuv1dRecord(View view) {
        String [] entry = createEntry();
        entry[entry.length-1] = "SUV1D";
        csvwriter.writeNext(entry);
        entryCount++;
        entryCountView.setText(String.format("Entries: %d", entryCount));
    }
    
    public void addCar2dRecord(View view) {
        String [] entry = createEntry();
        entry[entry.length-1] = "CAR2D";
        csvwriter.writeNext(entry);
        entryCount++;
        entryCountView.setText(String.format("Entries: %d", entryCount));
    }
}