// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class AddCallbackServerResponse implements Validable
{
    @SerializedName("server_id")
    @Required
    private Integer serverId;
    
    public Integer getServerId() {
        return this.serverId;
    }
    
    public AddCallbackServerResponse setServerId(final Integer serverId) {
        this.serverId = serverId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.serverId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final AddCallbackServerResponse addCallbackServerResponse = (AddCallbackServerResponse)o;
        return Objects.equals(this.serverId, addCallbackServerResponse.serverId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("AddCallbackServerResponse{");
        sb.append("serverId=").append(this.serverId);
        sb.append('}');
        return sb.toString();
    }
}
