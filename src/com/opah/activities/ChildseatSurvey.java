package com.opah.activities;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import au.com.bytecode.opencsv.CSVWriter;
import com.opah.utilities.Utilities;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Calendar;

/**
 * Created by brandon on 4/16/14.
 */
public class ChildseatSurvey extends Activity {

    private TextView filename_view, entry_count_view;
    private String code, island, time, weather;
    private File out_put;
    private CSVWriter csvwriter;
    private Calendar cal;
    private int entry_count;
    private RadioGroup number_group, belted_group, child_group, location_group, position_group;
    private RadioButton passenger_button, both_button;
    private Spinner code_spinner;

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.childseat_survey);
        getActionBar().setTitle("Childseat Survey");
        initVariables();
    }

    @Override
    public void onPause() {
        super.onPause();
        try {
            csvwriter.writeNext(Utilities.CSV.childseat_csv_columns);
            csvwriter.close();
        } catch (IOException e) {
            e.printStackTrace();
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
        filename_view = (TextView) findViewById(R.id.filename);
        entry_count_view = (TextView) findViewById(R.id.entry_count);
        if (Utilities.isExternalStorageWritable()) {
            File file = Utilities.getAlbumStorageDir("opah");
            cal = Calendar.getInstance();
            String filename = String.format("css%s_%d%d_%d%d.csv",
                    code,
                    (cal.get(Calendar.MONTH) + 1),
                    cal.get(Calendar.DAY_OF_MONTH),
                    cal.get(Calendar.HOUR_OF_DAY),
                    cal.get(Calendar.MINUTE));
            filename_view.setText(filename);
            entry_count_view.setText("Entries: 0");
            out_put = new File(file, filename);
            try {
                csvwriter = new CSVWriter(new FileWriter(out_put, true));
            } catch (IOException e) {
                Utilities.raiseErrorMessage(e.toString(), ChildseatSurvey.this);
            }
        }

//      Views Init
        number_group = (RadioGroup) findViewById(R.id.number_group);
        number_group.check(R.id.one_button);

        belted_group = (RadioGroup) findViewById(R.id.belted_group);
        belted_group.check(R.id.not_button);

        child_group = (RadioGroup) findViewById(R.id.child_group);
        child_group.check(R.id.infant_button);

        position_group = (RadioGroup) findViewById(R.id.position_group);
        position_group.check(R.id.front_button);

        location_group = (RadioGroup) findViewById(R.id.location_group);
        location_group.check(R.id.forward_button);

        passenger_button = (RadioButton) findViewById(R.id.passenger_button);
        both_button = (RadioButton) findViewById(R.id.both_button);
        code_spinner = (Spinner) findViewById(R.id.code_spinner);


    }

    public void add_record(View view) {
        String[] entry = create_entry("Standard");
        csvwriter.writeNext(entry);
        entry_count++;
        entry_count_view.setText(String.format("Entries: %d", entry_count));
    }

    public void add_unsure_record(View view) {
        String[] entry = create_entry("Unsure");
        csvwriter.writeNext(entry);
        entry_count++;
        entry_count_view.setText(String.format("Entries: %d", entry_count));
    }

    public String[] create_entry(String type) {
        RadioButton number_button = (RadioButton) findViewById(number_group.getCheckedRadioButtonId());
        RadioButton belted_button = (RadioButton) findViewById(belted_group.getCheckedRadioButtonId());
        RadioButton child_button = (RadioButton) findViewById(child_group.getCheckedRadioButtonId());
        RadioButton location_button = (RadioButton) findViewById(location_group.getCheckedRadioButtonId());
        RadioButton position_button = (RadioButton) findViewById(position_group.getCheckedRadioButtonId());
        String driver_code;

        if (type.equalsIgnoreCase("Standard")) {
            driver_code = Utilities.CSV.seatbelt_get_code(number_button.getText().toString(), belted_button.getText().toString());
        } else {
            driver_code = Utilities.CSV.unsure_code;
        }
        String[] entry = {
                Integer.toString(entry_count),
                code,
                Utilities.CSV.weekdayToInt(cal.get(Calendar.DAY_OF_WEEK)),
                Utilities.CSV.daytimeToInt(cal.get(Calendar.HOUR_OF_DAY)),
                Utilities.CSV.weatherToInt(weather, this),
                Utilities.CSV.islandToInt(island, this),
                driver_code,
                Utilities.CSV.childToInt(child_button.getText().toString()),
                Utilities.CSV.locationToInt(location_button.getText().toString()),
                Utilities.CSV.kidToInt(code_spinner.getSelectedItem().toString(), this),
                Utilities.CSV.positionToInt(position_button.getText().toString())
        };
        return entry;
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