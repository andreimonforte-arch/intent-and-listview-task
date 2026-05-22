package com.example.androidhistoryapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;

public class VersionAdapter extends ArrayAdapter<AndroidVersion> {
    private Context mContext;
    private int mResource;

    public VersionAdapter(Context context, int resource, ArrayList<AndroidVersion> objects) {
        super(context, resource, objects);
        this.mContext = context;
        this.mResource = resource;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(mContext).inflate(mResource, parent, false);
        }

        AndroidVersion version = getItem(position);

        ImageView img = convertView.findViewById(R.id.itemImage);
        TextView title = convertView.findViewById(R.id.itemTitle);
        TextView subtitle = convertView.findViewById(R.id.itemSubtitle);

        if (version != null) {
            img.setImageResource(version.getImageResourceId());
            title.setText(version.getName());
            subtitle.setText(version.getShortDesc());
        }

        return convertView;
    }
}