package com.opah.activities;

import android.app.Activity;
import android.content.ContentValues;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import com.opah.utilities.Utilities;
import com.opah.data.OpahContentProvider;
import com.opah.data.OpahDatabase;

import java.util.ArrayList;
import java.util.Arrays;

public class Site extends Activity {

    Spinner island_spinner, time_spinner;
    EditText code_input, description_input;
    String code, island, description, time;
    int site_id;

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.site);
        getActionBar().setTitle("New Site");
        code_input = (EditText)findViewById(R.id.site_code_input);
        description_input = (EditText)findViewById(R.id.site_description_input);
        island_spinner = (Spinner)findViewById(R.id.island_spinner);
        time_spinner = (Spinner)findViewById(R.id.time_spinner);

        if (getIntent().getExtras() != null){
            getActionBar().setTitle("Edit Site");
            site_id = getIntent().getIntExtra("id", -1);
            code = getIntent().getStringExtra("code");
            description = getIntent().getStringExtra("description");
            island = getIntent().getStringExtra("island");
            time = getIntent().getStringExtra("time");
            code_input.setText(code);
            description_input.setText(description);
            island_spinner.setSelection(getIndex(island, R.array.islands));
            island_spinner.setSelection(getIndex(island, R.array.islands));
        }
    }

    public void save_site(View view) {
        if (code_input.getText().toString().isEmpty() || description_input.getText().toString().isEmpty()){
            Utilities.raiseErrorMessage("Fields cannot be blank", this);
        }
        if (code_input.getText().toString().length() > 4 || code_input.getText().toString().length() < 4){
            Utilities.raiseErrorMessage("Site code must be four digits.", this);
        }
        else{
            try{
                ContentValues values = new ContentValues();
                values.put(OpahDatabase.COLUMN_SITE_CODE, code_input.getText().toString());
                values.put(OpahDatabase.COLUMN_SITE_DESCRIPTION, description_input.getText().toString());
                values.put(OpahDatabase.COLUMN_SITE_ISLAND, island_spinner.getSelectedItem().toString());
                values.put(OpahDatabase.COLUMN_SITE_TIME, time_spinner.getSelectedItem().toString());
                if (site_id > 0){
                    String selection = "_id = ? ";
                    String [] selectionArgs = { Integer.toString(site_id)};
                    getContentResolver().update(OpahContentProvider.SITE_URI, values, selection, selectionArgs);
                }
                else{
                    Uri uri = getContentResolver().insert(OpahContentProvider.SITE_URI, values);
                }
            }
            catch(Exception exception){
                Utilities.raiseErrorMessage(exception.toString(), this);
            }
            this.finish();
        }
    }

    private int getIndex(String value, int array){
        ArrayList<String> list = new ArrayList(Arrays.asList(getResources().getStringArray(array)));
        int index = list.indexOf(value);
        return index;
    }
}