package com.opah.activities;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CursorAdapter;
import android.widget.Spinner;

/**
 * Created by brandon on 4/7/14.
 */
public class SelectSite extends Activity {
    Spinner site_spinner;
    Spinner weather_spinner;


    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.select_site);
        site_spinner = (Spinner)findViewById(R.id.site_spinner);

    }

    public void next_activity(View view) {
        //Get the site info code

        Intent intent = new Intent(this, SelectSurveyType.class);
        startActivity(intent);
    }
}