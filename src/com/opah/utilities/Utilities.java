package com.opah.utilities;

import android.app.AlertDialog;
import android.content.Context;

/**
 * Created by brandon on 4/7/14.
 */
public class Utilities {

    public static void raiseErrorMessage(String message, Context context) {
        AlertDialog alert = new AlertDialog.Builder(context).create();
        alert.setMessage(message);
        alert.show();

    }

    public static class Drawer{

        public static void doSomething(){

        }

    }

    public static class CSV {
        public static int islandToInt(String island){

            return 0;
        }

        public static int weatherToInt(String weather){

            return 0;
        }

        public static int vehicleToInt(String vehicle){

            return 0;

        }
    }
}


