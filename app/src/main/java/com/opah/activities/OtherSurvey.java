package com.opah.activities;

import android.app.Activity;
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
public class OtherSurvey extends Activity {


    private String code, island, weather, time;
    private Utilities.CSVWriter truck_writer, helmet_writer, backseat_writer;
    private File truck_file, helmet_file, backseat_file;
    private int truck_count, helmet_count, backseat_count;
    private TextView truck_filename_view, truck_entry_view, helmet_filename_view, helmet_entry_view, backseat_filename_view, backseat_entry_view;
    private Calendar calendar;
    private RadioGroup truck_occ_group, truck_belt_group, helm_veh_group, helm_occ_group, helm_helm_group;

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.other_survey);
        if (getActionBar() != null) {
            getActionBar().setTitle("Truckbed/Helmet/Backseat Survey");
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

        truck_filename_view = (TextView) findViewById(R.id.truck_filename_view);
        truck_entry_view = (TextView) findViewById(R.id.truck_entry_view);
        helmet_filename_view = (TextView) findViewById(R.id.helmet_filename_view);
        helmet_entry_view = (TextView) findViewById(R.id.helmet_entry_view);
        backseat_filename_view = (TextView) findViewById(R.id.backseat_filename_view);
        backseat_entry_view = (TextView) findViewById(R.id.backseat_entry_view);
        if (Utilities.isExternalStorageWritable(this)) {
            File file = Utilities.getAlbumStorageDir("opah");
            calendar = Calendar.getInstance();
            String truck_filename = String.format("tb%s_%d%d_%d%d.csv",
                    code,
                    (calendar.get(Calendar.MONTH) + 1),
                    calendar.get(Calendar.DAY_OF_MONTH),
                    calendar.get(Calendar.HOUR_OF_DAY),
                    calendar.get(Calendar.MINUTE)
            );
            truck_filename_view.setText(truck_filename);
            truck_entry_view.setText("Entries: 0");
            String helmet_filename = String.format("hlm%s_%d%d_%d%d.csv",
                    code,
                    (calendar.get(Calendar.MONTH) + 1),
                    calendar.get(Calendar.DAY_OF_MONTH),
                    calendar.get(Calendar.HOUR_OF_DAY),
                    calendar.get(Calendar.MINUTE)
            );
            helmet_filename_view.setText(helmet_filename);
            helmet_entry_view.setText("Entries: 0");
            String backseat_filename = String.format("bss%s_%d%d_%d%d.csv",
                    code,
                    (calendar.get(Calendar.MONTH) + 1),
                    calendar.get(Calendar.DAY_OF_MONTH),
                    calendar.get(Calendar.HOUR_OF_DAY),
                    calendar.get(Calendar.MINUTE)
            );
            backseat_filename_view.setText(backseat_filename);
            backseat_entry_view.setText("Entries: 0");
            truck_file = new File(file, truck_filename);
            helmet_file = new File(file, helmet_filename);
            backseat_file = new File(file, backseat_filename);
            try {
                truck_writer = new Utilities.CSVWriter(new FileWriter(truck_file, true));
                helmet_writer = new Utilities.CSVWriter(new FileWriter(helmet_file, true));
                backseat_writer = new Utilities.CSVWriter(new FileWriter(backseat_file, true));
            }
            catch (IOException e){
                Utilities.raiseErrorMessage(e.toString(), OtherSurvey.this);
            }
        }
    }

    public void add_backseat_record(View view) {

        backseat_count++;
        backseat_entry_view.setText(String.format("Entries: %d", backseat_count));
    }

    public void add_helmet_record(View view) {

        helmet_count++;
        helmet_entry_view.setText(String.format("Entries: %d", helmet_count));
    }

    public void add_truck_record(View view) {


        truck_count++;
        truck_entry_view.setText(String.format("Entries: %d", truck_count));

    }
}