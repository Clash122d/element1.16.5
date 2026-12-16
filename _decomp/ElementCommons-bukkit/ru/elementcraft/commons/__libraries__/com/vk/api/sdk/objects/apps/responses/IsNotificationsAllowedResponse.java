// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class IsNotificationsAllowedResponse implements Validable
{
    @SerializedName("is_allowed")
    @Required
    private Boolean isAllowed;
    
    public Boolean getIsAllowed() {
        return this.isAllowed;
    }
    
    public IsNotificationsAllowedResponse setIsAllowed(final Boolean isAllowed) {
        this.isAllowed = isAllowed;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.isAllowed);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final IsNotificationsAllowedResponse isNotificationsAllowedResponse = (IsNotificationsAllowedResponse)o;
        return Objects.equals(this.isAllowed, isNotificationsAllowedResponse.isAllowed);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("IsNotificationsAllowedResponse{");
        sb.append("isAllowed=").append(this.isAllowed);
        sb.append('}');
        return sb.toString();
    }
}
