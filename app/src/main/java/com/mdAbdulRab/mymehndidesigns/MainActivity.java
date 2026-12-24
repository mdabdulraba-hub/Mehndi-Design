package com.mdAbdulRab.mymehndidesigns;


import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.gms.tasks.Task;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.navigation.NavigationView;
import com.google.android.play.core.review.ReviewInfo;
import com.google.android.play.core.review.ReviewManager;
import com.google.android.play.core.review.ReviewManagerFactory;

public class MainActivity extends AppCompatActivity {
    ImageView Color,OneHand,TowHand,Funger,Lag,Full,Baby,Bodey,SumPul,WordMehndi;
    DrawerLayout drawerLayout;
    MaterialToolbar materialToolbar;
    NavigationView navigationView;

    ReviewManager reviewManager;
    ReviewInfo reviewInfo;
    private static final String BASE_URI = "https://play.google.com/store/apps/details?id=";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        drawerLayout = findViewById(R.id.drawerLayout);
        materialToolbar = findViewById(R.id.materialToolbar);
        navigationView = findViewById(R.id.navigationView);

        Color = findViewById(R.id.Color);
        OneHand = findViewById(R.id.OneHand);
        TowHand = findViewById(R.id.TowHand);
        Funger = findViewById(R.id.Funger);
        Lag = findViewById(R.id.Lag);
        Full = findViewById(R.id.Full);
        Baby = findViewById(R.id.Baby);
        Bodey = findViewById(R.id.Bodey);
        SumPul = findViewById(R.id.SumPul);
        WordMehndi = findViewById(R.id.WordMehndi);

        reqstreviewInfo();


        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                MainActivity.this,drawerLayout,materialToolbar, R.string.deawer_close,R.string.deawer_open);
        drawerLayout.addDrawerListener(toggle);


        materialToolbar.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() {
            @Override
            public boolean onMenuItemClick(MenuItem item) {
                if (item.getItemId() == R.id.reting) {
                    try {
                        Intent rateIntent = new Intent(Intent.ACTION_VIEW);
                        rateIntent.setData(Uri.parse(BASE_URI + getPackageName()));
                        rateIntent.setPackage("com.android.vending");

                        startActivity(rateIntent);
                    } catch (ActivityNotFoundException e) {
                        Intent rateIntent = new Intent(Intent.ACTION_VIEW);
                        rateIntent.setData(Uri.parse(BASE_URI + getPackageName()));
                        startActivity(rateIntent);
                    }


                }else if (item.getItemId() == R.id.loveImage){
                    startActivity(new Intent(MainActivity.this,All_Data_love.class));

                } else if (item.getItemId() == R.id.AppSher){
                    shareAppViaWhatsApp();
                }
                return false;
            }
        });

        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {

                if (menuItem.getItemId()==R.id.Homea){
                    startActivity(new Intent(MainActivity.this,MainActivity.class));

                    drawerLayout.closeDrawer(GravityCompat.START);

                } else if (menuItem.getItemId()==R.id.Colora){

                    Intent intent = new Intent(MainActivity.this, All_list_Item_Show.class);
                    intent.putExtra("listType", "ItemColor");
                    startActivity(intent);

                    drawerLayout.closeDrawer(GravityCompat.START);
                }  else if (menuItem.getItemId()==R.id.Onea){

                    Intent intent = new Intent(MainActivity.this, All_list_Item_Show.class);
                    intent.putExtra("listType", "ItemOne");
                    startActivity(intent);

                    drawerLayout.closeDrawer(GravityCompat.START);

                } else if (menuItem.getItemId()==R.id.Twoa){

                    Intent intent = new Intent(MainActivity.this, All_list_Item_Show.class);
                    intent.putExtra("listType", "Itemtwo");
                    startActivity(intent);

                    drawerLayout.closeDrawer(GravityCompat.START);
                } else if (menuItem.getItemId()==R.id.Fingera) {

                    Intent intent = new Intent(MainActivity.this, All_list_Item_Show.class);
                    intent.putExtra("listType", "ItemFunger");
                    startActivity(intent);

                    drawerLayout.closeDrawer(GravityCompat.START);
                }else if (menuItem.getItemId()==R.id.Simple) {

                    Intent intent = new Intent(MainActivity.this, All_list_Item_Show.class);
                    intent.putExtra("listType", "ItemSumple");
                    startActivity(intent);

                    drawerLayout.closeDrawer(GravityCompat.START);
                } else if (menuItem.getItemId()==R.id.Laga){

                    Intent intent = new Intent(MainActivity.this, All_list_Item_Show.class);
                    intent.putExtra("listType", "ItemLay");
                    startActivity(intent);

                    drawerLayout.closeDrawer(GravityCompat.START);

                } else if (menuItem.getItemId()==R.id.Fulla) {

                    Intent intent = new Intent(MainActivity.this, All_list_Item_Show.class);
                    intent.putExtra("listType", "ItemFull");
                    startActivity(intent);

                    drawerLayout.closeDrawer(GravityCompat.START);
                } else if (menuItem.getItemId()== R.id.Worda){

                    Intent intent = new Intent(MainActivity.this, All_list_Item_Show.class);
                    intent.putExtra("listType", "ItemWord");
                    startActivity(intent);

                    drawerLayout.closeDrawer(GravityCompat.START);

                } else if (menuItem.getItemId()== R.id.Babya){
                    Intent intent = new Intent(MainActivity.this, All_list_Item_Show.class);
                    intent.putExtra("listType", "ItemBaby");
                    startActivity(intent);

                    drawerLayout.closeDrawer(GravityCompat.START);
                } else if (menuItem.getItemId()==R.id.Puta){
                    Intent intent = new Intent(MainActivity.this, All_list_Item_Show.class);
                    intent.putExtra("listType", "ItemRamaden");
                    startActivity(intent);

                    drawerLayout.closeDrawer(GravityCompat.START);
                }else  if (menuItem.getItemId()== R.id.privacy_policya){
                    startActivity(new Intent(MainActivity.this,PraBile_Polacey.class));
                    drawerLayout.closeDrawer(GravityCompat.START);
                } else if (menuItem.getItemId()==R.id.AppSharea){
                    shareAppViaWhatsApp();

                    drawerLayout.closeDrawer(GravityCompat.START);

                } else if (menuItem.getItemId()==R.id.more){

                    AllAppShow();

                    drawerLayout.closeDrawer(GravityCompat.START);

                } else {

                }

                return false;
            }
        });




        Color.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(MainActivity.this, All_list_Item_Show.class);
                intent.putExtra("listType", "ItemColor");
                startActivity(intent);

            }
        });
        OneHand.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, All_list_Item_Show.class);
                intent.putExtra("listType", "ItemOne");
                startActivity(intent);
            }
        });
        TowHand.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, All_list_Item_Show.class);
                intent.putExtra("listType", "Itemtwo");
                startActivity(intent);
            }
        });
        Funger.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, All_list_Item_Show.class);
                intent.putExtra("listType", "ItemFunger");
                startActivity(intent);
            }
        });
        Lag.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, All_list_Item_Show.class);
                intent.putExtra("listType", "ItemLay");
                startActivity(intent);
            }
        });
        Full.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, All_list_Item_Show.class);
                intent.putExtra("listType", "ItemFull");
                startActivity(intent);
            }
        });
        Baby.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, All_list_Item_Show.class);
                intent.putExtra("listType", "ItemBaby");
                startActivity(intent);
            }
        });
        Bodey.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, All_list_Item_Show.class);
                intent.putExtra("listType", "ItemRamaden");
                startActivity(intent);
            }
        });

        SumPul.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, All_list_Item_Show.class);
                intent.putExtra("listType", "ItemSumple");
                startActivity(intent);
            }
        });
        WordMehndi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, All_list_Item_Show.class);
                intent.putExtra("listType", "ItemWord");
                startActivity(intent);
            }
        });


    }

    private void shareAppViaWhatsApp() {
        // You can either share your Play Store URL or APK link
        String appPackageName = getPackageName(); // Get the app package name
        String playStoreLink = "https://play.google.com/store/apps/details?id=" + appPackageName;

        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, "Check out this cool app: " + playStoreLink);
        shareIntent.setPackage("com.whatsapp"); // This ensures that it opens WhatsApp directly

        try {
            // Start the sharing activity
            startActivity(shareIntent);
        } catch (android.content.ActivityNotFoundException ex) {
            // WhatsApp not installed, show a message or fallback
            Toast.makeText(this, "WhatsApp is not installed on this device", Toast.LENGTH_SHORT).show();
        }
    }

    private void AllAppShow() {
        String developerId = "Abdul Rab"; // Replace with your actual Google Play developer ID
        try {
            // Attempt to open Google Play app with developer's app list
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("market://search?q=pub:" + developerId)));
        } catch (ActivityNotFoundException e) {
            // Open Google Play website in browser if app is unavailable
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/search?q=pub:" + developerId)));
        }
    }
    //......................................................................................//
    // reting For App //

    private void reqstreviewInfo (){
        reviewManager = ReviewManagerFactory.create(this);
        Task < ReviewInfo > request = reviewManager.requestReviewFlow();
        request.addOnCompleteListener(task ->{
            if (task.isSuccessful()){
                reviewInfo = task.getResult();
            }else {
                //   Toast.makeText(this,"ReviewInfo not reust ",Toast.LENGTH_SHORT).show();
            }

        });

    }
    private void ShowreviewFlow (){
        if (reviewInfo != null){
            Task<Void> flow = reviewManager.launchReviewFlow(this,reviewInfo);
            flow.addOnCompleteListener( task -> {
                //  Toast.makeText(this, "Review Succesful", Toast.LENGTH_SHORT).show();
                finish();
            });


        }else {
            finish();
        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        ShowreviewFlow ();
    }
}