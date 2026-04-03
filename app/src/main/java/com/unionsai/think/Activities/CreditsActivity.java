package com.unionsai.think.Activities;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.content.SharedPreferences;
import android.os.Bundle;

import com.unionsai.think.Adapters.CreditsAdapter;
import com.unionsai.think.Models.CreditsModel;
import com.unionsai.think.R;
import com.unionsai.think.databinding.ActivityCreditsBinding;

import java.util.ArrayList;

public class CreditsActivity extends AppCompatActivity {

    ActivityCreditsBinding binding;
    SharedPreferences sharedPreferences;
    int credits;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCreditsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        getSupportActionBar().hide();

        ArrayList<CreditsModel> arrayList = new ArrayList<>();
        arrayList.add(new CreditsModel("50 Credits", "$2.99", ""));
        arrayList.add(new CreditsModel("100 Credits", "$3.99", "$5.99"));
        arrayList.add(new CreditsModel("500 Credits", "$14.99", "$29.99"));
        arrayList.add(new CreditsModel("1000 Credits", "$24.99", "$59.99"));

        CreditsAdapter adapter = new CreditsAdapter(arrayList, this);
        LinearLayoutManager layoutManager = new LinearLayoutManager(this);

        binding.creditsRecycler.setAdapter(adapter);
        binding.creditsRecycler.setLayoutManager(layoutManager);

        binding.backArrow.setOnClickListener(v ->{
            onBackPressed();
        });

    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }

    @Override
    protected void onStart() {
        super.onStart();

        sharedPreferences = getApplicationContext().getSharedPreferences("items", MODE_PRIVATE);
        credits = sharedPreferences.getInt("credits", 0);

    }
}