package com.example.mainactivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import java.util.ArrayList;
import java.util.List;

public class Board extends AppCompatActivity {
    private ViewPager2 viewPager;
    private Handler sliderHandler = new Handler();
    private List<Object> imageList;
    private int currentPage = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_board);

        // Retrieve user data from Login (optional)
        if (getIntent().getExtras() != null) {
            String name = getIntent().getStringExtra("name");
            String email = getIntent().getStringExtra("email");
            String username = getIntent().getStringExtra("username");
            // You can display a welcome message, etc.
        }

        setupButtonClickListeners();
        setupImageSlider();
    }

    private void setupButtonClickListeners() {
        int[] buttonIds = {R.id.bt1, R.id.bt2, R.id.bt3, R.id.bt4, R.id.bt5};
        for (int id : buttonIds) {
            Button button = findViewById(id);
            if (button != null) {
                if (id == R.id.bt1) {
                    button.setOnClickListener(v -> {
                        Intent intent = new Intent(Board.this, CameraActivity.class);
                        startActivity(intent);
                    });
                } else {
                    button.setOnClickListener(v ->
                            Toast.makeText(Board.this, button.getText() + " Clicked", Toast.LENGTH_SHORT).show()
                    );
                }
            }
        }
    }

    private void setupImageSlider() {
        viewPager = findViewById(R.id.viewPager);
        if (viewPager == null) return;

        imageList = new ArrayList<>();
        imageList.add(R.drawable.image1);
        imageList.add(R.drawable.image2);
        imageList.add("https://example.com/image1.jpg"); // Replace with real URLs
        imageList.add("https://example.com/image2.jpg");

        ImageSliderAdapter adapter = new ImageSliderAdapter(imageList);
        viewPager.setAdapter(adapter);

        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                currentPage = position;
            }
        });
    }

    private void startAutoSlider() {
        if (viewPager == null) return;
        sliderHandler.removeCallbacksAndMessages(null); // Clear old callbacks
        Runnable sliderRunnable = new Runnable() {
            @Override
            public void run() {
                if (imageList != null && !imageList.isEmpty() && viewPager != null) {
                    currentPage = (currentPage + 1) % imageList.size();
                    viewPager.setCurrentItem(currentPage, true);
                    sliderHandler.postDelayed(this, 3000);
                }
            }
        };
        sliderHandler.postDelayed(sliderRunnable, 3000);
    }

    @Override
    protected void onPause() {
        super.onPause();
        sliderHandler.removeCallbacksAndMessages(null);
    }

    @Override
    protected void onResume() {
        super.onResume();
        startAutoSlider();
    }
}