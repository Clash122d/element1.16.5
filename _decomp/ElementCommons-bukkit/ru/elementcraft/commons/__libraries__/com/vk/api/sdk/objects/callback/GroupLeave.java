// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.events.CallbackEvent;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GroupLeave implements Validable, CallbackEvent
{
    @SerializedName("self")
    private BoolInt self;
    @SerializedName("user_id")
    private Long userId;
    
    public boolean isSelf() {
        return this.self == BoolInt.YES;
    }
    
    public BoolInt getSelf() {
        return this.self;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public GroupLeave setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.self, this.userId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GroupLeave groupLeave = (GroupLeave)o;
        return Objects.equals(this.userId, groupLeave.userId) && Objects.equals(this.self, groupLeave.self);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GroupLeave{");
        sb.append("userId=").append(this.userId);
        sb.append(", self=").append(this.self);
        sb.append('}');
        return sb.toString();
    }
}
