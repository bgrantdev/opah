package com.opah.activities;

import android.app.ListActivity;
import android.app.LoaderManager;
import android.content.CursorLoader;
import android.content.Intent;
import android.content.Loader;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import com.opah.data.OpahContentProvider;
import com.opah.data.OpahDatabase;
import com.opah.data.helpers.SiteHelper;
import com.opah.utilities.Utilities;

public class Sites extends ListActivity implements LoaderManager.LoaderCallbacks<Cursor> {

    private SimpleCursorAdapter site_adapter;

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.sites);
        getActionBar().setTitle("Add/Edit Site");
        site_adapter = new SimpleCursorAdapter(this, R.layout.list_site_row, null, SiteHelper.listview_columns, SiteHelper.listview_views, 0);
        getLoaderManager().initLoader(0, null, this);
        setListAdapter(site_adapter);
    }

    @Override
    public void onResume(){
        super.onResume();
        getLoaderManager().restartLoader(0 ,null, this);
    }

    @Override
    public void onListItemClick(ListView l, View view, int position, long id){
        super.onListItemClick(l, view, position, id);
        LinearLayout linearLayout = (LinearLayout)view;
        TextView code = (TextView)linearLayout.getChildAt(0);
        TextView description = (TextView)linearLayout.getChildAt(1);
        TextView island = (TextView)linearLayout.getChildAt(2);
        TextView time = (TextView)linearLayout.getChildAt(3);
        Bundle bundle = new Bundle();
        bundle.putInt("id",(int)id);
        bundle.putString("code", code.getText().toString());
        bundle.putString("description", description.getText().toString());
        bundle.putString("island", island.getText().toString());
        bundle.putString("time", time.getText().toString());
        Intent intent = new Intent(this, Site.class);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    @Override
    public Loader<Cursor> onCreateLoader(int i, Bundle bundle) {
        return SiteHelper.get_sites_for_listview(this);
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