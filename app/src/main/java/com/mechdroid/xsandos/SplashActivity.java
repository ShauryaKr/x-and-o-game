package com.mechdroid.xsandos;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    /*private InterstitialAd mInterstitialAd;*/

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        Thread thread = new Thread() {

            public void run() {

                try {
                    ImageView SplashLogo = (ImageView) findViewById(R.id.splashLogo);
                    ImageView Loading = (ImageView) findViewById(R.id.loading);

                    SplashLogo.animate()
                            .alpha(1).setDuration(1500)
                            .scaleX(1).scaleY(1).setDuration(1200);
                    Loading.animate()
                            .rotation(1200).setDuration(2000);

                    sleep(2200);
                }
                catch (Exception e){
                    e.printStackTrace();
                }
                finally {
                    /*ShowAd();*/
                    Intent intent = new Intent(SplashActivity.this, MenuActivity.class);
                    startActivity(intent);
                }

            }

        };thread.start();
    }

    /*private void ShowAd() {
        AdRequest adRequest = new AdRequest.Builder().build();

        InterstitialAd.load(this, getString(R.string.interstitial_ads), adRequest,
                new InterstitialAdLoadCallback() {
                    @Override
                    public void onAdLoaded(@NonNull InterstitialAd interstitialAd) {
                        // The mInterstitialAd reference will be null until
                        // an ad is loaded.
                        mInterstitialAd = interstitialAd;
                        Log.i(TAG, "onAdLoaded");
                    }

                    @Override
                    public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                        // Handle the error
                        Log.i(TAG, loadAdError.getMessage());
                        mInterstitialAd = null;
                    }
                });

        if (mInterstitialAd != null) {
            mInterstitialAd.show(SplashActivity.this);
        }
    }*/
}