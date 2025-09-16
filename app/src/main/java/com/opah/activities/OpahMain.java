package com.opah.activities;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;

public class OpahMain extends AppCompatActivity {

    private Button btnOahu, btnMaui, btnHawaii, btnKauai;
    private static final int STORAGE_PERMISSION_REQUEST_CODE = 100;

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

        // Check storage permissions on startup
        checkStoragePermissions();
    }

    private void openSelectSite(String island) {
        Intent intent = new Intent(OpahMain.this, SelectSite.class);
        Bundle bundle = new Bundle();
        bundle.putString("island", island);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    private void checkStoragePermissions() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) { // Android 13+
            // Check for READ_MEDIA permissions
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED ||
                ContextCompat.checkSelfPermission(this, Manifest.permission.READ_MEDIA_VIDEO) != PackageManager.PERMISSION_GRANTED ||
                ContextCompat.checkSelfPermission(this, Manifest.permission.READ_MEDIA_AUDIO) != PackageManager.PERMISSION_GRANTED) {

                showPermissionExplanation();
            }
        } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) { // Android 6+
            // Check for legacy storage permissions
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED ||
                (Build.VERSION.SDK_INT <= Build.VERSION_CODES.P &&
                 ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED)) {

                showPermissionExplanation();
            }
        }
    }

    private void showPermissionExplanation() {
        new AlertDialog.Builder(this)
            .setTitle("Storage Permission Required")
            .setMessage("This app needs storage access to save survey data. Without permission, survey data will not be saved to files.")
            .setPositiveButton("Grant Permission", (dialog, which) -> requestStoragePermissions())
            .setNegativeButton("Continue Without Permission", (dialog, which) -> {
                Toast.makeText(this, "Survey data will not be saved", Toast.LENGTH_LONG).show();
            })
            .setCancelable(false)
            .show();
    }

    private void requestStoragePermissions() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) { // Android 13+
            ActivityCompat.requestPermissions(this,
                new String[]{
                    Manifest.permission.READ_MEDIA_IMAGES,
                    Manifest.permission.READ_MEDIA_VIDEO,
                    Manifest.permission.READ_MEDIA_AUDIO
                }, STORAGE_PERMISSION_REQUEST_CODE);
        } else { // Android 6-12
            if (Build.VERSION.SDK_INT <= Build.VERSION_CODES.P) {
                ActivityCompat.requestPermissions(this,
                    new String[]{
                        Manifest.permission.READ_EXTERNAL_STORAGE,
                        Manifest.permission.WRITE_EXTERNAL_STORAGE
                    }, STORAGE_PERMISSION_REQUEST_CODE);
            } else {
                ActivityCompat.requestPermissions(this,
                    new String[]{
                        Manifest.permission.READ_EXTERNAL_STORAGE
                    }, STORAGE_PERMISSION_REQUEST_CODE);
            }
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == STORAGE_PERMISSION_REQUEST_CODE) {
            boolean allPermissionsGranted = true;
            for (int result : grantResults) {
                if (result != PackageManager.PERMISSION_GRANTED) {
                    allPermissionsGranted = false;
                    break;
                }
            }

            if (allPermissionsGranted) {
                Toast.makeText(this, "Storage permissions granted. Survey data will be saved.", Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(this, "Storage permissions denied. Survey data will not be saved.", Toast.LENGTH_LONG).show();
            }
        }
    }
}
