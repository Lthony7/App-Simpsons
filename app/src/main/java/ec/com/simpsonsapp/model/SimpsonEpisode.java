package ec.com.simpsonsapp.model;

import com.google.gson.annotations.SerializedName;

public class SimpsonEpisode {

    @SerializedName("title")
    private String title;

    @SerializedName("season")
    private int season;

    @SerializedName("episode")
    private int episodeNumber;

    @SerializedName("image")
    private String image;

    @SerializedName("synopsis")
    private String synopsis;

    public SimpsonEpisode() {
    }

    public SimpsonEpisode(String title, int season, int episodeNumber, String image, String synopsis) {
        this.title = title;
        this.season = season;
        this.episodeNumber = episodeNumber;
        this.image = image;
        this.synopsis = synopsis;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getSeason() {
        return season;
    }

    public void setSeason(int season) {
        this.season = season;
    }

    public int getEpisodeNumber() {
        return episodeNumber;
    }

    public void setEpisodeNumber(int episodeNumber) {
        this.episodeNumber = episodeNumber;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getSynopsis() {
        return synopsis;
    }

    public void setSynopsis(String synopsis) {
        this.synopsis = synopsis;
    }
}