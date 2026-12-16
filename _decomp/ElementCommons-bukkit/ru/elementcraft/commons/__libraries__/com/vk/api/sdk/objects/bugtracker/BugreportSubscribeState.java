// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.bugtracker;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class BugreportSubscribeState implements Validable
{
    @SerializedName("can_set_subscribe")
    @Required
    private Boolean canSetSubscribe;
    @SerializedName("is_subscribed")
    private Boolean isSubscribed;
    @SerializedName("set_subscribe_hash")
    private String setSubscribeHash;
    
    public Boolean getCanSetSubscribe() {
        return this.canSetSubscribe;
    }
    
    public BugreportSubscribeState setCanSetSubscribe(final Boolean canSetSubscribe) {
        this.canSetSubscribe = canSetSubscribe;
        return this;
    }
    
    public Boolean getIsSubscribed() {
        return this.isSubscribed;
    }
    
    public BugreportSubscribeState setIsSubscribed(final Boolean isSubscribed) {
        this.isSubscribed = isSubscribed;
        return this;
    }
    
    public String getSetSubscribeHash() {
        return this.setSubscribeHash;
    }
    
    public BugreportSubscribeState setSetSubscribeHash(final String setSubscribeHash) {
        this.setSubscribeHash = setSubscribeHash;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.setSubscribeHash, this.isSubscribed, this.canSetSubscribe);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final BugreportSubscribeState bugreportSubscribeState = (BugreportSubscribeState)o;
        return Objects.equals(this.canSetSubscribe, bugreportSubscribeState.canSetSubscribe) && Objects.equals(this.setSubscribeHash, bugreportSubscribeState.setSubscribeHash) && Objects.equals(this.isSubscribed, bugreportSubscribeState.isSubscribed);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("BugreportSubscribeState{");
        sb.append("canSetSubscribe=").append(this.canSetSubscribe);
        sb.append(", setSubscribeHash='").append(this.setSubscribeHash).append("'");
        sb.append(", isSubscribed=").append(this.isSubscribed);
        sb.append('}');
        return sb.toString();
    }
}
