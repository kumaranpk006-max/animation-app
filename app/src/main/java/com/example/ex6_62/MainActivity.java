package com.example.ex6_62;

import android.graphics.drawable.AnimationDrawable;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ImageView img;
    Button btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        img = findViewById(R.id.imageView);
        btn = findViewById(R.id.button);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // THREAD 1 → Animation
                new Thread(new Runnable() {
                    @Override
                    public void run() {

                        img.post(new Runnable() {
                            @Override
                            public void run() {

                                AnimationDrawable animation = new AnimationDrawable();

                                animation.addFrame(getResources().getDrawable(R.drawable.img1),1000);
                                animation.addFrame(getResources().getDrawable(R.drawable.img2),1000);
                                animation.addFrame(getResources().getDrawable(R.drawable.img3),1000);

                                animation.setOneShot(false);

                                img.setBackground(animation);
                                animation.start();
                            }
                        });

                    }
                }).start();


                // THREAD 2 → Audio
                new Thread(new Runnable() {
                    @Override
                    public void run() {

                        MediaPlayer mediaPlayer = MediaPlayer.create(MainActivity.this,R.raw.sound);
                        mediaPlayer.start();

                    }
                }).start();

            }
        });
    }
}