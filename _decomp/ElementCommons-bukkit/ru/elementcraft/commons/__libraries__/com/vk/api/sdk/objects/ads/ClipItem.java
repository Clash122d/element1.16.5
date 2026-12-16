// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ClipItem implements Validable
{
    @SerializedName("link")
    private ClipItemLink link;
    @SerializedName("preview_url")
    private String previewUrl;
    @SerializedName("video_id")
    private Integer videoId;
    
    public ClipItemLink getLink() {
        return this.link;
    }
    
    public ClipItem setLink(final ClipItemLink link) {
        this.link = link;
        return this;
    }
    
    public String getPreviewUrl() {
        return this.previewUrl;
    }
    
    public ClipItem setPreviewUrl(final String previewUrl) {
        this.previewUrl = previewUrl;
        return this;
    }
    
    public Integer getVideoId() {
        return this.videoId;
    }
    
    public ClipItem setVideoId(final Integer videoId) {
        this.videoId = videoId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.previewUrl, this.link, this.videoId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ClipItem clipItem = (ClipItem)o;
        return Objects.equals(this.previewUrl, clipItem.previewUrl) && Objects.equals(this.link, clipItem.link) && Objects.equals(this.videoId, clipItem.videoId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ClipItem{");
        sb.append("previewUrl='").append(this.previewUrl).append("'");
        sb.append(", link=").append(this.link);
        sb.append(", videoId=").append(this.videoId);
        sb.append('}');
        return sb.toString();
    }
}
