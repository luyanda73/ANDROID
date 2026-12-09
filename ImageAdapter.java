package com.lk.gridview;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;

public class ImageAdapter extends BaseAdapter {

    Context cnt;

    public ImageAdapter(MainActivity mainActivity) {
        cnt = mainActivity;
    }

    @Override
    public int getCount() {
        return data.length;
    }

    @Override
    public Object getItem(int position) {
        return data[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        ImageView imageView = new ImageView(cnt);

        imageView.setImageResource(data[position]);

        imageView.setLayoutParams(
                new ViewGroup.LayoutParams(300, 200));

        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);

        return imageView;
    }

    private int[] data = {
            R.drawable.india,
            R.drawable.afghanistan,
            R.drawable.australia,
            R.drawable.fiji,
            R.drawable.canada,
            R.drawable.iceland,
            R.drawable.israel,
            R.drawable.japan
    };
}