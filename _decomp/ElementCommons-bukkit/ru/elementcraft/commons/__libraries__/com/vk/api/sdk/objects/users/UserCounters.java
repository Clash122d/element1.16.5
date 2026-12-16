// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class UserCounters implements Validable
{
    @SerializedName("albums")
    private Integer albums;
    @SerializedName("articles")
    private Integer articles;
    @SerializedName("audios")
    private Integer audios;
    @SerializedName("badges")
    private Integer badges;
    @SerializedName("clips")
    private Long clips;
    @SerializedName("clips_followers")
    private Long clipsFollowers;
    @SerializedName("clips_likes")
    private Long clipsLikes;
    @SerializedName("clips_views")
    private Long clipsViews;
    @SerializedName("followers")
    private Integer followers;
    @SerializedName("friends")
    private Integer friends;
    @SerializedName("friends_followers")
    private Integer friendsFollowers;
    @SerializedName("gifts")
    private Integer gifts;
    @SerializedName("groups")
    private Integer groups;
    @SerializedName("mutual_friends")
    private Integer mutualFriends;
    @SerializedName("new_photo_tags")
    private Integer newPhotoTags;
    @SerializedName("new_recognition_tags")
    private Integer newRecognitionTags;
    @SerializedName("notes")
    private Integer notes;
    @SerializedName("online_friends")
    private Integer onlineFriends;
    @SerializedName("pages")
    private Integer pages;
    @SerializedName("photos")
    private Integer photos;
    @SerializedName("podcasts")
    private Integer podcasts;
    @SerializedName("posts")
    private Integer posts;
    @SerializedName("subscriptions")
    private Integer subscriptions;
    @SerializedName("user_photos")
    private Integer userPhotos;
    @SerializedName("user_videos")
    private Integer userVideos;
    @SerializedName("video_playlists")
    private Integer videoPlaylists;
    @SerializedName("videos")
    private Integer videos;
    @SerializedName("videos_followers")
    private Long videosFollowers;
    @SerializedName("wishes")
    private Integer wishes;
    
    public Integer getAlbums() {
        return this.albums;
    }
    
    public UserCounters setAlbums(final Integer albums) {
        this.albums = albums;
        return this;
    }
    
    public Integer getArticles() {
        return this.articles;
    }
    
    public UserCounters setArticles(final Integer articles) {
        this.articles = articles;
        return this;
    }
    
    public Integer getAudios() {
        return this.audios;
    }
    
    public UserCounters setAudios(final Integer audios) {
        this.audios = audios;
        return this;
    }
    
    public Integer getBadges() {
        return this.badges;
    }
    
    public UserCounters setBadges(final Integer badges) {
        this.badges = badges;
        return this;
    }
    
    public Long getClips() {
        return this.clips;
    }
    
    public UserCounters setClips(final Long clips) {
        this.clips = clips;
        return this;
    }
    
    public Long getClipsFollowers() {
        return this.clipsFollowers;
    }
    
    public UserCounters setClipsFollowers(final Long clipsFollowers) {
        this.clipsFollowers = clipsFollowers;
        return this;
    }
    
    public Long getClipsLikes() {
        return this.clipsLikes;
    }
    
    public UserCounters setClipsLikes(final Long clipsLikes) {
        this.clipsLikes = clipsLikes;
        return this;
    }
    
    public Long getClipsViews() {
        return this.clipsViews;
    }
    
    public UserCounters setClipsViews(final Long clipsViews) {
        this.clipsViews = clipsViews;
        return this;
    }
    
    public Integer getFollowers() {
        return this.followers;
    }
    
    public UserCounters setFollowers(final Integer followers) {
        this.followers = followers;
        return this;
    }
    
    public Integer getFriends() {
        return this.friends;
    }
    
    public UserCounters setFriends(final Integer friends) {
        this.friends = friends;
        return this;
    }
    
    public Integer getFriendsFollowers() {
        return this.friendsFollowers;
    }
    
    public UserCounters setFriendsFollowers(final Integer friendsFollowers) {
        this.friendsFollowers = friendsFollowers;
        return this;
    }
    
    public Integer getGifts() {
        return this.gifts;
    }
    
    public UserCounters setGifts(final Integer gifts) {
        this.gifts = gifts;
        return this;
    }
    
    public Integer getGroups() {
        return this.groups;
    }
    
    public UserCounters setGroups(final Integer groups) {
        this.groups = groups;
        return this;
    }
    
    public Integer getMutualFriends() {
        return this.mutualFriends;
    }
    
    public UserCounters setMutualFriends(final Integer mutualFriends) {
        this.mutualFriends = mutualFriends;
        return this;
    }
    
    public Integer getNewPhotoTags() {
        return this.newPhotoTags;
    }
    
    public UserCounters setNewPhotoTags(final Integer newPhotoTags) {
        this.newPhotoTags = newPhotoTags;
        return this;
    }
    
    public Integer getNewRecognitionTags() {
        return this.newRecognitionTags;
    }
    
    public UserCounters setNewRecognitionTags(final Integer newRecognitionTags) {
        this.newRecognitionTags = newRecognitionTags;
        return this;
    }
    
    public Integer getNotes() {
        return this.notes;
    }
    
    public UserCounters setNotes(final Integer notes) {
        this.notes = notes;
        return this;
    }
    
    public Integer getOnlineFriends() {
        return this.onlineFriends;
    }
    
    public UserCounters setOnlineFriends(final Integer onlineFriends) {
        this.onlineFriends = onlineFriends;
        return this;
    }
    
    public Integer getPages() {
        return this.pages;
    }
    
    public UserCounters setPages(final Integer pages) {
        this.pages = pages;
        return this;
    }
    
    public Integer getPhotos() {
        return this.photos;
    }
    
    public UserCounters setPhotos(final Integer photos) {
        this.photos = photos;
        return this;
    }
    
    public Integer getPodcasts() {
        return this.podcasts;
    }
    
    public UserCounters setPodcasts(final Integer podcasts) {
        this.podcasts = podcasts;
        return this;
    }
    
    public Integer getPosts() {
        return this.posts;
    }
    
    public UserCounters setPosts(final Integer posts) {
        this.posts = posts;
        return this;
    }
    
    public Integer getSubscriptions() {
        return this.subscriptions;
    }
    
    public UserCounters setSubscriptions(final Integer subscriptions) {
        this.subscriptions = subscriptions;
        return this;
    }
    
    public Integer getUserPhotos() {
        return this.userPhotos;
    }
    
    public UserCounters setUserPhotos(final Integer userPhotos) {
        this.userPhotos = userPhotos;
        return this;
    }
    
    public Integer getUserVideos() {
        return this.userVideos;
    }
    
    public UserCounters setUserVideos(final Integer userVideos) {
        this.userVideos = userVideos;
        return this;
    }
    
    public Integer getVideoPlaylists() {
        return this.videoPlaylists;
    }
    
    public UserCounters setVideoPlaylists(final Integer videoPlaylists) {
        this.videoPlaylists = videoPlaylists;
        return this;
    }
    
    public Integer getVideos() {
        return this.videos;
    }
    
    public UserCounters setVideos(final Integer videos) {
        this.videos = videos;
        return this;
    }
    
    public Long getVideosFollowers() {
        return this.videosFollowers;
    }
    
    public UserCounters setVideosFollowers(final Long videosFollowers) {
        this.videosFollowers = videosFollowers;
        return this;
    }
    
    public Integer getWishes() {
        return this.wishes;
    }
    
    public UserCounters setWishes(final Integer wishes) {
        this.wishes = wishes;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.albums, this.subscriptions, this.videosFollowers, this.notes, this.clips, this.newRecognitionTags, this.videos, this.photos, this.posts, this.videoPlaylists, this.clipsViews, this.pages, this.wishes, this.gifts, this.userVideos, this.clipsLikes, this.groups, this.mutualFriends, this.friends, this.badges, this.userPhotos, this.newPhotoTags, this.onlineFriends, this.followers, this.podcasts, this.audios, this.articles, this.friendsFollowers, this.clipsFollowers);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UserCounters userCounters = (UserCounters)o;
        return Objects.equals(this.albums, userCounters.albums) && Objects.equals(this.subscriptions, userCounters.subscriptions) && Objects.equals(this.notes, userCounters.notes) && Objects.equals(this.clips, userCounters.clips) && Objects.equals(this.userVideos, userCounters.userVideos) && Objects.equals(this.videos, userCounters.videos) && Objects.equals(this.newRecognitionTags, userCounters.newRecognitionTags) && Objects.equals(this.photos, userCounters.photos) && Objects.equals(this.posts, userCounters.posts) && Objects.equals(this.clipsLikes, userCounters.clipsLikes) && Objects.equals(this.videoPlaylists, userCounters.videoPlaylists) && Objects.equals(this.pages, userCounters.pages) && Objects.equals(this.videosFollowers, userCounters.videosFollowers) && Objects.equals(this.wishes, userCounters.wishes) && Objects.equals(this.friendsFollowers, userCounters.friendsFollowers) && Objects.equals(this.gifts, userCounters.gifts) && Objects.equals(this.onlineFriends, userCounters.onlineFriends) && Objects.equals(this.clipsViews, userCounters.clipsViews) && Objects.equals(this.groups, userCounters.groups) && Objects.equals(this.newPhotoTags, userCounters.newPhotoTags) && Objects.equals(this.friends, userCounters.friends) && Objects.equals(this.badges, userCounters.badges) && Objects.equals(this.userPhotos, userCounters.userPhotos) && Objects.equals(this.followers, userCounters.followers) && Objects.equals(this.podcasts, userCounters.podcasts) && Objects.equals(this.audios, userCounters.audios) && Objects.equals(this.mutualFriends, userCounters.mutualFriends) && Objects.equals(this.clipsFollowers, userCounters.clipsFollowers) && Objects.equals(this.articles, userCounters.articles);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("UserCounters{");
        sb.append("albums=").append(this.albums);
        sb.append(", subscriptions=").append(this.subscriptions);
        sb.append(", notes=").append(this.notes);
        sb.append(", clips=").append(this.clips);
        sb.append(", userVideos=").append(this.userVideos);
        sb.append(", videos=").append(this.videos);
        sb.append(", newRecognitionTags=").append(this.newRecognitionTags);
        sb.append(", photos=").append(this.photos);
        sb.append(", posts=").append(this.posts);
        sb.append(", clipsLikes=").append(this.clipsLikes);
        sb.append(", videoPlaylists=").append(this.videoPlaylists);
        sb.append(", pages=").append(this.pages);
        sb.append(", videosFollowers=").append(this.videosFollowers);
        sb.append(", wishes=").append(this.wishes);
        sb.append(", friendsFollowers=").append(this.friendsFollowers);
        sb.append(", gifts=").append(this.gifts);
        sb.append(", onlineFriends=").append(this.onlineFriends);
        sb.append(", clipsViews=").append(this.clipsViews);
        sb.append(", groups=").append(this.groups);
        sb.append(", newPhotoTags=").append(this.newPhotoTags);
        sb.append(", friends=").append(this.friends);
        sb.append(", badges=").append(this.badges);
        sb.append(", userPhotos=").append(this.userPhotos);
        sb.append(", followers=").append(this.followers);
        sb.append(", podcasts=").append(this.podcasts);
        sb.append(", audios=").append(this.audios);
        sb.append(", mutualFriends=").append(this.mutualFriends);
        sb.append(", clipsFollowers=").append(this.clipsFollowers);
        sb.append(", articles=").append(this.articles);
        sb.append('}');
        return sb.toString();
    }
}
