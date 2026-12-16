// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.account;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class UserSettingsInterests implements Validable
{
    @SerializedName("about")
    private UserSettingsInterest about;
    @SerializedName("activities")
    private UserSettingsInterest activities;
    @SerializedName("books")
    private UserSettingsInterest books;
    @SerializedName("games")
    private UserSettingsInterest games;
    @SerializedName("interests")
    private UserSettingsInterest interests;
    @SerializedName("movies")
    private UserSettingsInterest movies;
    @SerializedName("music")
    private UserSettingsInterest music;
    @SerializedName("quotes")
    private UserSettingsInterest quotes;
    @SerializedName("tv")
    private UserSettingsInterest tv;
    
    public UserSettingsInterest getAbout() {
        return this.about;
    }
    
    public UserSettingsInterests setAbout(final UserSettingsInterest about) {
        this.about = about;
        return this;
    }
    
    public UserSettingsInterest getActivities() {
        return this.activities;
    }
    
    public UserSettingsInterests setActivities(final UserSettingsInterest activities) {
        this.activities = activities;
        return this;
    }
    
    public UserSettingsInterest getBooks() {
        return this.books;
    }
    
    public UserSettingsInterests setBooks(final UserSettingsInterest books) {
        this.books = books;
        return this;
    }
    
    public UserSettingsInterest getGames() {
        return this.games;
    }
    
    public UserSettingsInterests setGames(final UserSettingsInterest games) {
        this.games = games;
        return this;
    }
    
    public UserSettingsInterest getInterests() {
        return this.interests;
    }
    
    public UserSettingsInterests setInterests(final UserSettingsInterest interests) {
        this.interests = interests;
        return this;
    }
    
    public UserSettingsInterest getMovies() {
        return this.movies;
    }
    
    public UserSettingsInterests setMovies(final UserSettingsInterest movies) {
        this.movies = movies;
        return this;
    }
    
    public UserSettingsInterest getMusic() {
        return this.music;
    }
    
    public UserSettingsInterests setMusic(final UserSettingsInterest music) {
        this.music = music;
        return this;
    }
    
    public UserSettingsInterest getQuotes() {
        return this.quotes;
    }
    
    public UserSettingsInterests setQuotes(final UserSettingsInterest quotes) {
        this.quotes = quotes;
        return this;
    }
    
    public UserSettingsInterest getTv() {
        return this.tv;
    }
    
    public UserSettingsInterests setTv(final UserSettingsInterest tv) {
        this.tv = tv;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.movies, this.tv, this.books, this.music, this.activities, this.about, this.games, this.interests, this.quotes);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UserSettingsInterests userSettingsInterests = (UserSettingsInterests)o;
        return Objects.equals(this.movies, userSettingsInterests.movies) && Objects.equals(this.tv, userSettingsInterests.tv) && Objects.equals(this.books, userSettingsInterests.books) && Objects.equals(this.music, userSettingsInterests.music) && Objects.equals(this.activities, userSettingsInterests.activities) && Objects.equals(this.about, userSettingsInterests.about) && Objects.equals(this.games, userSettingsInterests.games) && Objects.equals(this.interests, userSettingsInterests.interests) && Objects.equals(this.quotes, userSettingsInterests.quotes);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("UserSettingsInterests{");
        sb.append("movies=").append(this.movies);
        sb.append(", tv=").append(this.tv);
        sb.append(", books=").append(this.books);
        sb.append(", music=").append(this.music);
        sb.append(", activities=").append(this.activities);
        sb.append(", about=").append(this.about);
        sb.append(", games=").append(this.games);
        sb.append(", interests=").append(this.interests);
        sb.append(", quotes=").append(this.quotes);
        sb.append('}');
        return sb.toString();
    }
}
