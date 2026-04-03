package com.unionsai.think.Models;

public class ProfileItemsModel {
    int profileIcon;
    String profileTitle;

    public ProfileItemsModel(int profileIcon, String profileTitle) {
        this.profileIcon = profileIcon;
        this.profileTitle = profileTitle;
    }

    public int getProfileIcon() {
        return profileIcon;
    }

    public void setProfileIcon(int profileIcon) {
        this.profileIcon = profileIcon;
    }

    public String getProfileTitle() {
        return profileTitle;
    }

    public void setProfileTitle(String profileTitle) {
        this.profileTitle = profileTitle;
    }
}
