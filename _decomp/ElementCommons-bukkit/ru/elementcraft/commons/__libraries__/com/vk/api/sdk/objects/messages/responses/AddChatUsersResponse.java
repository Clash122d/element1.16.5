// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class AddChatUsersResponse implements Validable
{
    @SerializedName("failed_peer_ids")
    @Required
    private List<Long> failedPeerIds;
    @SerializedName("failed_phone_numbers")
    @Required
    private List<String> failedPhoneNumbers;
    @SerializedName("invitees")
    @Required
    private List<Long> invitees;
    
    public List<Long> getFailedPeerIds() {
        return this.failedPeerIds;
    }
    
    public AddChatUsersResponse setFailedPeerIds(final List<Long> failedPeerIds) {
        this.failedPeerIds = failedPeerIds;
        return this;
    }
    
    public List<String> getFailedPhoneNumbers() {
        return this.failedPhoneNumbers;
    }
    
    public AddChatUsersResponse setFailedPhoneNumbers(final List<String> failedPhoneNumbers) {
        this.failedPhoneNumbers = failedPhoneNumbers;
        return this;
    }
    
    public List<Long> getInvitees() {
        return this.invitees;
    }
    
    public AddChatUsersResponse setInvitees(final List<Long> invitees) {
        this.invitees = invitees;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.invitees, this.failedPhoneNumbers, this.failedPeerIds);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final AddChatUsersResponse addChatUsersResponse = (AddChatUsersResponse)o;
        return Objects.equals(this.invitees, addChatUsersResponse.invitees) && Objects.equals(this.failedPhoneNumbers, addChatUsersResponse.failedPhoneNumbers) && Objects.equals(this.failedPeerIds, addChatUsersResponse.failedPeerIds);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("AddChatUsersResponse{");
        sb.append("invitees=").append(this.invitees);
        sb.append(", failedPhoneNumbers='").append(this.failedPhoneNumbers).append("'");
        sb.append(", failedPeerIds=").append(this.failedPeerIds);
        sb.append('}');
        return sb.toString();
    }
}
