package com.opah.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.opah.data.entities.Weather;

import java.util.List;

@Dao
public interface WeatherDao {
    @Query("SELECT * FROM weather ORDER BY title ASC")
    LiveData<List<Weather>> getAllWeather();

    @Query("SELECT * FROM weather WHERE _id = :id")
    LiveData<Weather> getWeatherById(int id);

    @Query("SELECT * FROM weather WHERE title = :title")
    LiveData<Weather> getWeatherByTitle(String title);

    @Insert
    long insertWeather(Weather weather);

    @Update
    void updateWeather(Weather weather);

    @Delete
    void deleteWeather(Weather weather);

    @Query("DELETE FROM weather WHERE _id = :id")
    void deleteWeatherById(int id);

    @Query("DELETE FROM weather")
    void deleteAllWeather();
}