package com.opah.activities;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import com.opah.utilities.Utilities;
import com.opah.viewmodel.SiteViewModel;

import java.util.ArrayList;
import java.util.Arrays;

public class Site extends AppCompatActivity {

    Spinner island_spinner, time_spinner;
    EditText code_input, description_input;
    Button delete_button;
    String code, island, description, time;
    int site_id;
    private SiteViewModel siteViewModel;
    private com.opah.data.entities.Site currentSite;

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.site);
        
        // Initialize ViewModel
        siteViewModel = new ViewModelProvider(this).get(SiteViewModel.class);
        
        // Initialize views
        code_input = (EditText)findViewById(R.id.site_code_input);
        description_input = (EditText)findViewById(R.id.site_description_input);
        island_spinner = (Spinner)findViewById(R.id.island_spinner);
        time_spinner = (Spinner)findViewById(R.id.time_spinner);
        delete_button = (Button)findViewById(R.id.delete_button);

        if (getIntent().getExtras() != null){
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle("Edit Site");
            }
            site_id = getIntent().getIntExtra("id", -1);
            code = getIntent().getStringExtra("code");
            description = getIntent().getStringExtra("description");
            island = getIntent().getStringExtra("island");
            time = getIntent().getStringExtra("time");
            
            // Create Site object for editing
            currentSite = new com.opah.data.entities.Site();
            currentSite.id = site_id;
            currentSite.code = Integer.parseInt(code);
            currentSite.description = description;
            currentSite.island = island;
            currentSite.time = time;
            
            // Populate fields
            code_input.setText(code);
            description_input.setText(description);
            island_spinner.setSelection(getIndex(island, R.array.islands));
            // Use basic time array or create a simple time selection
            if (time.equals("Day")) {
                time_spinner.setSelection(0);
            } else {
                time_spinner.setSelection(1);
            }
            
            // Show delete button and set up click listener for existing sites
            delete_button.setVisibility(View.VISIBLE);
            delete_button.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    deleteSite();
                }
            });
        } else {
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle("New Site");
            }
            // Hide delete button for new sites
            delete_button.setVisibility(View.GONE);
        }
    }

    public void save_site(View view) {
        String codeText = code_input.getText().toString();
        String descriptionText = description_input.getText().toString();
        
        if (codeText.isEmpty() || descriptionText.isEmpty()){
            Utilities.raiseErrorMessage("Fields cannot be blank", this);
            return;
        }
        if (codeText.length() != 4){
            Utilities.raiseErrorMessage("Site code must be four digits.", this);
            return;
        }
        
        try{
            int codeInt = Integer.parseInt(codeText);
            String selectedIsland = island_spinner.getSelectedItem().toString();
            String selectedTime = time_spinner.getSelectedItem().toString();
            
            if (currentSite != null) {
                // Update existing site
                currentSite.code = codeInt;
                currentSite.description = descriptionText;
                currentSite.island = selectedIsland;
                currentSite.time = selectedTime;
                siteViewModel.update(currentSite);
            } else {
                // Insert new site
                com.opah.data.entities.Site newSite = new com.opah.data.entities.Site(codeInt, descriptionText, selectedIsland, selectedTime);
                siteViewModel.insert(newSite);
            }
        }
        catch(NumberFormatException exception){
            Utilities.raiseErrorMessage("Site code must be a valid number", this);
            return;
        }
        catch(Exception exception){
            Utilities.raiseErrorMessage(exception.toString(), this);
            return;
        }
        this.finish();
    }

    private int getIndex(String value, int array){
        ArrayList<String> list = new ArrayList(Arrays.asList(getResources().getStringArray(array)));
        int index = list.indexOf(value);
        return index;
    }
    
    private void deleteSite() {
        if (currentSite != null && site_id != -1) {
            try {
                siteViewModel.delete(currentSite);
                this.finish();
            } catch (Exception e) {
                Utilities.raiseErrorMessage("Error deleting site: " + e.getMessage(), this);
            }
        }
    }
}