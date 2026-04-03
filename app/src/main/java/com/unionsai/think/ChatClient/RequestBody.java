package com.unionsai.think.ChatClient;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class RequestBody {
    @SerializedName("model")
    public final String model;

    @SerializedName("prompt")
    public final String prompt;
    @SerializedName("size")
    public final String size;

    @SerializedName("quality")
    public final String quality;


    public RequestBody(String model, String prompt, String size, String quality) {
        this.model = model;
        this.prompt = prompt;
        this.size = size;
        this.quality = quality;
    }
}
