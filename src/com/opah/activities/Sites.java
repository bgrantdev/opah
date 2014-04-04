package com.opah.activities;

import android.app.Activity;
import android.app.ListActivity;
import android.app.LoaderManager;
import android.content.CursorLoader;
import android.content.Intent;
import android.content.Loader;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.SimpleCursorAdapter;
import com.opah.data.OpahContentProvider;
import com.opah.data.OpahDatabase;
import com.opah.data.helpers.SiteHelper;

/**
 * Created by brandon on 4/2/14.
 */
public class Sites extends ListActivity implements LoaderManager.LoaderCallbacks<Cursor> {

    private SimpleCursorAdapter site_adapter;
    public static final String [] listview_columns = {
            OpahDatabase.COLUMN_SITE_CODE,
            OpahDatabase.COLUMN_SITE_DESCRIPTION,
            OpahDatabase.COLUMN_SITE_ISLAND,
    };
    public static final int [] listview_views = {
            R.id.site_code,
            R.id.site_description,
            R.id.site_island
    };

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.sites);
        site_adapter = new SimpleCursorAdapter(this, R.layout.list_site_row, null, SiteHelper.listview_columns, SiteHelper.listview_views, 0);
        getLoaderManager().initLoader(0, null, this);
        setListAdapter(site_adapter);
    }

    @Override
    public Loader<Cursor> onCreateLoader(int i, Bundle bundle) {
//        return SiteHelper.get_sites_for_listview(this);
        CursorLoader sites = new CursorLoader(this, OpahContentProvider.SITE_URI, null, null, null, null);
        return sites;
    }

    @Override
    public void onLoadFinished(Loader<Cursor> cursorLoader, Cursor cursor) {
        site_adapter.swapCursor(cursor);
    }

    @Override
    public void onLoaderReset(Loader<Cursor> cursorLoader) {
        site_adapter.swapCursor(null);
    }


    public void launch_site_activity(View view) {
        Intent intent = new Intent(this, Site.class);
        startActivity(intent);
    }
}