// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ReactionCounterResponseItem implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("reaction_id")
    @Required
    private Integer reactionId;
    @SerializedName("user_ids")
    @Required
    private List<Long> userIds;
    
    public Integer getCount() {
        return this.count;
    }
    
    public ReactionCounterResponseItem setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public Integer getReactionId() {
        return this.reactionId;
    }
    
    public ReactionCounterResponseItem setReactionId(final Integer reactionId) {
        this.reactionId = reactionId;
        return this;
    }
    
    public List<Long> getUserIds() {
        return this.userIds;
    }
    
    public ReactionCounterResponseItem setUserIds(final List<Long> userIds) {
        this.userIds = userIds;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.userIds, this.reactionId, this.count);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ReactionCounterResponseItem reactionCounterResponseItem = (ReactionCounterResponseItem)o;
        return Objects.equals(this.reactionId, reactionCounterResponseItem.reactionId) && Objects.equals(this.userIds, reactionCounterResponseItem.userIds) && Objects.equals(this.count, reactionCounterResponseItem.count);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ReactionCounterResponseItem{");
        sb.append("reactionId=").append(this.reactionId);
        sb.append(", userIds=").append(this.userIds);
        sb.append(", count=").append(this.count);
        sb.append('}');
        return sb.toString();
    }
}
