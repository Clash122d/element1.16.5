// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.GetInviteLinkByOwnerResponseItem;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetInviteLinkByOwnerResponse implements Validable
{
    @SerializedName("items")
    @Required
    private List<GetInviteLinkByOwnerResponseItem> items;
    
    public List<GetInviteLinkByOwnerResponseItem> getItems() {
        return this.items;
    }
    
    public GetInviteLinkByOwnerResponse setItems(final List<GetInviteLinkByOwnerResponseItem> items) {
        this.items = items;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetInviteLinkByOwnerResponse getInviteLinkByOwnerResponse = (GetInviteLinkByOwnerResponse)o;
        return Objects.equals(this.items, getInviteLinkByOwnerResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetInviteLinkByOwnerResponse{");
        sb.append("items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
