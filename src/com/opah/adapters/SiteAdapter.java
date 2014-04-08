package com.opah.adapters;

import android.content.Context;
import android.widget.ArrayAdapter;
import com.opah.data.classes.Site;

import java.util.List;

public class SiteAdapter extends ArrayAdapter<Site> {
    public SiteAdapter(Context context, int resource, List<Site> sites) {
        super(context, resource, sites);
    }
}
