package com.opah.activities;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.opah.utilities.Utilities;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Calendar;

/**
 * Created by brandon on 4/16/14.
 */
public class OtherSurvey extends AppCompatActivity {


    private String code, island, weather, time;
    private Utilities.CSVWriter truckWriter, helmetWriter, backseatWriter;
    private File truckFile, helmetFile, backseatFile;
    private int truckCount, helmetCount, backseatCount;
    private TextView truckFilenameView, truckEntryView, helmetFilenameView, helmetEntryView, backseatFilenameView, backseatEntryView;
    private Calendar calendar;
    private RadioGroup truckOccGroup, truckBeltGroup, helmVehGroup, helmOccGroup, helmHelmGroup;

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

        backseatCount++;
        backseatEntryView.setText(String.format("Entries: %d", backseatCount));
    }

    public void addHelmetRecord(View view) {

        helmetCount++;
        helmetEntryView.setText(String.format("Entries: %d", helmetCount));
    }

    public void addTruckRecord(View view) {


        truckCount++;
        truckEntryView.setText(String.format("Entries: %d", truckCount));

    }
}