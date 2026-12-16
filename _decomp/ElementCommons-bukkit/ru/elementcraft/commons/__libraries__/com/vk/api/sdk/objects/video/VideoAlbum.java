// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class VideoAlbum implements Validable
{
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("owner_id")
    @Required
    private Long ownerId;
    @SerializedName("response_type")
    private VideoAlbumResponseType responseType;
    @SerializedName("title")
    @Required
    private String title;
    @SerializedName("track_code")
    private String trackCode;
    
    public Integer getId() {
        return this.id;
    }
    
    public VideoAlbum setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public VideoAlbum setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public VideoAlbumResponseType getResponseType() {
        return this.responseType;
    }
    
    public VideoAlbum setResponseType(final VideoAlbumResponseType responseType) {
        this.responseType = responseType;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public VideoAlbum setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    public String getTrackCode() {
        return this.trackCode;
    }
    
    public VideoAlbum setTrackCode(final String trackCode) {
        this.trackCode = trackCode;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.trackCode, this.responseType, this.id, this.ownerId, this.title);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final VideoAlbum videoAlbum = (VideoAlbum)o;
        return Objects.equals(this.ownerId, videoAlbum.ownerId) && Objects.equals(this.responseType, videoAlbum.responseType) && Objects.equals(this.trackCode, videoAlbum.trackCode) && Objects.equals(this.id, videoAlbum.id) && Objects.equals(this.title, videoAlbum.title);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("VideoAlbum{");
        sb.append("ownerId=").append(this.ownerId);
        sb.append(", responseType='").append(this.responseType).append("'");
        sb.append(", trackCode='").append(this.trackCode).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", title='").append(this.title).append("'");
        sb.append('}');
        return sb.toString();
    }
}
