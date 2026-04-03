package com.unionsai.think.Fragments;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.squareup.picasso.Picasso;
import com.unionsai.think.Activities.CreditsActivity;
import com.unionsai.think.Activities.SignInActivity;
import com.unionsai.think.Adapters.ProfileItemsAdapter;
import com.unionsai.think.Models.ProfileItemsModel;
import com.unionsai.think.Models.UsersModel;
import com.unionsai.think.R;
import com.unionsai.think.databinding.FragmentProfileBinding;

import java.util.ArrayList;
import java.util.Objects;

public class ProfileFragment extends Fragment {

    FragmentProfileBinding binding;
    FirebaseDatabase firebaseDatabase;
    FirebaseAuth firebaseAuth;
    FirebaseUser firebaseUser;
    FirebaseStorage firebaseStorage;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        binding = FragmentProfileBinding.inflate(inflater, container, false);
        SharedPreferences sharedPreferences = requireContext().getSharedPreferences("items", Context.MODE_PRIVATE);
        int credits = sharedPreferences.getInt("credits", 0);

        firebaseDatabase = FirebaseDatabase.getInstance();
        firebaseAuth = FirebaseAuth.getInstance();
        firebaseUser = firebaseAuth.getCurrentUser();
        firebaseStorage = FirebaseStorage.getInstance();

        ArrayList<ProfileItemsModel> arrayList = new ArrayList<>();

        arrayList.add(new ProfileItemsModel(R.drawable.rate_us, "Rate Us"));
        arrayList.add(new ProfileItemsModel(R.drawable.privacy_policy, "Privacy Policy"));
        arrayList.add(new ProfileItemsModel(R.drawable.share_app, "Share App With Friends"));
        arrayList.add(new ProfileItemsModel(R.drawable.contact_us, "Contact Us"));
        arrayList.add(new ProfileItemsModel(R.drawable.update, "Check For App Update"));
        if (firebaseUser != null) {
            arrayList.add(new ProfileItemsModel(R.drawable.logout, "LogOut"));
            arrayList.add(new ProfileItemsModel(R.drawable.delete_icon, "Delete Account"));
        }

        ProfileItemsAdapter adapter = new ProfileItemsAdapter(arrayList, getContext());
        LinearLayoutManager layoutManager = new LinearLayoutManager(getContext());

        binding.profileRecycler.setAdapter(adapter);
        binding.profileRecycler.setLayoutManager(layoutManager);

        binding.buyCreditsBtn.setOnClickListener(v ->{
            Intent intent = new Intent(getContext(), CreditsActivity.class);
            startActivity(intent);
        });

        binding.signInText.setOnClickListener(v -> {
            if (binding.signInText.getText().toString().equals("Sign In")) {
                if (credits <= 0){
                    Toast.makeText(getContext(), "You have 0 credits, buy some credits to Sign In", Toast.LENGTH_LONG).show();
                    Intent intent = new Intent(getContext(), CreditsActivity.class);
                    startActivity(intent);
                } else {
                    Intent intent = new Intent(getContext(), SignInActivity.class);
                    startActivity(intent);
                }
            }
        });

        if (firebaseUser != null){

            firebaseDatabase.getReference().child("Users").child(Objects.requireNonNull(firebaseAuth.getUid()))
                    .addListenerForSingleValueEvent(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            UsersModel model = snapshot.getValue(UsersModel.class);
                            assert model != null;

                            Picasso.get()
                                    .load(model.getProfilePhoto())
                                    .placeholder(R.drawable.placeholder)
                                    .into(binding.profileImage);

                            binding.signInText.setText(model.getName());
                        }

                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {

                        }
                    });
        }

            try {
                binding.addImage.setOnClickListener(v -> {
                    if (binding.signInText.getText().toString().equals("Sign In")) {
                        Toast.makeText(getContext(), "Please Sign In First", Toast.LENGTH_SHORT).show();
                    } else {
                        Intent intent = new Intent();
                        intent.setAction(Intent.ACTION_GET_CONTENT);
                        intent.setType("image/*");
                        startActivityForResult(intent, 11);
                    }
                });
            } catch (Exception e) {
                e.getStackTrace();
            }



        return binding.getRoot();
    }


    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (data.getData() != null) {
            Uri uri = data.getData();
            binding.profileImage.setImageURI(uri);

            final StorageReference storageReference = firebaseStorage.getReference().child("profile_photos")
                    .child(firebaseAuth.getUid());

            storageReference.putFile(uri).addOnSuccessListener(taskSnapshot -> {
                Toast.makeText(getContext(), "Profile Photo Changed", Toast.LENGTH_SHORT).show();

                storageReference.getDownloadUrl().addOnSuccessListener(uri1 ->
                        firebaseDatabase.getReference().child("Users").child(firebaseAuth.getUid())
                                .child("profilePhoto").setValue(uri1 + " "));
            });
        } else {
            Toast.makeText(getContext(), "", Toast.LENGTH_SHORT).show();
        }
    }
}