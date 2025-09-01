package com.opah.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.opah.activities.R;
import com.opah.data.entities.Site;

import java.util.List;

public class SiteAdapter extends RecyclerView.Adapter<SiteAdapter.SiteViewHolder> {

    private List<Site> sites;
    private LayoutInflater inflater;
    private OnSiteClickListener clickListener;

    public interface OnSiteClickListener {
        void onSiteClick(Site site);
    }

    public SiteAdapter(Context context, OnSiteClickListener clickListener) {
        this.inflater = LayoutInflater.from(context);
        this.clickListener = clickListener;
    }

    @Override
    public SiteViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View itemView = inflater.inflate(R.layout.list_site_row, parent, false);
        return new SiteViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(SiteViewHolder holder, int position) {
        if (sites != null) {
            Site current = sites.get(position);
            holder.codeTextView.setText(String.valueOf(current.code));
            holder.descriptionTextView.setText(current.description);
            holder.islandTextView.setText(current.island);
            holder.timeTextView.setText(current.time);

            holder.itemView.setOnClickListener(v -> {
                if (clickListener != null) {
                    clickListener.onSiteClick(current);
                }
            });
        }
    }

    public void setSites(List<Site> sites) {
        this.sites = sites;
        notifyDataSetChanged();
    }

    @Override
    public int getItemCount() {
        if (sites != null) {
            return sites.size();
        } else {
            return 0;
        }
    }

    class SiteViewHolder extends RecyclerView.ViewHolder {
        private final TextView codeTextView;
        private final TextView descriptionTextView;
        private final TextView islandTextView;
        private final TextView timeTextView;

        private SiteViewHolder(View itemView) {
            super(itemView);
            codeTextView = itemView.findViewById(R.id.site_code);
            descriptionTextView = itemView.findViewById(R.id.site_description);
            islandTextView = itemView.findViewById(R.id.site_island);
            timeTextView = itemView.findViewById(R.id.site_time);
        }
    }
}