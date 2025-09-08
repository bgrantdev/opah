package com.opah.utilities;

import android.app.AlertDialog;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Environment;
import android.util.Log;
import androidx.core.content.ContextCompat;
import com.opah.activities.R;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;

/**
 * Created by brandon on 4/7/14.
 */
public class Utilities {

    public static void raiseErrorMessage(String message, Context context) {
        AlertDialog alert = new AlertDialog.Builder(context).create();
        alert.setMessage(message);
        alert.show();
    }

    public static boolean isExternalStorageWritable(Context context) {
        // Check if external storage is mounted
        String state = Environment.getExternalStorageState();
        if (!Environment.MEDIA_MOUNTED.equals(state)) {
            return false;
        }
        
        // Check for write permission on Android 6.0+ (API 23+)
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.M) {
            int writePermission = ContextCompat.checkSelfPermission(context, 
                android.Manifest.permission.WRITE_EXTERNAL_STORAGE);
            if (writePermission != PackageManager.PERMISSION_GRANTED) {
                return false;
            }
        }
        
        return true;
    }

    public static File getAlbumStorageDir(String albumName) {
        File file;
        
        // Try to use external storage public directory first
        if (Environment.getExternalStorageState().equals(Environment.MEDIA_MOUNTED)) {
            file = new File(Environment.getExternalStoragePublicDirectory(
                    Environment.DIRECTORY_DOWNLOADS), albumName);
        } else {
            // Fallback to external files directory (app-specific)
            // Note: This requires Context, but we'll handle that in a separate method
            Log.w("Utilities", "External storage not available, using fallback directory");
            file = new File(Environment.getExternalStorageDirectory(), "Download/" + albumName);
        }
        
        if (!file.exists() && !file.mkdirs()) {
            Log.e("Utilities", "Directory not created: " + file.getAbsolutePath());
        }
        return file;
    }
    
    public static File getAlbumStorageDir(Context context, String albumName) {
        File file;
        
        // For Android 10+ with scoped storage, use app-specific external files directory
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.Q) {
            file = new File(context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), albumName);
        } else {
            // Use public external storage for older Android versions
            file = new File(Environment.getExternalStoragePublicDirectory(
                    Environment.DIRECTORY_DOWNLOADS), albumName);
        }
        
        if (!file.exists() && !file.mkdirs()) {
            Log.e("Utilities", "Directory not created: " + file.getAbsolutePath());
        }
        return file;
    }



    public static class Drawer{

        public static void doSomething(){

        }

    }

    public static class CSV {

        public static final String common_case_code = "1";
        public static final String unsure_code = "9";

        public static final String [] seatbelt_csv_columns = {
                "CASE", "SITE", "WEEK", "TIME", "WEATHER", "ISLAND", "VEH", "CELL", "CODE"
        };
        public static final String [] seatbelt_night_csv_columns = {
                "CASE", "SITE", "WEEK", "TIME", "WEATHER", "ISLAND", "VEH", "CELL", "DRVGDR", "PASSGDR", "CODE"
        };

        public static final String [] childseat_csv_columns = {
                "CASE", "SITE", "WEEK", "TIME", "WEATHER", "ISLAND", "DRIVER", "KID", "LOC", "CODE", "POS"
        };


        public static String islandToInt(String island, Context context){
            ArrayList<String> list = new ArrayList<String>(Arrays.asList(context.getResources().getStringArray(R.array.islands)));
            return Integer.toString((list.indexOf(island) + 1)) + " i";
        }

        public static String weatherToInt(String weather, Context context){
            ArrayList<String> list = new ArrayList<String>(Arrays.asList(context.getResources().getStringArray(R.array.weather)));
            return Integer.toString((list.indexOf(weather) + 1)) + " weat";
        }

        public static String vehicleToInt(String vehicle, Context context){
            ArrayList<String> list = new ArrayList<String>(Arrays.asList(context.getResources().getStringArray(R.array.car_types)));
            return Integer.toString((list.indexOf(vehicle) + 1)) + " veh";
        }

        public static String kidToInt(String kid,Context context) {
            ArrayList<String> list = new ArrayList<String>(Arrays.asList(context.getResources().getStringArray(R.array.childseat_options)));
            return Integer.toString((list.indexOf(kid) + 1)) + " kid";
        }

        public static String cellToInt(Boolean checked, Context context){
            if (checked){
                return "9 cell";
            }
            else {
                return "1 cell";
            }
        }

        public static String weekdayToInt(int weekday){
            String weekdayCode = "weekday_error";
            switch (weekday){
                case 1:
                    weekdayCode = "2w";
                    break;
                case 2:
                    weekdayCode = "1w";
                    break;
                case 3:
                    weekdayCode = "1w";
                    break;
                case 4:
                    weekdayCode = "1w";
                    break;
                case 5:
                    weekdayCode = "1w";
                    break;
                case 6:
                    weekdayCode = "1w";
                    break;
                case 7:
                    weekdayCode = "2w";
                    break;
            }
            return weekdayCode;
        }

        public static String daytimeToInt(int hour){
            String timeCode = "error time";
            if (hour < 11){
                timeCode = "1 time";
            }
            else if(hour >= 11 && hour < 15){
                timeCode = "2 time";
            }
            else if (hour >= 15) {
                timeCode = "3 time" ;
            }
            return timeCode;
        }

        public static String seatbelt_get_code(String occupants, String belted){
            String code = "error_code";
            if (occupants.equalsIgnoreCase("one") && belted.equalsIgnoreCase("driver")){
                return "1 code";
            }
            else if (occupants.equalsIgnoreCase("one") && belted.equalsIgnoreCase("not")){
                return "2 code";
            }
            else if (occupants.equalsIgnoreCase("two") && belted.equalsIgnoreCase("both")){
                return "3 code";
            }
            else if (occupants.equalsIgnoreCase("two") && belted.equalsIgnoreCase("not")){
                return "4 code";
            }
            else if (occupants.equalsIgnoreCase("two") && belted.equalsIgnoreCase("driver")){
                return "5 code";
            }
            else if (occupants.equalsIgnoreCase("two") && belted.equalsIgnoreCase("passenger")){
                return "6 code";
            }
            else{
                return code;
            }
        }

        public static String genderToInt(String gender) {
            String code;
            if (gender.equalsIgnoreCase("Male")){
                code = "4";
            }else{
                code = "6";
            }
            return code;
        }

        public static String positionToInt(String position){
            String code;
            if (position.equalsIgnoreCase("Front")){
                code = "1";
            } else {
                code = "2";
            }
            return code;
        }

        public static String locationToInt(String location){
            String code;
            if (location.equalsIgnoreCase("Forward")){
                code = "1";
            } else if (location.equalsIgnoreCase("Rear")){
                code = "2";
            } else {
                code = "3";
            }
            return code;
        }


        public static String childToInt(String child) {
            String code;
            if (child.equalsIgnoreCase("Infant")){
                code = "1";
            } else if (child.equalsIgnoreCase("Toddler")){
                code = "2";
            } else {
                code = "3";
            }
            return code;
        }
    }

    public static class CSVWriter {
        private PrintWriter writer;

        public CSVWriter(FileWriter fileWriter) throws IOException {
            this.writer = new PrintWriter(fileWriter);
        }

        public void writeNext(String[] values) {
            if (values == null || values.length == 0) {
                writer.println();
                return;
            }

            StringBuilder line = new StringBuilder();
            for (int i = 0; i < values.length; i++) {
                String value = values[i];
                if (value == null) {
                    value = "";
                }

                if (value.contains(",") || value.contains("\"") || value.contains("\n") || value.contains("\r")) {
                    value = "\"" + value.replace("\"", "\"\"") + "\"";
                }

                line.append(value);
                if (i < values.length - 1) {
                    line.append(",");
                }
            }
            writer.println(line.toString());
        }

        public void close() {
            if (writer != null) {
                writer.close();
            }
        }
    }
}


