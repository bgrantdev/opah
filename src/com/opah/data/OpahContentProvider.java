package com.opah.data;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.SQLException;
import android.net.Uri;
import com.opah.data.OpahDatabase;


public class OpahContentProvider extends ContentProvider {

    //AUTHORITY VARIABLES
    private OpahDatabase database;
    private static final String AUTHORITY = "com.opah.data.OpahContentProvider";
    private static final String CONTENT_PROVIDER = "content://com.opah.data.OpahContentProvider";
    private static final Uri CONTENT_PROVIDER_URI = Uri.parse(CONTENT_PROVIDER);

    //TABLE CODES
    private static final int SITE_TABLE_CODE = 110;
    private static final int WEATHER_TABLE_CODE = 120;


    //TABLE URI's
    public static final Uri SITE_URI = Uri.parse(CONTENT_PROVIDER + "/" + OpahDatabase.SITES_TABLE_NAME);
    public static final Uri WEATHER_URI = Uri.parse(CONTENT_PROVIDER + "/" + OpahDatabase.WEATHER_TABLE_NAME);

    private static final UriMatcher atUriMatcher = new UriMatcher(UriMatcher.NO_MATCH);
    static {
        atUriMatcher.addURI(AUTHORITY, OpahDatabase.SITES_TABLE_NAME, SITE_TABLE_CODE);
        atUriMatcher.addURI(AUTHORITY, OpahDatabase.WEATHER_TABLE_NAME, WEATHER_TABLE_CODE);
    }


    @Override
    public boolean onCreate() {
        database = new OpahDatabase(getContext());
        return false;
    }

    @Override
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        Cursor cursor;
        String table = this.getType(uri);
        cursor = database.getReadableDatabase().query(table, projection, selection, selectionArgs, sortOrder, null, null);
        return cursor;
    }

    @Override
    public String getType(Uri uri) {
        String table;
        int uriType  = atUriMatcher.match(uri);

        switch(uriType){
            case SITE_TABLE_CODE:
                table = OpahDatabase.SITES_TABLE_NAME;
                break;
            case WEATHER_TABLE_CODE:
                table = OpahDatabase.WEATHER_TABLE_NAME;
                break;
            default:
                throw new IllegalArgumentException("Unknown URI" + Integer.toString(uriType));
        }
        return table;
    }

    @Override
    public Uri insert(Uri uri, ContentValues values) {
        String table = this.getType(uri);
        long newID = database.getWritableDatabase().insertOrThrow(table, null, values);

        if (newID > 0){
            getContext().getContentResolver().notifyChange(uri, null);
        }
        else{
            throw new SQLException("Failed to insert Row");
        }
        return null;
    }

    @Override
    public int delete(Uri uri, String s, String[] strings) {
        return 0;
    }

    @Override
    public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        String table = this.getType(uri);
        return database.getWritableDatabase().update(table, values, selection, selectionArgs);
    }
}