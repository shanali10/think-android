package com.unionsai.think.Adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.github.marlonlom.utilities.timeago.TimeAgo;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.squareup.picasso.Picasso;
import com.unionsai.think.Models.UsersModel;
import com.unionsai.think.R;
import com.unionsai.think.databinding.PostSampleBinding;

import java.util.ArrayList;
import java.util.Objects;

public class MyArtAdapter extends RecyclerView.Adapter<MyArtAdapter.viewHolder>{

    ArrayList<UsersModel> arrayList;
    Context context;

    public MyArtAdapter(ArrayList<UsersModel> arrayList, Context context) {
        this.arrayList = arrayList;
        this.context = context;
    }

    @NonNull
    @Override
    public MyArtAdapter.viewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.post_sample, parent, false);
        return new viewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull viewHolder holder, int position) {
        UsersModel model = arrayList.get(position);

        String time = TimeAgo.using(model.getTime());
        holder.binding.timeTextView.setText(time);
        holder.binding.promptTextView.setText(model.getUserPrompt());
        Picasso.get()
                .load(model.getArtUrl())
                .placeholder(R.drawable.placeholder)
                .into(holder.binding.artImage);

        FirebaseDatabase.getInstance().getReference().child("Users")
                .child(Objects.requireNonNull(FirebaseAuth.getInstance().getUid()))
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        UsersModel model1 = snapshot.getValue(UsersModel.class);
                        if (snapshot.exists()){
                            assert model1 != null;
                            Picasso.get()
                                    .load(model1.getProfilePhoto())
                                    .placeholder(R.drawable.placeholder)
                                    .into(holder.binding.postProfile);

                            holder.binding.userName.setText(model1.getName());
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {

                    }
                });
    }


    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    public class viewHolder extends RecyclerView.ViewHolder {

        PostSampleBinding binding;
        public viewHolder(@NonNull View itemView) {
            super(itemView);

            binding = PostSampleBinding.bind(itemView);
        }
    }
}
