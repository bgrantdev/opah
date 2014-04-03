package com.opah.data.helpers;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import com.opah.data.OpahContentProvider;
import com.opah.data.classes.Site;

import java.util.ArrayList;

public class SiteHelper {

    private static final Uri site_uri = OpahContentProvider.SITE_URI;

    public static ArrayList<Site> get_sites(ContentResolver resolver){
        ArrayList<Site> sites = new ArrayList<Site>();
        return sites;
    }


}
