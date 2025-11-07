package com.opah.data.repository;

import android.app.Application;
import android.content.pm.ApplicationInfo;

import androidx.lifecycle.LiveData;

import com.opah.data.OpahRoomDatabase;
import com.opah.data.dao.SiteDao;
import com.opah.data.entities.Site;

import java.util.List;

public class SiteRepository {
    private SiteDao siteDao;
    private LiveData<List<Site>> allSites;
    private Application application;

    public SiteRepository(Application application) {
        this.application = application;
        OpahRoomDatabase db = OpahRoomDatabase.getDatabase(application);
        siteDao = db.siteDao();
        allSites = siteDao.getAllSites();
    }

    // Room executes all queries on a separate thread.
    // Observed LiveData will notify the observer when the data has changed.
    public LiveData<List<Site>> getAllSites() {
        return allSites;
    }

    public LiveData<Site> getSiteById(int id) {
        return siteDao.getSiteById(id);
    }

    public LiveData<List<Site>> getSitesByIsland(String island) {
        return siteDao.getSitesByIsland(island);
    }

    public LiveData<Site> getSiteByCode(int code) {
        return siteDao.getSiteByCode(code);
    }

    // You must call this on a non-UI thread or your app will throw an exception. Room ensures
    // that you're not doing any long running operations on the main thread, blocking the UI.
    public void insert(Site site) {
        OpahRoomDatabase.databaseWriteExecutor.execute(() -> {
            siteDao.insertSite(site);
        });
    }

    public void update(Site site) {
        OpahRoomDatabase.databaseWriteExecutor.execute(() -> {
            siteDao.updateSite(site);
        });
    }

    public void delete(Site site) {
        OpahRoomDatabase.databaseWriteExecutor.execute(() -> {
            siteDao.deleteSite(site);
        });
    }

    public void deleteById(int id) {
        OpahRoomDatabase.databaseWriteExecutor.execute(() -> {
            siteDao.deleteSiteById(id);
        });
    }

    public void deleteAll() {
        OpahRoomDatabase.databaseWriteExecutor.execute(() -> {
            siteDao.deleteAllSites();
        });
    }

    public void initializeWithSampleData() {
        // Only initialize sample data in debug builds (not in release)
        // Check if the app is debuggable
        boolean isDebuggable = (0 != (application.getApplicationInfo().flags & ApplicationInfo.FLAG_DEBUGGABLE));
        if (!isDebuggable) {
            return;
        }

        OpahRoomDatabase.databaseWriteExecutor.execute(() -> {
            // Only add sample sites if database is empty
            int siteCount = siteDao.getSiteCount();
            if (siteCount == 0) {
                siteDao.insertSite(new Site(101, "Honolulu Harbor", "Oahu", "day"));
                siteDao.insertSite(new Site(102, "Keehi Lagoon", "Oahu", "day"));
                siteDao.insertSite(new Site(201, "Hilo Bay", "Hawaii", "night"));
                siteDao.insertSite(new Site(202, "Kona Coast", "Hawaii", "day"));
                siteDao.insertSite(new Site(301, "Lahaina", "Maui", "day"));
                siteDao.insertSite(new Site(302, "Kahului Harbor", "Maui", "night"));
            }
        });
    }
}