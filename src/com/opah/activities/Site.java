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
    String code, island, description;
    int site_id;

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.site);
        code_input = (EditText)findViewById(R.id.site_code_input);
        description_input = (EditText)findViewById(R.id.site_description_input);
        island_spinner = (Spinner)findViewById(R.id.island_spinner);
        ArrayAdapter<CharSequence> island_adapter = ArrayAdapter.createFromResource(this, R.array.islands, android.R.layout.simple_spinner_item);
        island_adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        island_spinner.setAdapter(island_adapter);

        time_spinner = (Spinner)findViewById(R.id.time_spinner);
        ArrayAdapter<CharSequence> time_adapter = ArrayAdapter.createFromResource(this, R.array.times, android.R.layout.simple_spinner_item);
        time_adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        time_spinner.setAdapter(time_adapter);

        if (getIntent().getExtras() != null){
            site_id = getIntent().getIntExtra("id", -1);
            code = getIntent().getStringExtra("code");
            description = getIntent().getStringExtra("description");
            island = getIntent().getStringExtra("island");
            code_input.setText(code);
            description_input.setText(description);
            island_spinner.setSelection(getIndex(island));
        }
    }

    public void save_site(View view) {
        if (code_input.getText().toString().isEmpty() || description_input.getText().toString().isEmpty()){
            Utilities.raiseErrorMessage("Fields cannot be blank", this);
        }
        else{
            try{
                ContentValues values = new ContentValues();
                values.put(OpahDatabase.COLUMN_SITE_CODE, code_input.getText().toString());
                values.put(OpahDatabase.COLUMN_SITE_DESCRIPTION, description_input.getText().toString());
                values.put(OpahDatabase.COLUMN_SITE_ISLAND, island_spinner.getSelectedItem().toString());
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
        }
    }

    private int getIndex(String myString){
        ArrayList<String> list = new ArrayList(Arrays.asList(getResources().getStringArray(R.array.islands)));
        int index = list.indexOf(myString);
        return index;
    }
}