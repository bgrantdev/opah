package com.opah.activities;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class OpahMain extends AppCompatActivity {

    private Button btnOahu, btnMaui, btnHawaii, btnKauai;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_islands);
        
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Select Island");
        }

        btnOahu = findViewById(R.id.btn_oahu);
        btnMaui = findViewById(R.id.btn_maui);
        btnHawaii = findViewById(R.id.btn_hawaii);
        btnKauai = findViewById(R.id.btn_kauai);

        btnOahu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openSelectSite("Oahu");
            }
        });

        btnMaui.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openSelectSite("Maui");
            }
        });

        btnHawaii.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openSelectSite("Hawaii");
            }
        });

        btnKauai.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openSelectSite("Kauai");
            }
        });
    }

    private void openSelectSite(String island) {
        Intent intent = new Intent(OpahMain.this, SelectSite.class);
        Bundle bundle = new Bundle();
        bundle.putString("island", island);
        intent.putExtras(bundle);
        startActivity(intent);
    }
}
