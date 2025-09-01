package com.opah.data.entities;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "site")
public class Site {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "_id")
    public int id;

    @ColumnInfo(name = "code")
    public int code;

    @ColumnInfo(name = "description")
    public String description;

    @ColumnInfo(name = "island")
    public String island;

    @ColumnInfo(name = "time")
    public String time;

    // Default constructor required by Room
    public Site() {
    }

    // Constructor for creating new sites
    @Ignore
    public Site(int code, String description, String island, String time) {
        this.code = code;
        this.description = description;
        this.island = island;
        this.time = time;
    }
}