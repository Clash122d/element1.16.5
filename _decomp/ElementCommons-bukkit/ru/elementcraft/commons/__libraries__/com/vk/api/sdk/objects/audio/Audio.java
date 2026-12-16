// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.audio;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Audio implements Validable
{
    @SerializedName("access_key")
    private String accessKey;
    @SerializedName("album_id")
    private Integer albumId;
    @SerializedName("artist")
    @Required
    private String artist;
    @SerializedName("date")
    private Integer date;
    @SerializedName("duration")
    @Required
    private Integer duration;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("owner_id")
    @Required
    private Long ownerId;
    @SerializedName("performer")
    private String performer;
    @SerializedName("stream_duration")
    private Integer streamDuration;
    @SerializedName("title")
    @Required
    private String title;
    @SerializedName("url")
    private URI url;
    
    public String getAccessKey() {
        return this.accessKey;
    }
    
    public Audio setAccessKey(final String accessKey) {
        this.accessKey = accessKey;
        return this;
    }
    
    public Integer getAlbumId() {
        return this.albumId;
    }
    
    public Audio setAlbumId(final Integer albumId) {
        this.albumId = albumId;
        return this;
    }
    
    public String getArtist() {
        return this.artist;
    }
    
    public Audio setArtist(final String artist) {
        this.artist = artist;
        return this;
    }
    
    public Integer getDate() {
        return this.date;
    }
    
    public Audio setDate(final Integer date) {
        this.date = date;
        return this;
    }
    
    public Integer getDuration() {
        return this.duration;
    }
    
    public Audio setDuration(final Integer duration) {
        this.duration = duration;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public Audio setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public Audio setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public String getPerformer() {
        return this.performer;
    }
    
    public Audio setPerformer(final String performer) {
        this.performer = performer;
        return this;
    }
    
    public Integer getStreamDuration() {
        return this.streamDuration;
    }
    
    public Audio setStreamDuration(final Integer streamDuration) {
        this.streamDuration = streamDuration;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public Audio setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    public URI getUrl() {
        return this.url;
    }
    
    public Audio setUrl(final URI url) {
        this.url = url;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.duration, this.performer, this.artist, this.accessKey, this.streamDuration, this.albumId, this.id, this.ownerId, this.title, this.url);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Audio audio = (Audio)o;
        return Objects.equals(this.date, audio.date) && Objects.equals(this.duration, audio.duration) && Objects.equals(this.performer, audio.performer) && Objects.equals(this.artist, audio.artist) && Objects.equals(this.ownerId, audio.ownerId) && Objects.equals(this.streamDuration, audio.streamDuration) && Objects.equals(this.accessKey, audio.accessKey) && Objects.equals(this.albumId, audio.albumId) && Objects.equals(this.id, audio.id) && Objects.equals(this.title, audio.title) && Objects.equals(this.url, audio.url);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Audio{");
        sb.append("date=").append(this.date);
        sb.append(", duration=").append(this.duration);
        sb.append(", performer='").append(this.performer).append("'");
        sb.append(", artist='").append(this.artist).append("'");
        sb.append(", ownerId=").append(this.ownerId);
        sb.append(", streamDuration=").append(this.streamDuration);
        sb.append(", accessKey='").append(this.accessKey).append("'");
        sb.append(", albumId=").append(this.albumId);
        sb.append(", id=").append(this.id);
        sb.append(", title='").append(this.title).append("'");
        sb.append(", url=").append(this.url);
        sb.append('}');
        return sb.toString();
    }
}
