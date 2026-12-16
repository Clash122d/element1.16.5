// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.store;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class StickersKeywordSticker implements Validable
{
    @SerializedName("pack_id")
    @Required
    private Integer packId;
    @SerializedName("sticker_id")
    @Required
    private Integer stickerId;
    
    public Integer getPackId() {
        return this.packId;
    }
    
    public StickersKeywordSticker setPackId(final Integer packId) {
        this.packId = packId;
        return this;
    }
    
    public Integer getStickerId() {
        return this.stickerId;
    }
    
    public StickersKeywordSticker setStickerId(final Integer stickerId) {
        this.stickerId = stickerId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.packId, this.stickerId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StickersKeywordSticker stickersKeywordSticker = (StickersKeywordSticker)o;
        return Objects.equals(this.stickerId, stickersKeywordSticker.stickerId) && Objects.equals(this.packId, stickersKeywordSticker.packId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("StickersKeywordSticker{");
        sb.append("stickerId=").append(this.stickerId);
        sb.append(", packId=").append(this.packId);
        sb.append('}');
        return sb.toString();
    }
}
