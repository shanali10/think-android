package com.unionsai.think.Adapters;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.unionsai.think.Activities.SignInActivity;
import com.unionsai.think.Models.ProfileItemsModel;
import com.unionsai.think.R;
import com.unionsai.think.databinding.ProfileSampleBinding;

import java.util.ArrayList;

public class ProfileItemsAdapter extends RecyclerView.Adapter<ProfileItemsAdapter.viewHolder> {

    ArrayList<ProfileItemsModel> arrayList;
    Context context;
    String appName = "Open Chat GPT 4 - Powered by ChatGPT App";

    public ProfileItemsAdapter(ArrayList<ProfileItemsModel> arrayList, Context context) {
        this.arrayList = arrayList;
        this.context = context;
    }

    @NonNull
    @Override
    public viewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.profile_sample, parent, false);
        return new viewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull viewHolder holder, int position) {
        ProfileItemsModel model = arrayList.get(position);
        holder.binding.profileIcon.setImageResource(model.getProfileIcon());
        holder.binding.profileTitle.setText(model.getProfileTitle());

        FirebaseUser firebaseUser;
        firebaseUser = FirebaseAuth.getInstance().getCurrentUser();

        holder.binding.profileBg.setOnClickListener(v -> {
            switch (position) {
                case 0:
                case 4:
                    String rateUs = "https://play.google.com/store/apps/details?id=com.unionsai.think";
                    Uri uri = Uri.parse(rateUs);
                    Intent intent = new Intent(Intent.ACTION_VIEW, uri);
                    context.startActivity(intent);
                    break;

                case 1:
                    String privacyPolicy = "https://unionsaishan.blogspot.com/2023/04/think-privacy-policy.html";
                    Uri uri1 = Uri.parse(privacyPolicy);
                    Intent intent1 = new Intent(Intent.ACTION_VIEW, uri1);
                    context.startActivity(intent1);
                    break;

                case 2:
                    String data = "Download \n\n" + appName + "\n" +
                            "https://play.google.com/store/apps/details?id=com.unionsai.think";

                    Intent intent2 = new Intent();
                    intent2.setAction(Intent.ACTION_SEND);
                    intent2.setType("text/plain");
                    intent2.putExtra(Intent.EXTRA_TEXT, data);
                    context.startActivity(intent2);
                    break;

                case 3:
                    String[] emailAddresses = {"contactunions@gmail.com"};

                    Intent intent3 = new Intent(Intent.ACTION_SEND);
                    intent3.setType("message/rfc822");
                    intent3.putExtra(Intent.EXTRA_EMAIL, emailAddresses);
                    intent3.setPackage("com.google.android.gm");

                    context.startActivity(intent3);

                    break;

                case 5:
                    if (firebaseUser != null) {
                        FirebaseAuth.getInstance().signOut();
                        Intent intent5 = new Intent(context, SignInActivity.class);
                        context.startActivity(intent5);

                        Toast.makeText(context, "Logout Successfully!", Toast.LENGTH_SHORT).show();
                    }
                    break;

                case 6:
                    if (firebaseUser != null){
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setTitle("Confirm Deletion")
                                .setMessage("Are you sure you want to delete your account?")
                                .setPositiveButton("Delete", new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialogInterface, int i) {
                                        // User confirmed deletion, so delete account
                                        firebaseUser.delete()
                                                .addOnCompleteListener(new OnCompleteListener<Void>() {
                                                    @Override
                                                    public void onComplete(@NonNull Task<Void> task) {
                                                        if (task.isSuccessful()) {
                                                            // User account deleted successfully
                                                            Toast.makeText(context, "Account Deleted Successfully", Toast.LENGTH_SHORT).show();
                                                            Intent intent6 = new Intent(context, SignInActivity.class);
                                                            context.startActivity(intent6);
                                                        } else {
                                                            // Failed to delete user account
                                                            Toast.makeText(context, "Some error occurred while deleting your account", Toast.LENGTH_SHORT).show();
                                                        }
                                                    }
                                                });
                                    }
                                })
                                .setNegativeButton("Cancel", null)
                                .show();
                    }
                    break;
            }
        });
    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    public class viewHolder extends RecyclerView.ViewHolder {

        ProfileSampleBinding binding;

        public viewHolder(@NonNull View itemView) {
            super(itemView);

            binding = ProfileSampleBinding.bind(itemView);
        }
    }
}
