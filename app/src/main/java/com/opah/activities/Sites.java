package com.opah.activities;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.opah.adapters.SiteAdapter;
import com.opah.data.entities.Site;
import com.opah.viewmodel.SiteViewModel;

public class Sites extends AppCompatActivity implements SiteAdapter.OnSiteClickListener {

    private RecyclerView recyclerView;
    private SiteAdapter siteAdapter;
    private SiteViewModel siteViewModel;

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.sites);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Add/Edit Site");
        }

        // Initialize RecyclerView
        recyclerView = findViewById(android.R.id.list);
        siteAdapter = new SiteAdapter(this, this);
        recyclerView.setAdapter(siteAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Initialize ViewModel
        siteViewModel = new ViewModelProvider(this).get(SiteViewModel.class);

        // Observe the LiveData
        siteViewModel.getAllSites().observe(this, sites -> {
            siteAdapter.setSites(sites);
        });
    }

    @Override
    public void onSiteClick(Site site) {
        Bundle bundle = new Bundle();
        bundle.putInt("id", site.id);
        bundle.putString("code", String.valueOf(site.code));
        bundle.putString("description", site.description);
        bundle.putString("island", site.island);
        bundle.putString("time", site.time);
        Intent intent = new Intent(Sites.this, com.opah.activities.Site.class);
        intent.putExtras(bundle);
        startActivity(intent);
    }


    public void launch_site_activity(View view) {
        Intent intent = new Intent(this, com.opah.activities.Site.class);
        startActivity(intent);
    }
}