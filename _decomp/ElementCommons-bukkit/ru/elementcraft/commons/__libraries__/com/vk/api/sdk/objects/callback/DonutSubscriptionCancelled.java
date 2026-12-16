// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.events.CallbackEvent;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class DonutSubscriptionCancelled implements Validable, CallbackEvent
{
    @SerializedName("user_id")
    private Long userId;
    
    public Long getUserId() {
        return this.userId;
    }
    
    public DonutSubscriptionCancelled setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.userId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final DonutSubscriptionCancelled donutSubscriptionCancelled = (DonutSubscriptionCancelled)o;
        return Objects.equals(this.userId, donutSubscriptionCancelled.userId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("DonutSubscriptionCancelled{");
        sb.append("userId=").append(this.userId);
        sb.append('}');
        return sb.toString();
    }
}
