package com.opah.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.opah.data.entities.Site;

import java.util.List;

@Dao
public interface SiteDao {
    @Query("SELECT * FROM site ORDER BY description ASC")
    LiveData<List<Site>> getAllSites();

    @Query("SELECT * FROM site WHERE _id = :id")
    LiveData<Site> getSiteById(int id);

    @Query("SELECT * FROM site WHERE island = :island ORDER BY description ASC")
    LiveData<List<Site>> getSitesByIsland(String island);

    @Query("SELECT * FROM site WHERE code = :code")
    LiveData<Site> getSiteByCode(int code);

    @Query("SELECT COUNT(*) FROM site")
    int getSiteCount();

    @Insert
    long insertSite(Site site);

    @Update
    void updateSite(Site site);

    @Delete
    void deleteSite(Site site);

    @Query("DELETE FROM site WHERE _id = :id")
    void deleteSiteById(int id);

    @Query("DELETE FROM site")
    void deleteAllSites();
}