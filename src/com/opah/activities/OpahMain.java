package com.opah.activities;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.LoaderManager;
import android.content.Context;
import android.content.Intent;
import android.content.Loader;
import android.database.Cursor;
import android.os.Bundle;
import android.support.v4.app.ActionBarDrawerToggle;
import android.support.v4.widget.DrawerLayout;
import android.view.View;
import android.widget.*;
import android.content.res.Configuration;
import android.view.MenuItem;
import com.opah.data.helpers.SiteHelper;
import com.opah.utilities.Utilities;

import java.util.Calendar;


public class OpahMain extends Activity implements LoaderManager.LoaderCallbacks<Cursor> {

    private DrawerLayout drawer;
    private ListView drawerList, sites_list;
    private String[] menu_options;
    private ActionBarDrawerToggle mDrawerToggle;
    private SimpleCursorAdapter site_adapter;
    private Calendar calendar;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main);
        getActionBar().setTitle("Select Site");
        calendar = Calendar.getInstance();
        drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        drawerList = (ListView) findViewById(R.id.left_drawer);
        menu_options = getResources().getStringArray(R.array.menu_options);
        drawerList.setAdapter(new ArrayAdapter<String>(this, R.layout.drawer_list_item, menu_options));
        drawerList.setOnItemClickListener(new DrawerItemClickListener());
        getActionBar().setDisplayHomeAsUpEnabled(true);
        getActionBar().setHomeButtonEnabled(true);
        mDrawerToggle = new ActionBarDrawerToggle(
                this,                  /* host Activity */
                drawer,         /* DrawerLayout object */
                R.drawable.ic_drawer,  /* nav drawer image to replace 'Up' caret */
                R.string.drawer_open,  /* "open drawer" description for accessibility */
                R.string.drawer_close  /* "close drawer" description for accessibility */
        ) {
            public void onDrawerClosed(View view) {
                getActionBar().setTitle("Opah - Select Site");
                invalidateOptionsMenu(); // creates call to onPrepareOptionsMenu()
            }

            public void onDrawerOpened(View drawerView) {
                getActionBar().setTitle("Options");
                invalidateOptionsMenu(); // creates call to onPrepareOptionsMenu()
            }
        };
        drawer.setDrawerListener(mDrawerToggle);

        //Set up sites list
        sites_list = (ListView) findViewById(R.id.sites_list);
        site_adapter = new SimpleCursorAdapter(this, R.layout.list_site_row, null, SiteHelper.listview_columns, SiteHelper.listview_views, 0);
        menu_options = getResources().getStringArray(R.array.menu_options);
        sites_list.setOnItemClickListener(new SiteListItemClickListener());
        getLoaderManager().initLoader(0, null, this);
        sites_list.setAdapter(site_adapter);
    }

    @Override
    public void onResume() {
        super.onResume();
        getLoaderManager().restartLoader(0, null, this);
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


    //CURSOR LOADER METHODS
    @Override
    public Loader<Cursor> onCreateLoader(int id, Bundle args) {
        return SiteHelper.get_sites_for_listview(this);
    }

    @Override
    public void onLoadFinished(Loader<Cursor> loader, Cursor cursor) {
        site_adapter.swapCursor(cursor);
    }

    @Override
    public void onLoaderReset(Loader<Cursor> loader) {
        site_adapter.swapCursor(null);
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
            LinearLayout linearLayout = (LinearLayout) view;
            TextView code = (TextView) linearLayout.getChildAt(0);
            TextView description = (TextView) linearLayout.getChildAt(1);
            TextView island = (TextView) linearLayout.getChildAt(2);
            TextView time = (TextView) linearLayout.getChildAt(3);
            if (time.getText().toString().equalsIgnoreCase("day") && calendar.get(Calendar.HOUR_OF_DAY) >= 18){
                Utilities.raiseErrorMessage("It is past 6pm this site is for daytime only", OpahMain.this);
            }else if(time.getText().toString().equalsIgnoreCase("night")  && calendar.get(Calendar.HOUR_OF_DAY) < 18){
                Utilities.raiseErrorMessage("It is not 6pm this site is for night time only.", OpahMain.this);
            }
            else{
                Bundle bundle = new Bundle();
                bundle.putInt("id", (int) id);
                bundle.putString("code", code.getText().toString());
                bundle.putString("description", description.getText().toString());
                bundle.putString("island", island.getText().toString());
                bundle.putString("time", time.getText().toString());
                Intent intent = new Intent(OpahMain.this, SelectSurvey.class);
                intent.putExtras(bundle);
                startActivity(intent);
            }
        }
    }
}
