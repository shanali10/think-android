package com.unionsai.think.Activities;

import static java.security.AccessController.getContext;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentTransaction;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.MenuItem;

import com.google.android.material.navigation.NavigationBarView;
import com.unionsai.think.Fragments.MyArtFragment;
import com.unionsai.think.Fragments.Posts;
import com.unionsai.think.Fragments.ProfileFragment;
import com.unionsai.think.R;
import com.unionsai.think.databinding.ActivityHomeBinding;

public class HomeActivity extends AppCompatActivity {

    ActivityHomeBinding binding;
    SharedPreferences sharedPreferences;
    int credits;

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityHomeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        getSupportActionBar().hide();

        int selectedColor = ContextCompat.getColor(this, R.color.white);
        int unselectedColor = ContextCompat.getColor(this, R.color.unSelected);

// Create a ColorStateList with the colors for selected and unselected items
        ColorStateList colorStateList = new ColorStateList(
                new int[][]{
                        new int[]{android.R.attr.state_checked},
                        new int[]{-android.R.attr.state_checked},
                },
                new int[]{
                        selectedColor,
                        unselectedColor,
                }
        );


        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.linearLayout, new Posts());
        transaction.commit();
        setTitleColor(R.color.bg_color);


        binding.bottomNav.setItemTextColor(colorStateList);
        binding.bottomNav.setItemIconTintList(colorStateList);

        binding.bottomNav.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @SuppressLint("NonConstantResourceId")
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {

                switch (item.getItemId()) {
                    case R.id.posts:
                        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
                        transaction.replace(R.id.linearLayout, new Posts());
                        transaction.commit();

                        binding.bottomNav.setItemTextColor(colorStateList);
                        binding.bottomNav.setItemIconTintList(colorStateList);
                        break;

                    case R.id.myArt:
                        FragmentTransaction transaction1 = getSupportFragmentManager().beginTransaction();
                        transaction1.replace(R.id.linearLayout, new MyArtFragment());
                        transaction1.commit();
                        setTitleColor(R.color.bg_color);

                        binding.bottomNav.setItemTextColor(colorStateList);
                        binding.bottomNav.setItemIconTintList(colorStateList);
                        break;

                    case R.id.profile:
                        FragmentTransaction transaction2 = getSupportFragmentManager().beginTransaction();
                        transaction2.replace(R.id.linearLayout, new ProfileFragment());
                        transaction2.commit();
                        setTitleColor(R.color.bg_color);

                        binding.bottomNav.setItemTextColor(colorStateList);
                        binding.bottomNav.setItemIconTintList(colorStateList);
                        break;
                }
                return true;
            }
        });

        binding.credits.setOnClickListener(v ->{
            Intent intent = new Intent(HomeActivity.this, MainActivity.class);
            startActivity(intent);
        });

        sharedPreferences = getApplicationContext().getSharedPreferences("items", MODE_PRIVATE);
        credits = sharedPreferences.getInt("credits", 0);

        binding.credits.setText("Remaining Credits: " + credits);
    }

    @SuppressLint("SetTextI18n")
    @Override
    protected void onStart() {
        super.onStart();

        sharedPreferences = getApplicationContext().getSharedPreferences("items", MODE_PRIVATE);
        credits = sharedPreferences.getInt("credits", 0);

        binding.credits.setText("Remaining Credits: " + credits);
    }
}
