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
import com.unionsai.think.Models.PostImageModel;
import com.unionsai.think.Models.ProfileItemsModel;
import com.unionsai.think.Models.UsersModel;
import com.unionsai.think.R;
import com.unionsai.think.databinding.PostSampleBinding;

import java.util.ArrayList;
import java.util.Objects;

public class PostImageAdapter extends RecyclerView.Adapter<PostImageAdapter.viewHolder> {

    ArrayList<PostImageModel> arrayList;
    Context context;

    public PostImageAdapter(ArrayList<PostImageModel> arrayList, Context context) {
        this.arrayList = arrayList;
        this.context = context;
    }

    @NonNull
    @Override
    public viewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.post_sample, parent, false);
        return new viewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull viewHolder holder, int position) {
        PostImageModel postImageModel = arrayList.get(position);

        holder.binding.userName.setText(postImageModel.getUserName());
        holder.binding.timeTextView.setText(postImageModel.getDate());
        holder.binding.promptTextView.setText(postImageModel.getPrompt());

        Picasso.get()
                .load(postImageModel.getPostProfile())
                .placeholder(R.drawable.placeholder)
                .into(holder.binding.postProfile);

        Picasso.get()
                .load(postImageModel.getArtImage())
                .placeholder(R.drawable.loader2)
                .into(holder.binding.artImage);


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
