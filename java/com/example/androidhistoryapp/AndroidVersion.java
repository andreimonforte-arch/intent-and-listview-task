package com.example.androidhistoryapp; // Palitan ayon sa package name mo

public class AndroidVersion {
    private String name;
    private String shortDesc;
    private String fullDesc;
    private int imageResourceId;

    public AndroidVersion(String name, String shortDesc, String fullDesc, int imageResourceId) {
        this.name = name;
        this.shortDesc = shortDesc;
        this.fullDesc = fullDesc;
        this.imageResourceId = imageResourceId;
    }

    public String getName() { return name; }
    public String getShortDesc() { return shortDesc; }
    public String getFullDesc() { return fullDesc; }
    public int getImageResourceId() { return imageResourceId; }
}