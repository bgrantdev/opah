package com.opah.data.helpers;

import android.content.ContentResolver;
import android.content.Context;
import android.content.CursorLoader;
import android.content.Loader;
import android.database.Cursor;
import android.net.Uri;
import com.opah.activities.R;
import com.opah.data.OpahContentProvider;
import com.opah.data.OpahDatabase;

import java.util.ArrayList;

public class SiteHelper {

    public static final String [] listview_columns = {
            OpahDatabase.COLUMN_SITE_CODE,
            OpahDatabase.COLUMN_SITE_DESCRIPTION,
            OpahDatabase.COLUMN_SITE_ISLAND,
            OpahDatabase.COLUMN_SITE_TIME,
    };
    public static final int [] listview_views = {
            R.id.site_code,
            R.id.site_description,
            R.id.site_island,
            R.id.site_time,
    };


    private static final Uri site_uri = OpahContentProvider.SITE_URI;

    public static Loader<Cursor> get_sites_for_listview(Context context){
        CursorLoader sites = new CursorLoader(context, site_uri, null, null, null, null);
        return sites;
    }
}
