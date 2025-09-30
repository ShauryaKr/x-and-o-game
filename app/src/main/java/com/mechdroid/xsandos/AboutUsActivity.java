package com.mechdroid.xsandos;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView;

public class AboutUsActivity extends AppCompatActivity {

    private AdView mAdView;

    private RelativeLayout webBtn, instaIdBtn, indraBtn, devFollow;

    private void goToUrl(String s) {
        Uri uri = Uri.parse(s);
        startActivity(new Intent(Intent.ACTION_VIEW, uri));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about_us);

        webBtn = findViewById(R.id.web_btn);
        instaIdBtn = findViewById(R.id.instaIdBtn);
        indraBtn = findViewById(R.id.indraBtn);
        devFollow = findViewById(R.id.devFollow);

        YouTubePlayerView youTubePlayerView = findViewById(R.id.youtube_player_view);
        getLifecycle().addObserver(youTubePlayerView);

        ImageView IndraLogoAnimationL = (ImageView) findViewById(R.id.indraLogoL);
        ImageView IndraLogoAnimationR = (ImageView) findViewById(R.id.indraLogoR);
        ImageView MechdroidLogoAnimation = (ImageView) findViewById(R.id.mechdroidLogoAboutUs);
        RelativeLayout RelativeLayoutAnimation = (RelativeLayout) findViewById(R.id.rel3);
        LinearLayout LinearLayoutAnimation = (LinearLayout) findViewById(R.id.lila1);

        IndraLogoAnimationL.animate()
                .rotation(116000).setDuration(600000);

        IndraLogoAnimationR.animate()
                .rotation(116000).setDuration(600000);

        MechdroidLogoAnimation.animate()
                .alpha(1).scaleX(1).scaleY(1).setDuration(2000);

        LinearLayoutAnimation.animate()
                .alpha(1).setDuration(1000);

        RelativeLayoutAnimation.animate()
                .alpha(1).setDuration(1500);


        mAdView = findViewById(R.id.adView);
        AdRequest adRequest = new AdRequest.Builder().build();
        mAdView.loadAd(adRequest);

        mAdView.setAdListener(new AdListener() {
            @Override
            public void onAdLoaded() {
                // Code to be executed when an ad finishes loading.
                super.onAdLoaded();
            }

            @Override
            public void onAdFailedToLoad(LoadAdError adError) {
                // Code to be executed when an ad request fails.
                super.onAdFailedToLoad(adError);
                mAdView.loadAd(adRequest);
            }

            @Override
            public void onAdOpened() {
                // Code to be executed when an ad opens an overlay that
                // covers the screen.
                super.onAdOpened();
            }

            @Override
            public void onAdClicked() {
                // Code to be executed when the user clicks on an ad.
                super.onAdClicked();
            }

            @Override
            public void onAdClosed() {
                // Code to be executed when the user is about to return
                // to the app after tapping on an ad.
            }
        });

        webBtn.setOnClickListener(v -> {
            goToUrl("https://www.theshauryacompany.com/");
        });
        instaIdBtn.setOnClickListener(v -> {
            goToUrl("https://www.instagram.com/mechdroidtechnology/");
        });
        /*binding.callBtn.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:+916201837783"));
            startActivity(intent);
        });*/
        indraBtn.setOnClickListener(v -> {
            Toast.makeText(this, "Under Development!", Toast.LENGTH_LONG).show();
        });

        devFollow.setOnClickListener(v -> {
            goToUrl("https://www.instagram.com/radhey_govind_/");
        });
    }
}