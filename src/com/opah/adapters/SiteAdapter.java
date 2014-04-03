package com.opah.adapters;

import android.content.Context;
import android.widget.ArrayAdapter;
import com.opah.data.classes.Site;

import java.util.List;

/**
 * Created by brandon on 4/2/14.
 */
public class SiteAdapter extends ArrayAdapter<Site> {
    public SiteAdapter(Context context, int resource, List<Site> sites) {
        super(context, resource, sites);
    }
}
