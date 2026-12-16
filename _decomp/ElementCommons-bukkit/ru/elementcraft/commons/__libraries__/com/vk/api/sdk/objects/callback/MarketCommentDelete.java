// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.events.CallbackEvent;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class MarketCommentDelete implements Validable, CallbackEvent
{
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("item_id")
    @Required
    private Integer itemId;
    @SerializedName("owner_id")
    @Required
    private Long ownerId;
    @SerializedName("user_id")
    @Required
    private Long userId;
    
    public Integer getId() {
        return this.id;
    }
    
    public MarketCommentDelete setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Integer getItemId() {
        return this.itemId;
    }
    
    public MarketCommentDelete setItemId(final Integer itemId) {
        this.itemId = itemId;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public MarketCommentDelete setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public MarketCommentDelete setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.itemId, this.id, this.ownerId, this.userId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MarketCommentDelete marketCommentDelete = (MarketCommentDelete)o;
        return Objects.equals(this.itemId, marketCommentDelete.itemId) && Objects.equals(this.userId, marketCommentDelete.userId) && Objects.equals(this.ownerId, marketCommentDelete.ownerId) && Objects.equals(this.id, marketCommentDelete.id);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("MarketCommentDelete{");
        sb.append("itemId=").append(this.itemId);
        sb.append(", userId=").append(this.userId);
        sb.append(", ownerId=").append(this.ownerId);
        sb.append(", id=").append(this.id);
        sb.append('}');
        return sb.toString();
    }
}
