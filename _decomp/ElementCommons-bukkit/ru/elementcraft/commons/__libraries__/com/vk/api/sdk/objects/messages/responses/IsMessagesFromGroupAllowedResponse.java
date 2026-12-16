// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class IsMessagesFromGroupAllowedResponse implements Validable
{
    @SerializedName("is_allowed")
    private BoolInt isAllowed;
    
    public boolean isAllowed() {
        return this.isAllowed == BoolInt.YES;
    }
    
    public BoolInt getIsAllowed() {
        return this.isAllowed;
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
        final IsMessagesFromGroupAllowedResponse isMessagesFromGroupAllowedResponse = (IsMessagesFromGroupAllowedResponse)o;
        return Objects.equals(this.isAllowed, isMessagesFromGroupAllowedResponse.isAllowed);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("IsMessagesFromGroupAllowedResponse{");
        sb.append("isAllowed=").append(this.isAllowed);
        sb.append('}');
        return sb.toString();
    }
}
