package com.opah.utilities;

import android.app.AlertDialog;
import android.content.Context;
import android.os.Environment;
import android.util.Log;
import com.opah.activities.R;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;

/**
 * Created by brandon on 4/7/14.
 */
public class Utilities {

    public static void raiseErrorMessage(String message, Context context) {
        AlertDialog alert = new AlertDialog.Builder(context).create();
        alert.setMessage(message);
        alert.show();
    }

    public static boolean isExternalStorageWritable() {
        String state = Environment.getExternalStorageState();
        if (Environment.MEDIA_MOUNTED.equals(state)) {
            return true;
        }
        return false;
    }

    public static File getAlbumStorageDir(String albumName) {
        // Get the directory for the user's public pictures directory.
        File file = new File(Environment.getExternalStoragePublicDirectory(
                Environment.DIRECTORY_DOWNLOADS), albumName);
        if (!file.mkdirs()) {
            Log.e("LOG_TAG", "Directory not created");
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

        public static String islandToInt(String island, Context context){
            ArrayList<String> list = new ArrayList<String>(Arrays.asList(context.getResources().getStringArray(R.array.islands)));
            return Integer.toString((list.indexOf(island) + 1));
        }

        public static String weatherToInt(String weather, Context context){
            ArrayList<String> list = new ArrayList<String>(Arrays.asList(context.getResources().getStringArray(R.array.weather)));
            return Integer.toString((list.indexOf(weather) + 1));
        }

        public static String vehicleToInt(String vehicle, Context context){
            ArrayList<String> list = new ArrayList<String>(Arrays.asList(context.getResources().getStringArray(R.array.car_types)));
            return Integer.toString((list.indexOf(vehicle) + 1));
        }

        public static String seatbelt_get_code(String occupants, String belted){
            String code = "error";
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
    }
}


