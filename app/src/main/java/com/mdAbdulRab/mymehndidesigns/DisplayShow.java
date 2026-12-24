package com.mdAbdulRab.mymehndidesigns;

import static android.content.ContentValues.TAG;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;


import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.jsibbold.zoomage.ZoomageView;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

import soup.neumorphism.NeumorphCardView;

public class DisplayShow extends AppCompatActivity {

    ImageView back, Zooming,LIveImage, ImageShane,ImageDisplay,Zoomout;

    ZoomageView touchImageView;
    NeumorphCardView neumorphCardView;
    private InterstitialAd mInterstitialAd;
    AdView adView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_display_show);

        back = findViewById(R.id.back);
        Zooming = findViewById(R.id.Zooming);
        LIveImage = findViewById(R.id.LIveImage);
        ImageShane = findViewById(R.id.ImageShane);
        touchImageView = findViewById(R.id.touchImageView);
        neumorphCardView = findViewById(R.id.NeumorphCardView);
        ImageDisplay = findViewById(R.id.ImageDisplay);
        Zoomout = findViewById(R.id.Zoomout);
        adView = findViewById(R.id.adView);

        ZOOMigns ();
        ZOOMout ();
        Zooming.setVisibility(View.VISIBLE);

        new Thread(
                () -> {
                    // Initialize the Google Mobile Ads SDK on a background thread.
                    MobileAds.initialize(this, initializationStatus -> {});
                })
                .start();
        // Start loading the ad in the background.
        AdRequest adRequest = new AdRequest.Builder().build();
        adView.loadAd(adRequest);

        LodeFullAds();

        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                onBackPressed ();

            }
        });



        LIveImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(DisplayShow.this,All_Data_love.class));
            }
        });

        ImageShane.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareImageViaWhatsApp();
            }
        });

        int imageRes = getIntent().getIntExtra("imageRes", -1);

        // If a valid image resource was passed, display the image
        if (imageRes != -1) {
            ImageDisplay.setImageResource(imageRes);
            touchImageView.setImageResource(imageRes);

        }

    }
    //..................................................................................................//
    //Zooming//
    private  void ZOOMigns () {
        Zooming.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                touchImageView.setVisibility(View.VISIBLE);
                neumorphCardView.setVisibility(View.GONE);
                Zoomout.setVisibility(View.VISIBLE);
                Zooming.setVisibility(View.GONE);

            }
        });
    }

    private  void ZOOMout (){
        Zoomout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                touchImageView.setVisibility(View.GONE);
                neumorphCardView.setVisibility(View.VISIBLE);
                Zooming.setVisibility(View.VISIBLE);
                Zoomout.setVisibility(View.GONE);

            }
        });




    }

    private void shareImageViaWhatsApp() {
        // Ensure you have a valid image resource
        int imageRes = getIntent().getIntExtra("imageRes", -1);

        if (imageRes != -1) {
            // Convert the image resource to a bitmap and save it in cache directory
            ImageView imageView = findViewById(R.id.ImageDisplay);
            imageView.setDrawingCacheEnabled(true);
            imageView.buildDrawingCache();
            Bitmap bitmap = imageView.getDrawingCache();

            // Save the bitmap to cache to share it via Intent
            try {
                File cachePath = new File(getCacheDir(), "images");
                cachePath.mkdirs(); // Make sure the directory exists
                File file = new File(cachePath, "image.png");
                FileOutputStream stream = new FileOutputStream(file);
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream);
                stream.close();

                // Get the URI of the image file
                Uri imageUri = FileProvider.getUriForFile(this, "com.mdAbdulRab.mymehndidesigns.fileprovider", file);

                // Create the intent to share the image
                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("image/*");
                shareIntent.putExtra(Intent.EXTRA_STREAM, imageUri);
                shareIntent.setPackage("com.whatsapp"); // Specify WhatsApp package

                // Start the sharing activity
                startActivity(Intent.createChooser(shareIntent, "Share Image"));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private void LodeFullAds() {
        AdRequest adRequest = new AdRequest.Builder().build();

        InterstitialAd.load(this,"ca-app-pub-4541295843689944/2645854021", adRequest,
                new InterstitialAdLoadCallback() {
                    @Override
                    public void onAdLoaded(@NonNull InterstitialAd interstitialAd) {
                        // The mInterstitialAd reference will be null until
                        // an ad is loaded.
                        mInterstitialAd = interstitialAd;

                        mInterstitialAd.setFullScreenContentCallback(new FullScreenContentCallback(){
                            @Override
                            public void onAdClicked() {
                                // Called when a click is recorded for an ad.
                                Log.d(TAG, "Ad was clicked.");

                            }

                            @Override
                            public void onAdDismissedFullScreenContent() {
                                // Called when ad is dismissed.
                                // Set the ad reference to null so you don't show the ad a second time.
                                Log.d(TAG, "Ad dismissed fullscreen content.");
                                LodeFullAds();
                                mInterstitialAd = null;

                            }

                            @Override
                            public void onAdFailedToShowFullScreenContent(AdError adError) {
                                // Called when ad fails to show.
                                Log.e(TAG, "Ad failed to show fullscreen content.");
                                mInterstitialAd = null;
                            }

                            @Override
                            public void onAdImpression() {
                                // Called when an impression is recorded for an ad.
                                Log.d(TAG, "Ad recorded an impression.");
                            }

                            @Override
                            public void onAdShowedFullScreenContent() {
                                // Called when ad is shown.
                                Log.d(TAG, "Ad showed fullscreen content.");
                            }
                        });
                    }

                    @Override
                    public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                        // Handle the error
                        Log.d(TAG, loadAdError.toString());
                        mInterstitialAd = null;
                    }
                });


    }

    @Override
    public void onBackPressed () {

        if (mInterstitialAd != null) {
            mInterstitialAd.show(DisplayShow.this);
        } else {
            Log.d("TAG", "The interstitial ad wasn't ready yet.");
        }

        super.onBackPressed();
    }



}


