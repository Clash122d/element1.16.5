// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ReactionResponseItem implements Validable
{
    @SerializedName("reaction_id")
    @Required
    private Integer reactionId;
    @SerializedName("user_id")
    @Required
    private Long userId;
    
    public Integer getReactionId() {
        return this.reactionId;
    }
    
    public ReactionResponseItem setReactionId(final Integer reactionId) {
        this.reactionId = reactionId;
        return this;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public ReactionResponseItem setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.reactionId, this.userId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ReactionResponseItem reactionResponseItem = (ReactionResponseItem)o;
        return Objects.equals(this.reactionId, reactionResponseItem.reactionId) && Objects.equals(this.userId, reactionResponseItem.userId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ReactionResponseItem{");
        sb.append("reactionId=").append(this.reactionId);
        sb.append(", userId=").append(this.userId);
        sb.append('}');
        return sb.toString();
    }
}
