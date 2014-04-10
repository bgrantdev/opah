package com.opah.data;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;


public class OpahDatabase extends SQLiteOpenHelper {

    //DATABASE INFORMATION
    private static final String DATABASE_NAME = "opah.db";
    private static final int DATABASE_VERSION = 1;

    //TABLE NAMES
    public static final String SITES_TABLE_NAME = "site";

    //SITES COLUMN NAMES
    public static final String COLUMN_SITE_ID = "_id";
    public static final String COLUMN_SITE_CODE = "code";
    public static final String COLUMN_SITE_DESCRIPTION = "description";
    public static final String COLUMN_SITE_ISLAND = "island";
    public static final String COLUMN_SITE_TIME = "time";

    //CREATE TABLE STRINGS
    private static final String CREATE_TABLE_SITES =
            "create table site (" +
                    "_id integer primary key autoincrement, " +
                    "code integer not null, " +
                    "description text not null," +
                    "island text not null" +
                    "time text not null" +
                    ");";



    public OpahDatabase(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_SITES);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Log.w(OpahDatabase.class.getName(),
                "Upgrading database from version " + oldVersion + " to "
                        + newVersion + ", which will destroy all old data");
        db.execSQL("DROP TABLE IF EXISTS " + SITES_TABLE_NAME);
        onCreate(db);
    }
}
