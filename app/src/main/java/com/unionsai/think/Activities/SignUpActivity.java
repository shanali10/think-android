package com.unionsai.think.Activities;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;
import com.unionsai.think.Models.UsersModel;
import com.unionsai.think.R;
import com.unionsai.think.databinding.ActivitySignUpBinding;

public class SignUpActivity extends AppCompatActivity {

    ActivitySignUpBinding binding;
    ProgressDialog progressDialog;

    FirebaseDatabase firebaseDatabase;
    FirebaseAuth auth;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySignUpBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        getSupportActionBar().hide();

        binding.alreadyAccount.setOnClickListener(v ->{
            Intent intent = new Intent(SignUpActivity.this, SignInActivity.class);
            startActivity(intent);
            finish();
        });

        firebaseDatabase = FirebaseDatabase.getInstance();
        auth = FirebaseAuth.getInstance();


        progressDialog = new ProgressDialog(this);
        progressDialog.setTitle("Creating Account");
        progressDialog.setMessage("Please Wait...");
        progressDialog.setCancelable(false);
        progressDialog.setCanceledOnTouchOutside(false);

        binding.signUpBtn.setOnClickListener(v ->{
            String name = binding.signUpName.getText().toString();
            String email = binding.signUpEmail.getText().toString();
            String password = binding.signUpPassword.getText().toString();
            String address = binding.signUpAddressAndEdu.getText().toString();
            int numberOfArts = 0;

            if (name.equals("")){
                binding.signUpName.setError("Please enter your name");
            } else if(email.equals("")){
                binding.signUpEmail.setError("Please enter your email");
            } else if (password.equals("")){
                binding.signUpPassword.setError("Please enter your password");
            } else if (address.equals("")){
                binding.signUpAddressAndEdu.setError("Please enter your address and edu.");
            } else {
                progressDialog.show();
                auth.createUserWithEmailAndPassword(email, password).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if (task.isSuccessful()){
                            progressDialog.dismiss();
                            UsersModel usersModel = new UsersModel(name, email, password, address, numberOfArts);
                            String userId = auth.getUid();
                            assert userId != null;
                            firebaseDatabase.getReference().child("Users").child(userId)
                                    .setValue(usersModel);

//                        firebaseDatabase.getReference().child("Users")
//                                .child(userId)
//                                .setValue(time);

                            Toast.makeText(SignUpActivity.this, "Account Created Successfully", Toast.LENGTH_SHORT).show();

                            Intent intent = new Intent(SignUpActivity.this, HomeActivity.class);
                            startActivity(intent);

                        }

                        else {

                            progressDialog.dismiss();

                            Toast.makeText(SignUpActivity.this,  "Some information does not match", Toast.LENGTH_LONG).show();

                        }

                    }
                });
            }
        });
    }
}