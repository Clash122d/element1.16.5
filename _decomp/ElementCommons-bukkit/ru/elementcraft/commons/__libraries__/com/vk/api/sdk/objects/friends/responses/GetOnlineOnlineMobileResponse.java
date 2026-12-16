// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetOnlineOnlineMobileResponse implements Validable
{
    @SerializedName("online")
    @Required
    private List<Long> online;
    @SerializedName("online_mobile")
    @Required
    private List<Long> onlineMobile;
    
    public List<Long> getOnline() {
        return this.online;
    }
    
    public GetOnlineOnlineMobileResponse setOnline(final List<Long> online) {
        this.online = online;
        return this;
    }
    
    public List<Long> getOnlineMobile() {
        return this.onlineMobile;
    }
    
    public GetOnlineOnlineMobileResponse setOnlineMobile(final List<Long> onlineMobile) {
        this.onlineMobile = onlineMobile;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.online, this.onlineMobile);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetOnlineOnlineMobileResponse getOnlineOnlineMobileResponse = (GetOnlineOnlineMobileResponse)o;
        return Objects.equals(this.onlineMobile, getOnlineOnlineMobileResponse.onlineMobile) && Objects.equals(this.online, getOnlineOnlineMobileResponse.online);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetOnlineOnlineMobileResponse{");
        sb.append("onlineMobile=").append(this.onlineMobile);
        sb.append(", online=").append(this.online);
        sb.append('}');
        return sb.toString();
    }
}
