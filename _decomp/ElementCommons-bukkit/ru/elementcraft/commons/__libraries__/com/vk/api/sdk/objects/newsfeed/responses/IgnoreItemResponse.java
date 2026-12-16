// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class IgnoreItemResponse implements Validable
{
    @SerializedName("status")
    @Required
    private Boolean status;
    
    public Boolean getStatus() {
        return this.status;
    }
    
    public IgnoreItemResponse setStatus(final Boolean status) {
        this.status = status;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.status);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final IgnoreItemResponse ignoreItemResponse = (IgnoreItemResponse)o;
        return Objects.equals(this.status, ignoreItemResponse.status);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("IgnoreItemResponse{");
        sb.append("status=").append(this.status);
        sb.append('}');
        return sb.toString();
    }
}
