package com.unionsai.think.Activities;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.squareup.picasso.Picasso;
import com.unionsai.think.ChatClient.OpenAiApi;
import com.unionsai.think.ChatClient.OpenAiResponse;
import com.unionsai.think.ChatClient.RequestBody;
import com.unionsai.think.R;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.TimeUnit;

import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends AppCompatActivity {

    EditText userPrompt;
    ImageView imageResult;
    Button generateImg;

    TextView totalCredits;
    Button fiftyCreditsBtn;
    Button hundredCreditsBtn;

    private static final String baseUrl = "https://api.openai.com";
    private static String API_KEY = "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";

    ProgressDialog progressDialog;

    SharedPreferences sharedPreferences;
    SharedPreferences.Editor editor;
    int value;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        userPrompt = findViewById(R.id.userPrompt);
        imageResult = findViewById(R.id.imageResult);
        generateImg = findViewById(R.id.generateImg);

        fiftyCreditsBtn = findViewById(R.id.fiftyCreditsBtn);
        hundredCreditsBtn = findViewById(R.id.hundrCreditsBtn);

        progressDialog = new ProgressDialog(this);
        progressDialog.setTitle("Generating Image");
        progressDialog.setMessage("Please wait a while...");
        progressDialog.setCancelable(false);

        generateImg.setOnClickListener(v -> {
            progressDialog.show();
            dalleClient();
        });


        sharedPreferences = getApplicationContext().getSharedPreferences("testing", MODE_PRIVATE);
        editor = sharedPreferences.edit();
        value = sharedPreferences.getInt("test", 0);

        fiftyCreditsBtn.setOnClickListener(v ->{
            value+=50;
            editor.putInt("test", value);
            editor.apply();
            generateImg.setText(value + "");

        });

        hundredCreditsBtn.setOnClickListener(v ->{
            value+=100;
            editor.putInt("test", value);
            editor.apply();
            generateImg.setText(value + "");

        });
        generateImg.setText(value + "");




    }

    private void dalleClient() {
        OkHttpClient okHttpClient = new OkHttpClient.Builder()
                .readTimeout(60, TimeUnit.SECONDS)
                .connectTimeout(60, TimeUnit.SECONDS)
                .addInterceptor(
                        new Interceptor() {
                            @Override
                            public okhttp3.Response intercept(Chain chain) throws IOException {
                                Request newRequest = chain.request().newBuilder()
                                        .addHeader("Authorization", "Bearer " + API_KEY)
                                        .build();
                                return chain.proceed(newRequest);
                            }
                        })
                .build();

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(baseUrl)
                .client(okHttpClient)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        RequestBody requestBody = new RequestBody("dall-e-3", userPrompt.getText().toString(), "1024x1024", "standard");


        OpenAiApi openAiApi = retrofit.create(OpenAiApi.class);
        Call<OpenAiResponse> call = openAiApi.completeText(requestBody);
        call.enqueue(new Callback<OpenAiResponse>() {
            @Override
            public void onResponse(Call<OpenAiResponse> call, Response<OpenAiResponse> response) {
                if (response.isSuccessful()) {
                    //get the response and set it to the textview
                    OpenAiResponse openAiResponse = response.body();
                    assert openAiResponse != null;
                    String responseUrl = openAiResponse.data.get(0).getUrl();
//                    Toast.makeText(MainActivity.this, responseUrl, Toast.LENGTH_SHORT).show();
                    Picasso.get()
                            .load(responseUrl)
                            .placeholder(R.drawable.placeholder)
                                    .into(imageResult);

                    imageResult.setVisibility(View.VISIBLE);
                    progressDialog.dismiss();


                    imageResult.setOnClickListener(v ->{
                        new DownloadImageTask().execute(responseUrl);
                        Toast.makeText(MainActivity.this, "downloading", Toast.LENGTH_SHORT).show();

                    });


                }
            }

            @Override
            public void onFailure(Call<OpenAiResponse> call, Throwable t) {
                // Show the error message in the TextView
//                respnseText.setText(t.getMessage());
            }
        });


    }

    @SuppressLint("StaticFieldLeak")
    private class DownloadImageTask extends AsyncTask<String, Void, Bitmap> {
        protected Bitmap doInBackground(String... urls) {

//            String fileName = urlString.substring(urlString.lastIndexOf('/') + 1);
//            File file = new File(Environment.getExternalStorageDirectory().getPath() + "/think", fileName);
//            try {
//                OutputStream outputStream = new FileOutputStream(file);
//            } catch (FileNotFoundException e) {
//                e.printStackTrace();
//            }

            String imageUrl = urls[0];
            Bitmap image = null;
            try {
                URL url = new URL(imageUrl);
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setDoInput(true);
                connection.connect();
                InputStream input = connection.getInputStream();
                image = BitmapFactory.decodeStream(input);
            } catch (IOException e) {
                e.printStackTrace();
            }


            return image;
        }

        protected void onPostExecute(Bitmap result) {
            imageResult.setImageBitmap(result);
        }
    }



}