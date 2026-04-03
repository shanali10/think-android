package com.unionsai.think.Models;

public class PostImageModel {

    String postProfile, artImage, userName, date, prompt;

    public PostImageModel(String postProfile, String artImage, String userName, String date, String prompt) {
        this.postProfile = postProfile;
        this.artImage = artImage;
        this.userName = userName;
        this.date = date;
        this.prompt = prompt;
    }

    public PostImageModel() {
    }

    public String getPostProfile() {
        return postProfile;
    }

    public void setPostProfile(String postProfile) {
        this.postProfile = postProfile;
    }

    public String getArtImage() {
        return artImage;
    }

    public void setArtImage(String artImage) {
        this.artImage = artImage;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getPrompt() {
        return prompt;
    }

    public void setPrompt(String prompt) {
        this.prompt = prompt;
    }
}
