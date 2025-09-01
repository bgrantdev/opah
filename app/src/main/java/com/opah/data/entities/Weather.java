package com.opah.data.entities;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "weather")
public class Weather {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "_id")
    public int id;

    @ColumnInfo(name = "title")
    public String title;

    // Default constructor required by Room
    public Weather() {
    }

    // Constructor for creating new weather entries
    @Ignore
    public Weather(String title) {
        this.title = title;
    }
}