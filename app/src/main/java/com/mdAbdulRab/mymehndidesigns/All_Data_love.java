package com.mdAbdulRab.mymehndidesigns;


import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;



import java.util.List;

public class All_Data_love extends AppCompatActivity {
    TextView textView;
    ListView listView;
    MyDatabaseHelper myDatabaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_all_data_love);

        textView = findViewById(R.id.textView);
        listView = findViewById(R.id.listView);

        // Initialize database helper
        myDatabaseHelper = new MyDatabaseHelper(this);

        // Retrieve loved images from the database
        List<Integer> lovedImages = myDatabaseHelper.getAllLovedImages();

        // Check if the list has data
        if (lovedImages.isEmpty()) {
            // No data available, show a message in the TextView
            textView.setText("No data available");
            textView.setVisibility(View.VISIBLE);
        } else {
            // Data is available, hide the TextView and show the ListView
            textView.setVisibility(View.GONE);
        }

        // Set the adapter with the loved images
        OneHandImageListAdapter adapter = new OneHandImageListAdapter(this, lovedImages);
        listView.setAdapter(adapter);
    }

    //......................................................................................//
    public class OneHandImageListAdapter extends BaseAdapter {

        private Context context;
        private List<Integer> imageResources;

        public OneHandImageListAdapter(Context context, List<Integer> imageResources) {
            this.context = context;
            this.imageResources = imageResources;
        }

        @Override
        public int getCount() {
            return imageResources.size();
        }

        @Override
        public Object getItem(int position) {
            return imageResources.get(position);
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(context).inflate(R.layout.imagecardview, parent, false);
            }

            ImageView itemImage = convertView.findViewById(R.id.ItemImage);
            ImageView itemLove = convertView.findViewById(R.id.ItemLove);
            itemLove.setImageResource(R.drawable.rlove);

            // Set the image resource
            itemImage.setImageResource(imageResources.get(position));

            // Set click listener for the image
            itemImage.setOnClickListener(v -> {

                Intent intent = new Intent(context, DisplayShow.class);
                intent.putExtra("imageRes", imageResources.get(position));
                context.startActivity(intent);

            });
            itemLove.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // Delete the item from the database
                    myDatabaseHelper.deleteLovedImage(imageResources.get(position));

                    // Remove the item from the list and notify the adapter
                    imageResources.remove(position);
                    notifyDataSetChanged();
                    Toast.makeText(context, "Image Delete !", Toast.LENGTH_SHORT).show();

                }
            });

            return convertView;
        }
    }
}

