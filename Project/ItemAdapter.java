package com.example.mobileproject;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class ItemAdapter extends BaseAdapter {

    LayoutInflater mInflater;
    ArrayList<MainActivity.Item> items;


    public ItemAdapter(Context c, ArrayList<MainActivity.Item> items){
        this.items = items;
        mInflater = (LayoutInflater) c.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
    }

    @Override
    public int getCount() { return items.size(); }

    @Override
    public Object getItem(int position) { return items.get(position); }

    @Override
    public long getItemId(int position) { return position; }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        View v = mInflater.inflate(R.layout.listitemview, null);

        TextView nameTextView = v.findViewById(R.id.nameTextView);
        TextView descriptionTextView = v.findViewById(R.id.textDescription);
        TextView ratingTextView = v.findViewById(R.id.ratingView);

        MainActivity.Item current = items.get(position);

        nameTextView.setText(current.name);
        descriptionTextView.setText(current.description);
        ratingTextView.setText("Rating: " + String.valueOf(current.rating) + "/5");

        return v;
    }
}
