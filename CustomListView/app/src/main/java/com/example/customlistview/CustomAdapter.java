package com.example.customlistview;

import android.content.Context;
import android.widget.ArrayAdapter;

public class CustomAdapter extends ArrayAdapter<String> {
    Context context;
    String[] items;
    int[] images;

    public CustomAdapter(Context context,String[] items, int[] images){
    super (context,R.layout.newItem,items);
    this.context = context;
    this. items = items;
    this.images = images;
    }
    @Override
    public View

}
