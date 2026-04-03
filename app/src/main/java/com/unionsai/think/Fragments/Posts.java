package com.unionsai.think.Fragments;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.storage.FirebaseStorage;
import com.unionsai.think.Adapters.PostImageAdapter;
import com.unionsai.think.Models.PostImageModel;
import com.unionsai.think.Models.ProfileItemsModel;
import com.unionsai.think.Models.UsersModel;
import com.unionsai.think.R;
import com.unionsai.think.databinding.FragmentPostsBinding;

import java.util.ArrayList;
import java.util.Objects;

public class Posts extends Fragment {

    FragmentPostsBinding binding;
    FirebaseDatabase firebaseDatabase;
    FirebaseAuth firebaseAuth;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        binding = FragmentPostsBinding.inflate(inflater, container, false);

        firebaseDatabase = FirebaseDatabase.getInstance();
        firebaseAuth = FirebaseAuth.getInstance();

        String profile = "https://firebasestorage.googleapis.com/v0/b/think-e6122.appspot.com/o/profile_photos%2FaaMyFWrZ7FbWOrD9Hz9XAWWFODi2?alt=media&token=2731faa6-42f0-4834-8118-381e407c6d33";

        String think = "https://firebasestorage.googleapis.com/v0/b/all-language-translator-6bf59.appspot.com/o/play_store.png?alt=media&token=674d5950-2257-47c8-a50b-aff99a85957c";
        String programmer = "https://firebasestorage.googleapis.com/v0/b/all-language-translator-6bf59.appspot.com/o/programming.png?alt=media&token=cc0fe1bd-b8f2-467c-a6d3-213248981e54";
        String personSaturn = "https://firebasestorage.googleapis.com/v0/b/all-language-translator-6bf59.appspot.com/o/person_saturn.png?alt=media&token=57fc9ff5-879a-455f-a4eb-01ff39494cc5";
        String moonYellow = "https://firebasestorage.googleapis.com/v0/b/all-language-translator-6bf59.appspot.com/o/moon_yellow.png?alt=media&token=2dfcbc21-9ad6-43ae-a7ab-e66486dd013a";
        String humansMars = "https://firebasestorage.googleapis.com/v0/b/all-language-translator-6bf59.appspot.com/o/humans_living_mars.png?alt=media&token=8336b1cb-b81f-4f35-abae-51cfb43a0846";
        String dogRiding = "https://firebasestorage.googleapis.com/v0/b/all-language-translator-6bf59.appspot.com/o/dog_riding.png?alt=media&token=fdb74dc5-9185-4ba6-af4d-8ccee634cfc8";
        String dogMars = "https://firebasestorage.googleapis.com/v0/b/all-language-translator-6bf59.appspot.com/o/dog_mars.png?alt=media&token=8dadcbb7-107c-4bfc-9f98-46cdcda11e9b";
        String dinosaurEating = "https://firebasestorage.googleapis.com/v0/b/all-language-translator-6bf59.appspot.com/o/dinosaur_eating.png?alt=media&token=0a03e519-4075-4921-8833-bb964c3ab110";
        String blackHolesEarth = "https://firebasestorage.googleapis.com/v0/b/all-language-translator-6bf59.appspot.com/o/black_holes_earth.png?alt=media&token=888aa305-3f5d-4d1a-91e8-124076e39b71";
        String astronautWaling = "https://firebasestorage.googleapis.com/v0/b/all-language-translator-6bf59.appspot.com/o/astronaut_walking.png?alt=media&token=d2462359-3434-4cb3-8a69-a910be89b298";
        String alienWalking = "https://firebasestorage.googleapis.com/v0/b/all-language-translator-6bf59.appspot.com/o/alien_walking.png?alt=media&token=26981307-126e-4d11-8545-4a07326cecad";
        String aiChatbot = "https://firebasestorage.googleapis.com/v0/b/all-language-translator-6bf59.appspot.com/o/ai_chatbot.png?alt=media&token=e967733a-5923-447f-96fa-ca4333a73ce9";

        ArrayList<PostImageModel> arrayList = new ArrayList<>();

        arrayList.add(new PostImageModel(profile, think, "Developer", "",
                "Think, detailed 4k realistic don't include humans\nNote: (App logo was made using \"Think\" AI)"));

        arrayList.add(new PostImageModel(profile, dogMars, "Developer", "",
                "Create an image of dog standing on the Mars"));

        arrayList.add(new PostImageModel(profile, personSaturn, "Developer", "",
                "A person standing on the Saturn Rings"));

        arrayList.add(new PostImageModel(profile, alienWalking, "Developer", "",
                "An Alien walking on the roads of Islamabad, Pakistan"));

        arrayList.add(new PostImageModel(profile, programmer, "Developer", "",
                "A programmer writing java and python code in single IDE"));

        arrayList.add(new PostImageModel(profile, aiChatbot, "Developer", "",
                "Photo of a AI ChatBot with human face"));

        arrayList.add(new PostImageModel(profile, dogRiding, "Developer", "",
                "Create an image of dog riding a bike"));

        arrayList.add(new PostImageModel(profile, moonYellow, "Developer", "",
                "Create a moon but with yellow color"));

        arrayList.add(new PostImageModel(profile, dinosaurEating, "Developer", "",
                "A big Dinosaur eating a human"));

        arrayList.add(new PostImageModel(profile, astronautWaling, "Developer", "",
                "An astronaut walking on the surface of Mars"));

        arrayList.add(new PostImageModel(profile, humansMars, "Developer", "",
                "Humans living on the Mars with big houses and big business buildings"));

        arrayList.add(new PostImageModel(profile, blackHolesEarth, "Developer", "",
                "create a picture of the black holes with earth side by side"));


        PostImageAdapter adapter = new PostImageAdapter(arrayList, getContext());
        LinearLayoutManager layoutManager = new LinearLayoutManager(getContext());

        binding.postRecycler.setAdapter(adapter);
        binding.postRecycler.setLayoutManager(layoutManager);

//
//        firebaseDatabase.getReference().child("Users")
//                .child("posts")
//                .addValueEventListener(new ValueEventListener() {
//                    @SuppressLint("NotifyDataSetChanged")
//                    @Override
//                    public void onDataChange(@NonNull DataSnapshot snapshot) {
//
//                        arrayList.clear();
//                        for (DataSnapshot dataSnapshot : snapshot.getChildren()){
//                            UsersModel usersModel = dataSnapshot.getValue(UsersModel.class);
//                            assert usersModel != null;
//                            usersModel.setPostId(dataSnapshot.getKey());
//                            arrayList.add(0, usersModel);
//
//                        }
//                        adapter.notifyDataSetChanged();
//
//                    }
//
//                    @Override
//                    public void onCancelled(@NonNull DatabaseError error) {
//
//                    }
//                });
        return binding.getRoot();
    }
}