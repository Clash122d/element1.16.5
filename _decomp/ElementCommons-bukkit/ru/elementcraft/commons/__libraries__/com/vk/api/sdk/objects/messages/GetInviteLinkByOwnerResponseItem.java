// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.MessageError;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetInviteLinkByOwnerResponseItem implements Validable
{
    @SerializedName("error")
    private MessageError error;
    @SerializedName("link")
    private String link;
    @SerializedName("owner_id")
    @Required
    private Long ownerId;
    
    public MessageError getError() {
        return this.error;
    }
    
    public GetInviteLinkByOwnerResponseItem setError(final MessageError error) {
        this.error = error;
        return this;
    }
    
    public String getLink() {
        return this.link;
    }
    
    public GetInviteLinkByOwnerResponseItem setLink(final String link) {
        this.link = link;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public GetInviteLinkByOwnerResponseItem setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.link, this.ownerId, this.error);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetInviteLinkByOwnerResponseItem getInviteLinkByOwnerResponseItem = (GetInviteLinkByOwnerResponseItem)o;
        return Objects.equals(this.ownerId, getInviteLinkByOwnerResponseItem.ownerId) && Objects.equals(this.link, getInviteLinkByOwnerResponseItem.link) && Objects.equals(this.error, getInviteLinkByOwnerResponseItem.error);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetInviteLinkByOwnerResponseItem{");
        sb.append("ownerId=").append(this.ownerId);
        sb.append(", link='").append(this.link).append("'");
        sb.append(", error=").append(this.error);
        sb.append('}');
        return sb.toString();
    }
}
