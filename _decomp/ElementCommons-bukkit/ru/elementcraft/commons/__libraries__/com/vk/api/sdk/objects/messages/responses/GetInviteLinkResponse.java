// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetInviteLinkResponse implements Validable
{
    @SerializedName("link")
    private String link;
    
    public String getLink() {
        return this.link;
    }
    
    public GetInviteLinkResponse setLink(final String link) {
        this.link = link;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.link);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetInviteLinkResponse getInviteLinkResponse = (GetInviteLinkResponse)o;
        return Objects.equals(this.link, getInviteLinkResponse.link);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetInviteLinkResponse{");
        sb.append("link='").append(this.link).append("'");
        sb.append('}');
        return sb.toString();
    }
}
