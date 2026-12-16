// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.WallpostFull;

public class ItemWallpost extends WallpostFull implements NewsfeedItem, Validable
{
    @SerializedName("source_id")
    @Required
    private Long sourceId;
    
    public Long getSourceId() {
        return this.sourceId;
    }
    
    public ItemWallpost setSourceId(final Long sourceId) {
        this.sourceId = sourceId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.sourceId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ItemWallpost itemWallpost = (ItemWallpost)o;
        return Objects.equals(this.sourceId, itemWallpost.sourceId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ItemWallpost{");
        sb.append("sourceId=").append(this.sourceId);
        sb.append('}');
        return sb.toString();
    }
}
