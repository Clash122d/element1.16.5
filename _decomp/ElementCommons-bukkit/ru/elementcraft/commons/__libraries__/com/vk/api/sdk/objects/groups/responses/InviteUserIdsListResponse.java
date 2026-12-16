// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class InviteUserIdsListResponse implements Validable
{
    @SerializedName("invites_send_count")
    @Required
    private Integer invitesSendCount;
    
    public Integer getInvitesSendCount() {
        return this.invitesSendCount;
    }
    
    public InviteUserIdsListResponse setInvitesSendCount(final Integer invitesSendCount) {
        this.invitesSendCount = invitesSendCount;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.invitesSendCount);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final InviteUserIdsListResponse inviteUserIdsListResponse = (InviteUserIdsListResponse)o;
        return Objects.equals(this.invitesSendCount, inviteUserIdsListResponse.invitesSendCount);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("InviteUserIdsListResponse{");
        sb.append("invitesSendCount=").append(this.invitesSendCount);
        sb.append('}');
        return sb.toString();
    }
}
