// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class VideoFull extends Video implements Validable
{
    @SerializedName("episodes")
    private List<Episode> episodes;
    @SerializedName("files")
    private VideoFiles files;
    @SerializedName("live_settings")
    private LiveSettings liveSettings;
    @SerializedName("trailer")
    private VideoFiles trailer;
    
    public List<Episode> getEpisodes() {
        return this.episodes;
    }
    
    public VideoFull setEpisodes(final List<Episode> episodes) {
        this.episodes = episodes;
        return this;
    }
    
    public VideoFiles getFiles() {
        return this.files;
    }
    
    public VideoFull setFiles(final VideoFiles files) {
        this.files = files;
        return this;
    }
    
    public LiveSettings getLiveSettings() {
        return this.liveSettings;
    }
    
    public VideoFull setLiveSettings(final LiveSettings liveSettings) {
        this.liveSettings = liveSettings;
        return this;
    }
    
    public VideoFiles getTrailer() {
        return this.trailer;
    }
    
    public VideoFull setTrailer(final VideoFiles trailer) {
        this.trailer = trailer;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.trailer, this.files, this.liveSettings, this.episodes);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final VideoFull videoFull = (VideoFull)o;
        return Objects.equals(this.trailer, videoFull.trailer) && Objects.equals(this.files, videoFull.files) && Objects.equals(this.liveSettings, videoFull.liveSettings) && Objects.equals(this.episodes, videoFull.episodes);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("VideoFull{");
        sb.append("trailer=").append(this.trailer);
        sb.append(", files=").append(this.files);
        sb.append(", liveSettings=").append(this.liveSettings);
        sb.append(", episodes=").append(this.episodes);
        sb.append('}');
        return sb.toString();
    }
}
