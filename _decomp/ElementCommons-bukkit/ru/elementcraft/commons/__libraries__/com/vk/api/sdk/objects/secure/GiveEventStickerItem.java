// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.secure;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GiveEventStickerItem implements Validable
{
    @SerializedName("status")
    private String status;
    @SerializedName("user_id")
    private Long userId;
    
    public String getStatus() {
        return this.status;
    }
    
    public GiveEventStickerItem setStatus(final String status) {
        this.status = status;
        return this;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public GiveEventStickerItem setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.userId, this.status);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GiveEventStickerItem giveEventStickerItem = (GiveEventStickerItem)o;
        return Objects.equals(this.userId, giveEventStickerItem.userId) && Objects.equals(this.status, giveEventStickerItem.status);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GiveEventStickerItem{");
        sb.append("userId=").append(this.userId);
        sb.append(", status='").append(this.status).append("'");
        sb.append('}');
        return sb.toString();
    }
}
