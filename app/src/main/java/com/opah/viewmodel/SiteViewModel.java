package com.opah.viewmodel;

import android.app.Application;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.opah.data.entities.Site;
import com.opah.data.repository.SiteRepository;

import java.util.List;

public class SiteViewModel extends AndroidViewModel {
    private SiteRepository repository;
    private final LiveData<List<Site>> allSites;

    public SiteViewModel(Application application) {
        super(application);
        repository = new SiteRepository(application);
        allSites = repository.getAllSites();
    }

    public LiveData<List<Site>> getAllSites() {
        return allSites;
    }

    public LiveData<Site> getSiteById(int id) {
        return repository.getSiteById(id);
    }

    public LiveData<List<Site>> getSitesByIsland(String island) {
        return repository.getSitesByIsland(island);
    }

    public LiveData<Site> getSiteByCode(int code) {
        return repository.getSiteByCode(code);
    }

    public void insert(Site site) {
        repository.insert(site);
    }

    public void update(Site site) {
        repository.update(site);
    }

    public void delete(Site site) {
        repository.delete(site);
    }

    public void deleteById(int id) {
        repository.deleteById(id);
    }

    public void deleteAll() {
        repository.deleteAll();
    }
}