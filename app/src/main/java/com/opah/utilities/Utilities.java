package com.opah.utilities;

import android.app.AlertDialog;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Environment;
import android.util.Log;
import android.widget.RadioButton;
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
            Log.w("Utilities", "External storage not mounted. State: " + state);
            return false;
        }

        // For app-specific external storage (Android 10+), no permissions needed
        // For older versions, check WRITE_EXTERNAL_STORAGE permission
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.Q) {
            // Android 10+ (API 29+) - app-specific external storage doesn't need permissions
            Log.d("Utilities", "Android 10+ detected - app-specific storage available without permissions");
            return true;
        } else if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.M) {
            // Android 6-9 (API 23-28) - check WRITE_EXTERNAL_STORAGE permission
            int writePermission = ContextCompat.checkSelfPermission(context,
                android.Manifest.permission.WRITE_EXTERNAL_STORAGE);
            if (writePermission != PackageManager.PERMISSION_GRANTED) {
                Log.w("Utilities", "WRITE_EXTERNAL_STORAGE permission not granted");
                return false;
            }
        }

        Log.d("Utilities", "External storage is writable");
        return true;
    }

    @Deprecated
    public static File getAlbumStorageDir(String albumName) {
        // This method is deprecated. Use getAlbumStorageDir(Context, String) instead
        // for proper scoped storage compliance
        Log.w("Utilities", "Using deprecated getAlbumStorageDir method. Please use the Context version.");
        return new File(Environment.getExternalStorageDirectory(), "Documents/" + albumName);
    }
    
    public static File getAlbumStorageDir(Context context, String albumName) {
        Log.d("Utilities", "getAlbumStorageDir called with albumName: " + albumName);

        File file;

        // Always use app-specific external files directory for scoped storage compliance
        // This works on all Android versions and doesn't require special permissions
        File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS);
        Log.d("Utilities", "External files dir: " + (externalFilesDir != null ? externalFilesDir.getAbsolutePath() : "null"));

        file = new File(externalFilesDir, albumName);
        Log.d("Utilities", "Target directory: " + file.getAbsolutePath());

        // Check if external storage is available
        boolean isWritable = isExternalStorageWritable(context);
        Log.d("Utilities", "Storage writable check: " + isWritable);

        if (!isWritable) {
            Log.w("Utilities", "External storage not writable, using internal storage");
            // Fallback to internal app files directory
            file = new File(context.getFilesDir(), albumName);
            Log.d("Utilities", "Fallback to internal storage: " + file.getAbsolutePath());
        }

        // Create directory if it doesn't exist
        Log.d("Utilities", "Directory exists: " + file.exists());
        if (!file.exists()) {
            Log.d("Utilities", "Creating directory...");
            boolean created = file.mkdirs();
            Log.d("Utilities", "Directory creation result: " + created);

            if (!created) {
                Log.e("Utilities", "Directory not created: " + file.getAbsolutePath());
                // Final fallback to internal storage
                file = new File(context.getFilesDir(), albumName);
                Log.d("Utilities", "Final fallback directory: " + file.getAbsolutePath());
                if (!file.exists() && !file.mkdirs()) {
                    Log.e("Utilities", "Failed to create fallback directory: " + file.getAbsolutePath());
                } else {
                    Log.d("Utilities", "Fallback directory created successfully");
                }
            }
        }

        // Test write access
        Log.d("Utilities", "Testing write access...");
        Log.d("Utilities", "Directory canWrite: " + file.canWrite());
        Log.d("Utilities", "Directory isDirectory: " + file.isDirectory());

        Log.d("Utilities", "Final storage directory: " + file.getAbsolutePath());
        return file;
    }



    public static class Drawer{

        public static void doSomething(){

        }

    }

    public static class CSV {

        public static final String commonCaseCode = "1";
        public static final String unsureCode = "9";

        public static final String [] seatbeltCsvColumns = {
                "CASE", "SITE", "WEEK", "TIME", "WEATHER", "ISLAND", "VEH", "CELL", "CODE"
        };
        public static final String [] seatbeltNightCsvColumns = {
                "CASE", "SITE", "WEEK", "TIME", "WEATHER", "ISLAND", "VEH", "CELL", "DRVGDR", "PASSGDR", "CODE"
        };

        public static final String [] childseatCsvColumns = {
                "CASE", "SITE", "WEEK", "TIME", "WEATHER", "ISLAND", "DRIVER", "KID", "LOC", "CODE", "POS"
        };

        public static final String [] truckbedCsvColumns = {
                "CASE", "SITE", "ISLAND", "WEEK", "TIME", "WEATHER", "PASSENGER", "DRIVER", "PASSENGER_BELTED", "TRUCKBED", "CHILDREN"
        };

        public static final String [] helmetCsvColumns = {
                "CASE", "SITE", "WEEK", "TIME", "WEATHER", "ISLAND", "VEHICLE", "DRIVER_HELMET", "PASSENGER", "PASSENGER_HELMET"
        };

        public static final String [] backseatCsvColumns = {
                "CASE", "SITE", "ISLAND","WEEK", "TIME", "WEATHER", "VEHICLE", "A", "B", "C", "D", "E", "F"
        };


        public static String islandToInt(String island, Context context){
            ArrayList<String> list = new ArrayList<String>(Arrays.asList(context.getResources().getStringArray(R.array.islands)));
            return Integer.toString((list.indexOf(island) + 1));
        }

        public static String weatherToInt(String weather, Context context){
            ArrayList<String> list = new ArrayList<String>(Arrays.asList(context.getResources().getStringArray(R.array.weather)));
            //Don't need to add a plus one here because of the empty choice in the index
            return Integer.toString((list.indexOf(weather)));
        }

        public static String vehicleToInt(String vehicle, Context context){
            ArrayList<String> list = new ArrayList<String>(Arrays.asList(context.getResources().getStringArray(R.array.car_types)));
            return Integer.toString((list.indexOf(vehicle) + 1));
        }

        public static String kidToInt(String kid,Context context) {
            ArrayList<String> list = new ArrayList<String>(Arrays.asList(context.getResources().getStringArray(R.array.childseat_options)));
            return Integer.toString((list.indexOf(kid) + 1));
        }

        public static String cellToInt(Boolean checked, Context context){
            if (checked){
                return "9";
            }
            else {
                return "1";
            }
        }

        public static String weekdayToInt(int weekday){
            String weekdayCode = "weekday_error";
            switch (weekday){
                case 1:
                    weekdayCode = "2";
                    break;
                case 2:
                    weekdayCode = "1";
                    break;
                case 3:
                    weekdayCode = "1";
                    break;
                case 4:
                    weekdayCode = "1";
                    break;
                case 5:
                    weekdayCode = "1";
                    break;
                case 6:
                    weekdayCode = "1";
                    break;
                case 7:
                    weekdayCode = "2";
                    break;
            }
            return weekdayCode;
        }

        public static String daytimeToInt(int hour){
            String timeCode = "error time";
            if (hour < 11){
                timeCode = "1";
            }
            else if(hour >= 11 && hour < 15){
                timeCode = "2";
            }
            else if (hour >= 15) {
                timeCode = "3" ;
            }
            return timeCode;
        }

        public static String seatbeltGetCode(String occupants, String belted){
            String code = "error_code";
            if (occupants.equalsIgnoreCase("one") && belted.equalsIgnoreCase("driver")){
                return "1";
            }
            else if (occupants.equalsIgnoreCase("one") && belted.equalsIgnoreCase("not")){
                return "2";
            }
            else if (occupants.equalsIgnoreCase("two") && belted.equalsIgnoreCase("both")){
                return "3";
            }
            else if (occupants.equalsIgnoreCase("two") && belted.equalsIgnoreCase("not")){
                return "4";
            }
            else if (occupants.equalsIgnoreCase("two") && belted.equalsIgnoreCase("driver")){
                return "5";
            }
            else if (occupants.equalsIgnoreCase("two") && belted.equalsIgnoreCase("passenger")){
                return "6";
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

        public static String childseatCodeToInt(String seat) {
            String code;
            if (seat.equalsIgnoreCase("Unrestrained")){
                code = "1";
            } else if (seat.equalsIgnoreCase("Restrained")) {
                code ="2";
            } else if (seat.equalsIgnoreCase("On Lap")) {
                code = "3";
            } else if (seat.equalsIgnoreCase("Seat Belted")) {
                code = "4";
            }
            else {
                code = "5";
            }
            return code;
        }

        public static String backseatGetCode(RadioButton radioButton) {
            if (radioButton == null) {
                return "9";
            }

            String text = radioButton.getText().toString();
            if (text.length() < 2) {
                return "9";
            }

            char secondChar = text.charAt(1);
            if (secondChar == 'B' || secondChar == 'b') {
                return "1";
            } else if (secondChar == 'U' || secondChar == 'u') {
                return "2";
            } else if (secondChar == '?') {
                return "8";
            }

            return "9";
        }

        public static String helmetVehicleToInt(String vehicle) {
            if (vehicle.equalsIgnoreCase("Bike")) {
                return "1";
            } else if (vehicle.equalsIgnoreCase("Motorcycle")) {
                return "2";
            } else {
                return "3";
            }
        }

        public static String getDriverHelmetCode(String helmet) {
            if (helmet.equalsIgnoreCase("Driver") || helmet.equalsIgnoreCase("Both")) {
                return "1";
            } else {
                return "0";
            }
        }

        public static String getPassengerHelmetPresenceCode(String passengers) {
            if (passengers.equalsIgnoreCase("One")) {
                return "0";
            } else if (passengers.equalsIgnoreCase("Two")) {
                return "1";
            } else {
                return "0";
            }
        }

        public static String getPassengerHelmetCode(String helmet) {
            if (helmet.equalsIgnoreCase("Driver") || helmet.equalsIgnoreCase("Not")) {
                return "0";
            } else if (helmet.equalsIgnoreCase("Passenger") || helmet.equalsIgnoreCase("Both")) {
                return "1";
            } else {
                return "0";
            }
        }
    }

    public static class CSVWriter {
        private PrintWriter writer;

        public CSVWriter(FileWriter fileWriter) throws IOException {
            this.writer = new PrintWriter(fileWriter);
            Log.d("CSVWriter", "CSVWriter initialized successfully");
        }

        public void writeNext(String[] values) {
            Log.d("CSVWriter", "writeNext called with values: " + java.util.Arrays.toString(values));
            if (values == null || values.length == 0) {
                Log.d("CSVWriter", "Writing empty line");
                writer.println();
                writer.flush(); // Ensure data is written immediately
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
            Log.d("CSVWriter", "Writing line: " + line.toString());
            writer.println(line.toString());
            writer.flush(); // Ensure data is written immediately
            Log.d("CSVWriter", "Line written and flushed");
        }

        public void close() {
            if (writer != null) {
                writer.close();
            }
        }
    }
}


