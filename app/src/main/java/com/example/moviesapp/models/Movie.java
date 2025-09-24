package com.example.moviesapp.models;

import com.google.gson.annotations.SerializedName;

public class Movie {
    @SerializedName("Title")
    private String title;

    @SerializedName("Year")
    private String year;

    @SerializedName("Poster")
    private String poster;

    @SerializedName("imdbID")
    private String imdbID;

    @SerializedName("Genre")
    private String genre;

    @SerializedName("Plot")
    private String plot;

    @SerializedName("imdbRating")
    private String imdbRating;

    public String getTitle() { return title; }
    public String getYear() { return year; }
    public String getPoster() { return poster; }
    public String getImdbID() { return imdbID; }
    public String getGenre() { return genre; }
    public String getPlot() { return plot; }
    public String getImdbRating() { return imdbRating; }
}
