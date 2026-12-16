// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.widgets;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class CommentMedia implements Validable
{
    @SerializedName("item_id")
    private Integer itemId;
    @SerializedName("owner_id")
    private Long ownerId;
    @SerializedName("thumb_src")
    private URI thumbSrc;
    @SerializedName("type")
    private CommentMediaType type;
    
    public Integer getItemId() {
        return this.itemId;
    }
    
    public CommentMedia setItemId(final Integer itemId) {
        this.itemId = itemId;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public CommentMedia setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public URI getThumbSrc() {
        return this.thumbSrc;
    }
    
    public CommentMedia setThumbSrc(final URI thumbSrc) {
        this.thumbSrc = thumbSrc;
        return this;
    }
    
    public CommentMediaType getType() {
        return this.type;
    }
    
    public CommentMedia setType(final CommentMediaType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.itemId, this.thumbSrc, this.ownerId, this.type);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CommentMedia commentMedia = (CommentMedia)o;
        return Objects.equals(this.itemId, commentMedia.itemId) && Objects.equals(this.ownerId, commentMedia.ownerId) && Objects.equals(this.thumbSrc, commentMedia.thumbSrc) && Objects.equals(this.type, commentMedia.type);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("CommentMedia{");
        sb.append("itemId=").append(this.itemId);
        sb.append(", ownerId=").append(this.ownerId);
        sb.append(", thumbSrc=").append(this.thumbSrc);
        sb.append(", type=").append(this.type);
        sb.append('}');
        return sb.toString();
    }
}
