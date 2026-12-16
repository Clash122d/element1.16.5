// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class CountersGroup implements Validable
{
    @SerializedName("addresses")
    private Integer addresses;
    @SerializedName("albums")
    private Integer albums;
    @SerializedName("articles")
    private Integer articles;
    @SerializedName("audio_playlists")
    private Integer audioPlaylists;
    @SerializedName("audios")
    private Integer audios;
    @SerializedName("clips")
    private Long clips;
    @SerializedName("clips_followers")
    private Long clipsFollowers;
    @SerializedName("clips_likes")
    private Long clipsLikes;
    @SerializedName("clips_views")
    private Long clipsViews;
    @SerializedName("docs")
    private Integer docs;
    @SerializedName("market")
    private Integer market;
    @SerializedName("market_services")
    private Integer marketServices;
    @SerializedName("narratives")
    private Integer narratives;
    @SerializedName("photos")
    private Integer photos;
    @SerializedName("podcasts")
    private Integer podcasts;
    @SerializedName("topics")
    private Integer topics;
    @SerializedName("video_playlists")
    private Integer videoPlaylists;
    @SerializedName("videos")
    private Integer videos;
    @SerializedName("videos_followers")
    private Long videosFollowers;
    
    public Integer getAddresses() {
        return this.addresses;
    }
    
    public CountersGroup setAddresses(final Integer addresses) {
        this.addresses = addresses;
        return this;
    }
    
    public Integer getAlbums() {
        return this.albums;
    }
    
    public CountersGroup setAlbums(final Integer albums) {
        this.albums = albums;
        return this;
    }
    
    public Integer getArticles() {
        return this.articles;
    }
    
    public CountersGroup setArticles(final Integer articles) {
        this.articles = articles;
        return this;
    }
    
    public Integer getAudioPlaylists() {
        return this.audioPlaylists;
    }
    
    public CountersGroup setAudioPlaylists(final Integer audioPlaylists) {
        this.audioPlaylists = audioPlaylists;
        return this;
    }
    
    public Integer getAudios() {
        return this.audios;
    }
    
    public CountersGroup setAudios(final Integer audios) {
        this.audios = audios;
        return this;
    }
    
    public Long getClips() {
        return this.clips;
    }
    
    public CountersGroup setClips(final Long clips) {
        this.clips = clips;
        return this;
    }
    
    public Long getClipsFollowers() {
        return this.clipsFollowers;
    }
    
    public CountersGroup setClipsFollowers(final Long clipsFollowers) {
        this.clipsFollowers = clipsFollowers;
        return this;
    }
    
    public Long getClipsLikes() {
        return this.clipsLikes;
    }
    
    public CountersGroup setClipsLikes(final Long clipsLikes) {
        this.clipsLikes = clipsLikes;
        return this;
    }
    
    public Long getClipsViews() {
        return this.clipsViews;
    }
    
    public CountersGroup setClipsViews(final Long clipsViews) {
        this.clipsViews = clipsViews;
        return this;
    }
    
    public Integer getDocs() {
        return this.docs;
    }
    
    public CountersGroup setDocs(final Integer docs) {
        this.docs = docs;
        return this;
    }
    
    public Integer getMarket() {
        return this.market;
    }
    
    public CountersGroup setMarket(final Integer market) {
        this.market = market;
        return this;
    }
    
    public Integer getMarketServices() {
        return this.marketServices;
    }
    
    public CountersGroup setMarketServices(final Integer marketServices) {
        this.marketServices = marketServices;
        return this;
    }
    
    public Integer getNarratives() {
        return this.narratives;
    }
    
    public CountersGroup setNarratives(final Integer narratives) {
        this.narratives = narratives;
        return this;
    }
    
    public Integer getPhotos() {
        return this.photos;
    }
    
    public CountersGroup setPhotos(final Integer photos) {
        this.photos = photos;
        return this;
    }
    
    public Integer getPodcasts() {
        return this.podcasts;
    }
    
    public CountersGroup setPodcasts(final Integer podcasts) {
        this.podcasts = podcasts;
        return this;
    }
    
    public Integer getTopics() {
        return this.topics;
    }
    
    public CountersGroup setTopics(final Integer topics) {
        this.topics = topics;
        return this;
    }
    
    public Integer getVideoPlaylists() {
        return this.videoPlaylists;
    }
    
    public CountersGroup setVideoPlaylists(final Integer videoPlaylists) {
        this.videoPlaylists = videoPlaylists;
        return this;
    }
    
    public Integer getVideos() {
        return this.videos;
    }
    
    public CountersGroup setVideos(final Integer videos) {
        this.videos = videos;
        return this;
    }
    
    public Long getVideosFollowers() {
        return this.videosFollowers;
    }
    
    public CountersGroup setVideosFollowers(final Long videosFollowers) {
        this.videosFollowers = videosFollowers;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.clipsLikes, this.addresses, this.albums, this.narratives, this.videosFollowers, this.clips, this.topics, this.marketServices, this.videos, this.photos, this.videoPlaylists, this.clipsViews, this.market, this.podcasts, this.docs, this.audios, this.audioPlaylists, this.articles, this.clipsFollowers);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CountersGroup countersGroup = (CountersGroup)o;
        return Objects.equals(this.addresses, countersGroup.addresses) && Objects.equals(this.albums, countersGroup.albums) && Objects.equals(this.narratives, countersGroup.narratives) && Objects.equals(this.clips, countersGroup.clips) && Objects.equals(this.topics, countersGroup.topics) && Objects.equals(this.audioPlaylists, countersGroup.audioPlaylists) && Objects.equals(this.clipsViews, countersGroup.clipsViews) && Objects.equals(this.videos, countersGroup.videos) && Objects.equals(this.marketServices, countersGroup.marketServices) && Objects.equals(this.photos, countersGroup.photos) && Objects.equals(this.clipsLikes, countersGroup.clipsLikes) && Objects.equals(this.videoPlaylists, countersGroup.videoPlaylists) && Objects.equals(this.market, countersGroup.market) && Objects.equals(this.podcasts, countersGroup.podcasts) && Objects.equals(this.docs, countersGroup.docs) && Objects.equals(this.videosFollowers, countersGroup.videosFollowers) && Objects.equals(this.audios, countersGroup.audios) && Objects.equals(this.clipsFollowers, countersGroup.clipsFollowers) && Objects.equals(this.articles, countersGroup.articles);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("CountersGroup{");
        sb.append("addresses=").append(this.addresses);
        sb.append(", albums=").append(this.albums);
        sb.append(", narratives=").append(this.narratives);
        sb.append(", clips=").append(this.clips);
        sb.append(", topics=").append(this.topics);
        sb.append(", audioPlaylists=").append(this.audioPlaylists);
        sb.append(", clipsViews=").append(this.clipsViews);
        sb.append(", videos=").append(this.videos);
        sb.append(", marketServices=").append(this.marketServices);
        sb.append(", photos=").append(this.photos);
        sb.append(", clipsLikes=").append(this.clipsLikes);
        sb.append(", videoPlaylists=").append(this.videoPlaylists);
        sb.append(", market=").append(this.market);
        sb.append(", podcasts=").append(this.podcasts);
        sb.append(", docs=").append(this.docs);
        sb.append(", videosFollowers=").append(this.videosFollowers);
        sb.append(", audios=").append(this.audios);
        sb.append(", clipsFollowers=").append(this.clipsFollowers);
        sb.append(", articles=").append(this.articles);
        sb.append('}');
        return sb.toString();
    }
}
