package com.opah.activities;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ContentValues;
import android.net.Uri;
import android.os.Bundle;
import android.preference.EditTextPreference;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import com.opah.data.OpahContentProvider;
import com.opah.data.OpahDatabase;

import java.sql.SQLException;

public class Site extends Activity {

    Spinner island_spinner;
    EditText code;
    EditText description;

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.site);
        code = (EditText)findViewById(R.id.site_code_input);
        description = (EditText)findViewById(R.id.site_description_input);
        island_spinner = (Spinner)findViewById(R.id.island_spinner);
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this, R.array.islands, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        island_spinner.setAdapter(adapter);

    }

    public void save_site(View view) {
        if (code.getText().toString().isEmpty() || description.getText().toString().isEmpty()){
            //Raise Error Message or Toast no blank fields

        }
        else{
            try{
                ContentValues values = new ContentValues();
                values.put(OpahDatabase.COLUMN_SITE_CODE, code.getText().toString());
                values.put(OpahDatabase.COLUMN_SITE_DESCRIPTION, description.getText().toString());
                values.put(OpahDatabase.COLUMN_SITE_ISLAND, island_spinner.getSelectedItem().toString());
                Uri uri = getContentResolver().insert(OpahContentProvider.SITE_URI, values);
            }
            catch(Exception exception){
                AlertDialog alert = new AlertDialog.Builder(this).create();
                alert.setMessage(exception.getMessage());
            }

        }

    }
}