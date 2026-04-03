package com.unionsai.think.Models;

public class UsersModel {
    String name;
    String email;
    String password;
    String address;
    String profilePhoto;
    String userPrompt;
    long time;
    int numberOfArts;
    int totalArts;
    String artUrl;

    public int getTotalArts() {
        return totalArts;
    }

    public void setTotalArts(int totalArts) {
        this.totalArts = totalArts;
    }

    String postedBy;
    String postId;

    public String getPostId() {
        return postId;
    }

    public void setPostId(String postId) {
        this.postId = postId;
    }

    public String getPostedBy() {
        return postedBy;
    }

    public void setPostedBy(String postedBy) {
        this.postedBy = postedBy;
    }

    public UsersModel(String name, String email, String password, String address, int numberOfArts) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.address = address;
        this.numberOfArts = numberOfArts;
    }

    public String getUserPrompt() {
        return userPrompt;
    }

    public void setUserPrompt(String userPrompt) {
        this.userPrompt = userPrompt;
    }

    public long getTime() {
        return time;
    }

    public void setTime(long time) {
        this.time = time;
    }

    public int getNumberOfArts() {
        return numberOfArts;
    }

    public void setNumberOfArts(int numberOfArts) {
        this.numberOfArts = numberOfArts;
    }

    public String getArtUrl() {
        return artUrl;
    }

    public void setArtUrl(String artUrl) {
        this.artUrl = artUrl;
    }

    public String getProfilePhoto() {
        return profilePhoto;
    }

    public void setProfilePhoto(String profilePhoto) {
        this.profilePhoto = profilePhoto;
    }


    public UsersModel(String name, String email, String password, String address) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.address = address;
    }

    public UsersModel() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
