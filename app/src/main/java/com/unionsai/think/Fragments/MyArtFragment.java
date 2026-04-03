package com.unionsai.think.Fragments;

import static android.content.Context.MODE_PRIVATE;

import android.annotation.SuppressLint;
import android.app.DownloadManager;
import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.os.Environment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;

import com.github.marlonlom.utilities.timeago.TimeAgo;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.storage.FirebaseStorage;
import com.squareup.picasso.Picasso;
import com.unionsai.think.Activities.CreditsActivity;
import com.unionsai.think.Activities.SignInActivity;
import com.unionsai.think.Adapters.MyArtAdapter;
import com.unionsai.think.Adapters.PostImageAdapter;
import com.unionsai.think.ChatClient.Data;
import com.unionsai.think.ChatClient.OpenAiApi;
import com.unionsai.think.ChatClient.OpenAiResponse;
import com.unionsai.think.ChatClient.RequestBody;
import com.unionsai.think.Models.PostImageModel;
import com.unionsai.think.Models.UsersModel;
import com.unionsai.think.R;
import com.unionsai.think.databinding.FragmentMyArtBinding;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.sql.Time;
import java.util.ArrayList;
import java.util.Date;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.internal.connection.RealCall;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MyArtFragment extends Fragment {

    FragmentMyArtBinding binding;

    FirebaseDatabase firebaseDatabase;
    FirebaseAuth firebaseAuth;
    FirebaseStorage firebaseStorage;
    FirebaseUser firebaseUser;

    ImageView generatedImage;

    ProgressDialog progressDialog;

    SharedPreferences sharedPreferences;
    SharedPreferences.Editor editor;
    int credits;


    private static final String baseUrl = "https://api.openai.com";
    private static String API_KEY = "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";
    BitmapDrawable bitmapDrawable;
    Bitmap bitmap;


    @SuppressLint({"SetTextI18n", "UseCompatLoadingForDrawables"})
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        binding = FragmentMyArtBinding.inflate(inflater, container, false);
        sharedPreferences = requireContext().getSharedPreferences("items", MODE_PRIVATE);
        editor = sharedPreferences.edit();
        credits = sharedPreferences.getInt("credits", 0);

        binding.totalArtsText.setText("Remaining Credits: " + credits);


        firebaseDatabase = FirebaseDatabase.getInstance();
        firebaseAuth = FirebaseAuth.getInstance();
        firebaseStorage = FirebaseStorage.getInstance();
        firebaseUser = FirebaseAuth.getInstance().getCurrentUser();

        progressDialog = new ProgressDialog(getContext(), R.style.CustomProgressDialog);
        progressDialog.setTitle("Generating Image");
        progressDialog.setMessage("Please wait a while...");
        progressDialog.setCancelable(false);

        ArrayList<UsersModel> arrayList = new ArrayList<>();

        MyArtAdapter adapter = new MyArtAdapter(arrayList, getContext());
        LinearLayoutManager layoutManager = new LinearLayoutManager(getContext());

        binding.myArtRecycler.setAdapter(adapter);
        binding.myArtRecycler.setLayoutManager(layoutManager);

//        firebaseDatabase.getReference().child("Users")
//                .child("api_key")
//                .addListenerForSingleValueEvent(new ValueEventListener() {
//                    @Override
//                    public void onDataChange(@NonNull DataSnapshot snapshot) {
//                        if (snapshot.exists()) {
//                            String key = snapshot.getValue() + "";
//                            API_KEY = key;
//                        }
//                    }
//
//                    @Override
//                    public void onCancelled(@NonNull DatabaseError error) {
//
//                    }
//                });

        binding.createArtBtn.setOnClickListener(v -> {
            String userPrompt = binding.myArtsEditText.getText().toString();

            progressDialog.show();
            dalleClient();

            if (userPrompt.equals("")) {
                binding.myArtsEditText.setError("Please write something");
            } else {
                if (credits <= 0) {
                    Toast.makeText(getContext(), "You have 0 credits, buy some credits", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(getContext(), CreditsActivity.class);
                    startActivity(intent);
                } else {
                    if (firebaseUser != null) {

                    } else {
                        Toast.makeText(getContext(), "Please Sign In First", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(getContext(), SignInActivity.class);
                        startActivity(intent);
                    }
                }


            }
        });

//        if (firebaseUser != null) {
//
//            firebaseDatabase.getReference().child("Users")
//                    .child(Objects.requireNonNull(firebaseAuth.getUid()))
//                    .child("arts")
//                    .addListenerForSingleValueEvent(new ValueEventListener() {
//                        @Override
//                        public void onDataChange(@NonNull DataSnapshot snapshot) {
//                            if (snapshot.exists()) {
//                                UsersModel usersModel1 = snapshot.getValue(UsersModel.class);
//
//                                String time = TimeAgo.using(usersModel1.getTime());
//                                binding.timeTextView.setText(time);
//                                binding.promptTextView.setText(usersModel1.getUserPrompt());
//
//                                Picasso.get()
//                                        .load(usersModel1.getArtUrl())
//                                        .placeholder(R.drawable.loader2)
//                                        .into(binding.artImage);
//
//                                binding.artConstraint.setVisibility(View.VISIBLE);
//
//                                firebaseDatabase.getReference().child("Users")
//                                        .child(firebaseAuth.getUid())
//                                        .addListenerForSingleValueEvent(new ValueEventListener() {
//                                            @Override
//                                            public void onDataChange(@NonNull DataSnapshot snapshot) {
//                                                if (snapshot.exists()) {
//                                                    UsersModel usersModel2 = snapshot.getValue(UsersModel.class);
//
//                                                    Picasso.get()
//                                                            .load(usersModel2.getProfilePhoto())
//                                                            .placeholder(R.drawable.placeholder)
//                                                            .into(binding.postProfile);
//
//                                                    binding.userName.setText(usersModel2.getName());
//                                                }
//                                            }
//
//                                            @Override
//                                            public void onCancelled(@NonNull DatabaseError error) {
//
//                                            }
//                                        });
//
//                            }
//                        }
//
//                        @Override
//                        public void onCancelled(@NonNull DatabaseError error) {
//
//                        }
//                    });
//        }

        String link = sharedPreferences.getString("link", "");


        if (!link.equals("")){
            Picasso.get()
                    .load(link)
                    .placeholder(R.drawable.loader2)
                    .into(binding.artImage);
        }

        binding.downloadImg.setOnClickListener(v -> {
            ImageView imageView = binding.artImage;
            if (!imageView.getDrawable().getConstantState().equals(ContextCompat.getDrawable(getContext(), R.drawable.loader2).getConstantState())) {
                Toast.makeText(getContext(), "Downloading Image...", Toast.LENGTH_SHORT).show();
                downloadImage();
            } else {
                Toast.makeText(getContext(), "Image is not available to download", Toast.LENGTH_SHORT).show();
            }
        });

        return binding.getRoot();
    }

    private void dalleClient() {
        OkHttpClient okHttpClient = new OkHttpClient.Builder()
                .readTimeout(60, TimeUnit.SECONDS)
                .connectTimeout(60, TimeUnit.SECONDS)
                .addInterceptor(
                        chain -> {
                            Request newRequest = chain.request().newBuilder()
                                    .addHeader("Authorization", "Bearer " + API_KEY)
                                    .build();
                            return chain.proceed(newRequest);
                        })
                .build();

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(baseUrl)
                .client(okHttpClient)
                .addConverterFactory(GsonConverterFactory.create())
                .build();


        RequestBody requestBody = new RequestBody("dall-e-3", binding.myArtsEditText.getText().toString(), "1024x1024", "standard");

        OpenAiApi openAiApi = retrofit.create(OpenAiApi.class);
        Call<OpenAiResponse> call = openAiApi.completeText(requestBody);
        call.enqueue(new Callback<OpenAiResponse>() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onResponse(Call<OpenAiResponse> call, Response<OpenAiResponse> response) {
                if (response.isSuccessful()) {
                    //get the response and set it to the textview
                    OpenAiResponse openAiResponse = response.body();
                    assert openAiResponse != null;
                    String responseUrl = openAiResponse.data.get(0).getUrl();
//                    Toast.makeText(MainActivity.this, responseUrl, Toast.LENGTH_SHORT).show();
////
                    Picasso.get()
                            .load(responseUrl)
                            .placeholder(R.drawable.loader2)
                            .into(binding.artImage);

                    editor.putString("link", responseUrl);
                    editor.apply();

                    progressDialog.dismiss();
//                    UsersModel usersModel = new UsersModel();
//                    usersModel.setUserPrompt(binding.myArtsEditText.getText().toString());
//                    usersModel.setArtUrl(responseUrl);
//                    usersModel.setTime(new Date().getTime());
//
//                    firebaseDatabase.getReference().child("Users")
//                            .child(Objects.requireNonNull(firebaseAuth.getUid()))
//                            .child("arts")
//                            .setValue(usersModel)
//                            .addOnSuccessListener(new OnSuccessListener<Void>() {
//                                @Override
//                                public void onSuccess(Void unused) {
//                                    firebaseDatabase.getReference().child("Users")
//                                            .child(firebaseAuth.getUid())
//                                            .child("arts")
//                                            .addListenerForSingleValueEvent(new ValueEventListener() {
//                                                @Override
//                                                public void onDataChange(@NonNull DataSnapshot snapshot) {
//                                                    if (snapshot.exists()) {
//                                                        UsersModel usersModel1 = snapshot.getValue(UsersModel.class);
//
//                                                        String time = TimeAgo.using(usersModel1.getTime());
//                                                        binding.timeTextView.setText(time);
//                                                        binding.promptTextView.setText(usersModel1.getUserPrompt());
//
//                                                        Picasso.get()
//                                                                .load(usersModel1.getArtUrl())
//                                                                .placeholder(R.drawable.loader2)
//                                                                .into(binding.artImage);
//
//                                                        binding.artConstraint.setVisibility(View.VISIBLE);
//
//                                                        progressDialog.dismiss();
//                                                        Toast.makeText(getContext(), "Art Generated Successfully", Toast.LENGTH_SHORT).show();
//                                                        binding.myArtsEditText.setText("");
//
//                                                        credits -= 2;
//                                                        editor.putInt("credits", credits);
//                                                        editor.apply();
//                                                        binding.totalArtsText.setText("Remaining Credits: " + credits);
//
//                                                        firebaseDatabase.getReference().child("Users")
//                                                                .child(firebaseAuth.getUid())
//                                                                .addListenerForSingleValueEvent(new ValueEventListener() {
//                                                                    @Override
//                                                                    public void onDataChange(@NonNull DataSnapshot snapshot) {
//                                                                        if (snapshot.exists()) {
//                                                                            UsersModel usersModel2 = snapshot.getValue(UsersModel.class);
//
//                                                                            Picasso.get()
//                                                                                    .load(usersModel2.getProfilePhoto())
//                                                                                    .placeholder(R.drawable.placeholder)
//                                                                                    .into(binding.postProfile);
//
//                                                                            binding.userName.setText(usersModel2.getName());
//                                                                        }
//                                                                    }
//
//                                                                    @Override
//                                                                    public void onCancelled(@NonNull DatabaseError error) {
//
//                                                                    }
//                                                                });
//                                                    }
//                                                }
//
//                                                @Override
//                                                public void onCancelled(@NonNull DatabaseError error) {
//
//                                                }
//                                            });
//                                }
//                            });

                } else {
                    progressDialog.dismiss();
                    Toast.makeText(getContext(), "Inside unsuccessfully response", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<OpenAiResponse> call, Throwable t) {
                // Show the error message in the TextView
//                respnseText.setText(t.getMessage());
                Toast.makeText(getContext(), "Inside failure", Toast.LENGTH_SHORT).show();
                progressDialog.dismiss();
            }
        });

    }

    private void downloadImage() {

        Thread thread = new Thread() {
            @Override
            public synchronized void start() {
                super.start();

                try {
                    sleep(2000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };
        thread.start();

        bitmapDrawable = (BitmapDrawable) binding.artImage.getDrawable();
//        bitmapDrawable.getBitmap();
        bitmap = bitmapDrawable.getBitmap();

        FileOutputStream fileOutputStream = null;

        File path = Environment.getExternalStorageDirectory();
        File directory = new File(path.getAbsolutePath() + "/Download");
        directory.mkdir();

        long milliSec = System.currentTimeMillis();
        String fileName = String.format("think_artImage_" + milliSec + ".png");
        File outFile = new File(directory, fileName);

        Toast.makeText(getContext(), "Image downloaded successfully", Toast.LENGTH_SHORT).show();


        try {
            fileOutputStream = new FileOutputStream(outFile);
            if (bitmap != null) {
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            }
            fileOutputStream.flush();
            fileOutputStream.close();

            Intent intent = new Intent(Intent.ACTION_MEDIA_SCANNER_SCAN_FILE);
            intent.setData(Uri.fromFile(outFile));
            getContext().sendBroadcast(intent);

        } catch (IOException e) {
            e.getStackTrace();
        }

    }

}

