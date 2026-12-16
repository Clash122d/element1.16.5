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

public class GroupJoin implements Validable, CallbackEvent
{
    @SerializedName("join_type")
    @Required
    private GroupJoinType joinType;
    @SerializedName("user_id")
    @Required
    private Long userId;
    
    public GroupJoinType getJoinType() {
        return this.joinType;
    }
    
    public GroupJoin setJoinType(final GroupJoinType joinType) {
        this.joinType = joinType;
        return this;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public GroupJoin setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.joinType, this.userId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GroupJoin groupJoin = (GroupJoin)o;
        return Objects.equals(this.joinType, groupJoin.joinType) && Objects.equals(this.userId, groupJoin.userId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GroupJoin{");
        sb.append("joinType=").append(this.joinType);
        sb.append(", userId=").append(this.userId);
        sb.append('}');
        return sb.toString();
    }
}
