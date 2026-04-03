package com.unionsai.think.Adapters;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;

import com.aemerse.iap.DataWrappers;
import com.aemerse.iap.IapConnector;
import com.aemerse.iap.PurchaseServiceListener;
import com.unionsai.think.Models.CreditsModel;
import com.unionsai.think.R;
import com.unionsai.think.databinding.CreditsSampleBinding;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class CreditsAdapter extends RecyclerView.Adapter<CreditsAdapter.viewHolder>{

    ArrayList<CreditsModel> arrayList;
    Context context;

    MutableLiveData<Boolean> isBillingClientConnected  = new MutableLiveData<>();
    SharedPreferences sharedPreferences;
    SharedPreferences.Editor editor;
    int credits;

    public CreditsAdapter(ArrayList<CreditsModel> arrayList, Context context) {
        this.arrayList = arrayList;
        this.context = context;
    }

    @NonNull
    @Override
    public viewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.credits_sample, parent, false);
        return new viewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull viewHolder holder, int position) {
        CreditsModel model = arrayList.get(position);
        holder.binding.creditsNumber.setText(model.getCreditsNumber());
        holder.binding.creditsPrice.setText(model.getCreditsPrice());
        holder.binding.cutPrice.setText(model.getCreditsCutPrice());

        if (model.getCreditsNumber().equals("")){
            holder.binding.cutView.setVisibility(View.INVISIBLE);
        }

        sharedPreferences = context.getSharedPreferences("items", Context.MODE_PRIVATE);
        editor = sharedPreferences.edit();
        credits = sharedPreferences.getInt("credits", 0);

        isBillingClientConnected.setValue(false);
        List<String> nonConsumablesList = Collections.singletonList("lifetime");
        List<String> consumablesList = Arrays.asList("think_fifty", "think_100", "think_500", "think_1000");
        List<String> subsList = Collections.singletonList("subscription");

        IapConnector iapConnector = new IapConnector(
                context,
                nonConsumablesList,
                consumablesList,
                subsList,
                "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAkLJfOeptoyT980oU5NyRH6vZ7mi74mm4JHcvEkU8278oip9rK24XipxIhy0gBc/krChC4T7S3f2iJupXvNX6wmQa99VY2weVOjJzcjr1ZPj+2Tv6jdwCfDQm+DEYVlG1xGY3yLgt9CWQIfhJLNgLYNf+OdsDUANTOSaFKMYyl8OeRy7UfIheeNtTC3d14KR8LpebNgdYxuQzhKgN3jJ3VLfBFdU9Rq8q/D6/fjF+5wTCd1diIRermr4Z/DhBPOfMM6F3GxlnR/b+fxAIRCP4VHPxU8GxVcmZEO1yCSKO+E3tNi1XbIxAjB1paopioJSC+gKKZluBTvpiYVQ9Pchj4wIDAQAB",
                true
        );

        iapConnector.addBillingClientConnectionListener((status, billingResponseCode) -> {
            Log.d("KSA", "This is the status: "+status+" and response code is: "+billingResponseCode);
            isBillingClientConnected.setValue(status);
        });

        iapConnector.addPurchaseListener(new PurchaseServiceListener() {
            public void onPricesUpdated(@NotNull Map iapKeyPrices) {

            }

            public void onProductPurchased(@NonNull DataWrappers.PurchaseInfo purchaseInfo) {
                switch (purchaseInfo.getSku()) {
                    case "think_fifty":
                        credits += 50;
                        editor.putInt("credits", credits);
                        editor.apply();
                        Toast.makeText(context, "50 credits added to your account", Toast.LENGTH_SHORT).show();

                        break;
                    case "think_100":
                        credits += 100;
                        editor.putInt("credits", credits);
                        editor.apply();
                        Toast.makeText(context, "100 credits added to your account", Toast.LENGTH_SHORT).show();

                        break;
                    case "think_500":
                        credits += 500;
                        editor.putInt("credits", credits);
                        editor.apply();
                        Toast.makeText(context, "500 credits added to your account", Toast.LENGTH_SHORT).show();

                        break;
                    case "think_1000":
                        credits += 1000;
                        editor.putInt("credits", credits);
                        editor.apply();
                        Toast.makeText(context, "1000 credits added to your account", Toast.LENGTH_SHORT).show();
                        break;
                }
            }

            public void onProductRestored(@NonNull DataWrappers.PurchaseInfo purchaseInfo) {

            }
        });

        holder.binding.buyBtn.setOnClickListener(v ->{
            switch (position){
                case 0:
                    iapConnector.purchase((Activity) context, "think_fifty");
                    break;
                case 1:
                    iapConnector.purchase((Activity) context, "think_100");
                    break;

                case 2:
                    iapConnector.purchase((Activity) context, "think_500");
                    break;

                case 3:
                    iapConnector.purchase((Activity) context, "think_1000");
                    break;
            }
        });
    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    public class viewHolder extends RecyclerView.ViewHolder {
        CreditsSampleBinding binding;

        public viewHolder(@NonNull View itemView) {
            super(itemView);
            binding = CreditsSampleBinding.bind(itemView);
        }
    }
}
