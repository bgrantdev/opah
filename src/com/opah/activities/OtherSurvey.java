package com.opah.activities;

import android.app.Activity;
import android.os.Bundle;

/**
 * Created by brandon on 4/16/14.
 */
public class OtherSurvey extends Activity {


    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.other_survey);
        getActionBar().setTitle("Truckbed/Backseat");
    }

    @Override
    public void onPause(){
        super.onPause();


    }
}