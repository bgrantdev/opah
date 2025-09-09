package com.opah.activities;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.lifecycle.Observer;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import android.content.res.Configuration;
import android.view.MenuItem;
import com.opah.utilities.Utilities;
import com.opah.data.repository.SiteRepository;
import com.opah.data.entities.Site;

import java.util.Calendar;
import java.util.List;


public class SelectSite extends AppCompatActivity {

    private DrawerLayout drawer;
    private ListView drawerList, sitesList;
    private String[] menuOptions;
    private ActionBarDrawerToggle mDrawerToggle;
    private ArrayAdapter<Site> siteAdapter;
    private Calendar calendar;
    private SiteRepository siteRepository;
    private String selectedIsland;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main);
        
        // Get the selected island from the intent
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            selectedIsland = extras.getString("island");
        }
        
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Select Site - " + selectedIsland);
        }
        calendar = Calendar.getInstance();
        drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        drawerList = (ListView) findViewById(R.id.left_drawer);
        menuOptions = getResources().getStringArray(R.array.menu_options);
        drawerList.setAdapter(new ArrayAdapter<String>(this, R.layout.drawer_list_item, menuOptions));
        drawerList.setOnItemClickListener(new DrawerItemClickListener());
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setHomeButtonEnabled(true);
        }
        mDrawerToggle = new ActionBarDrawerToggle(
                this,                  /* host Activity */
                drawer,         /* DrawerLayout object */
                R.string.drawer_open,  /* "open drawer" description for accessibility */
                R.string.drawer_close  /* "close drawer" description for accessibility */
        ) {
            public void onDrawerClosed(View view) {
                if (getSupportActionBar() != null) {
                    getSupportActionBar().setTitle("Opah - Select Site");
                }
                invalidateOptionsMenu();
            }

            public void onDrawerOpened(View drawerView) {
                if (getSupportActionBar() != null) {
                    getSupportActionBar().setTitle("Options");
                }
                invalidateOptionsMenu();
            }
        };
        drawer.addDrawerListener(mDrawerToggle);

        //Set up sites list and Repository
        siteRepository = new SiteRepository(getApplication());
        siteRepository.initializeWithSampleData();
        
        sitesList = (ListView) findViewById(R.id.sites_list);
        siteAdapter = new ArrayAdapter<Site>(this, R.layout.list_site_row, R.id.site_description) {
            @Override
            public View getView(int position, View convertView, android.view.ViewGroup parent) {
                View view = super.getView(position, convertView, parent);
                Site site = getItem(position);
                if (site != null) {
                    TextView codeView = view.findViewById(R.id.site_code);
                    TextView descView = view.findViewById(R.id.site_description);
                    TextView islandView = view.findViewById(R.id.site_island);
                    TextView timeView = view.findViewById(R.id.site_time);
                    
                    if (codeView != null) codeView.setText(String.valueOf(site.code));
                    if (descView != null) descView.setText(site.description);
                    if (islandView != null) islandView.setText(site.island);
                    if (timeView != null) timeView.setText(site.time);
                }
                return view;
            }
        };
        
        sitesList.setOnItemClickListener(new SiteListItemClickListener());
        sitesList.setAdapter(siteAdapter);
        
        // Observe the LiveData from Repository
        siteRepository.getAllSites().observe(this, new Observer<List<Site>>() {
            @Override
            public void onChanged(List<Site> sites) {
                siteAdapter.clear();
                if (sites != null) {
                    // Filter sites by selected island
                    for (Site site : sites) {
                        if (selectedIsland == null || site.island.equalsIgnoreCase(selectedIsland)) {
                            siteAdapter.add(site);
                        }
                    }
                }
                siteAdapter.notifyDataSetChanged();
            }
        });
    }

    @Override
    public void onResume() {
        super.onResume();
        drawer.closeDrawers();
    }


    //DRAWER METHODS
    @Override
    protected void onPostCreate(Bundle savedInstanceState) {
        super.onPostCreate(savedInstanceState);
        // Sync the toggle state after onRestoreInstanceState has occurred.
        mDrawerToggle.syncState();
    }

    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        mDrawerToggle.onConfigurationChanged(newConfig);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Pass the event to ActionBarDrawerToggle, if it returns
        // true, then it has handled the app icon touch event
        if (mDrawerToggle.onOptionsItemSelected(item)) {
            return true;
        }
        // Handle your other action bar items...
        return super.onOptionsItemSelected(item);
    }



    //PRIVATE CLASSES
    private class DrawerItemClickListener implements AdapterView.OnItemClickListener {

        @Override
        public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
            TextView textView = (TextView) view;

            switch (position) {
                case 0:
                    Intent intent = new Intent(SelectSite.this, Sites.class);
                    startActivity(intent);
                    break;
                case 1:
                    Intent startMain = new Intent(Intent.ACTION_MAIN);
                    startMain.addCategory(Intent.CATEGORY_HOME);
                    startMain.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    startActivity(startMain);
                    break;
            }
        }
    }

    private class SiteListItemClickListener implements AdapterView.OnItemClickListener {

        @Override
        public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
            Site site = siteAdapter.getItem(position);
            if (site != null) {
                if (site.time.equalsIgnoreCase("day") && calendar.get(Calendar.HOUR_OF_DAY) >= 18){
                    Utilities.raiseErrorMessage("It is past 6pm this site is for daytime only", SelectSite.this);
                }else if(site.time.equalsIgnoreCase("night")  && calendar.get(Calendar.HOUR_OF_DAY) < 18){
                    Utilities.raiseErrorMessage("It is not 6pm this site is for night time only.", SelectSite.this);
                }
                else{
                    Bundle bundle = new Bundle();
                    bundle.putInt("id", site.id);
                    bundle.putString("code", String.valueOf(site.code));
                    bundle.putString("description", site.description);
                    bundle.putString("island", site.island);
                    bundle.putString("time", site.time);
                    Intent intent = new Intent(SelectSite.this, SelectSurvey.class);
                    intent.putExtras(bundle);
                    startActivity(intent);
                }
            }
        }
    }
}