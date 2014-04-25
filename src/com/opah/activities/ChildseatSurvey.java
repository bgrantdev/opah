package com.opah.activities;

import android.app.Activity;
import android.os.Bundle;

/**
 * Created by brandon on 4/16/14.
 */
public class ChildseatSurvey extends Activity {



    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.childseat_survey);
        getActionBar().setTitle("Childseat Survey");

        initVariables();


    }

    @Override
    public void onPause(){
        super.onPause();
    }

    private void initVariables() {


    }
}