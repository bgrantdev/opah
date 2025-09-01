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


public class OpahMain extends AppCompatActivity {

    private DrawerLayout drawer;
    private ListView drawerList, sites_list;
    private String[] menu_options;
    private ActionBarDrawerToggle mDrawerToggle;
    private ArrayAdapter<Site> site_adapter;
    private Calendar calendar;
    private SiteRepository siteRepository;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Select Site");
        }
        calendar = Calendar.getInstance();
        drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        drawerList = (ListView) findViewById(R.id.left_drawer);
        menu_options = getResources().getStringArray(R.array.menu_options);
        drawerList.setAdapter(new ArrayAdapter<String>(this, R.layout.drawer_list_item, menu_options));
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
        
        sites_list = (ListView) findViewById(R.id.sites_list);
        site_adapter = new ArrayAdapter<Site>(this, R.layout.list_site_row, R.id.site_description) {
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
        
        sites_list.setOnItemClickListener(new SiteListItemClickListener());
        sites_list.setAdapter(site_adapter);
        
        // Observe the LiveData from Repository
        siteRepository.getAllSites().observe(this, new Observer<List<Site>>() {
            @Override
            public void onChanged(List<Site> sites) {
                site_adapter.clear();
                if (sites != null) {
                    site_adapter.addAll(sites);
                }
                site_adapter.notifyDataSetChanged();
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
                    Intent intent = new Intent(OpahMain.this, Sites.class);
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
            Site site = site_adapter.getItem(position);
            if (site != null) {
                if (site.time.equalsIgnoreCase("day") && calendar.get(Calendar.HOUR_OF_DAY) >= 18){
                    Utilities.raiseErrorMessage("It is past 6pm this site is for daytime only", OpahMain.this);
                }else if(site.time.equalsIgnoreCase("night")  && calendar.get(Calendar.HOUR_OF_DAY) < 18){
                    Utilities.raiseErrorMessage("It is not 6pm this site is for night time only.", OpahMain.this);
                }
                else{
                    Bundle bundle = new Bundle();
                    bundle.putInt("id", site.id);
                    bundle.putString("code", String.valueOf(site.code));
                    bundle.putString("description", site.description);
                    bundle.putString("island", site.island);
                    bundle.putString("time", site.time);
                    Intent intent = new Intent(OpahMain.this, SelectSurvey.class);
                    intent.putExtras(bundle);
                    startActivity(intent);
                }
            }
        }
    }
}
