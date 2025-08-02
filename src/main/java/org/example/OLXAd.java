package org.example;

public class OLXAd {
    private String title;
    private String price;
    private String link;
    private String location;
    private String date;

    public OLXAd() {}

    public OLXAd(String title, String price, String link, String location, String date) {
        this.title = title;
        this.price = price;
        this.link = link;
        this.location = location;
        this.date = date;
    }

    // Getters and Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getPrice() { return price; }
    public void setPrice(String price) { this.price = price; }

    public String getLink() { return link; }
    public void setLink(String link) { this.link = link; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
} 