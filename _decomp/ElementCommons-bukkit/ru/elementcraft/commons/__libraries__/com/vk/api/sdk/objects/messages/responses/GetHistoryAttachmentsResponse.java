// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.UserFull;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.HistoryAttachment;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupFull;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetHistoryAttachmentsResponse implements Validable
{
    @SerializedName("groups")
    private List<GroupFull> groups;
    @SerializedName("items")
    @Required
    private List<HistoryAttachment> items;
    @SerializedName("next_from")
    private String nextFrom;
    @SerializedName("profiles")
    private List<UserFull> profiles;
    
    public List<GroupFull> getGroups() {
        return this.groups;
    }
    
    public GetHistoryAttachmentsResponse setGroups(final List<GroupFull> groups) {
        this.groups = groups;
        return this;
    }
    
    public List<HistoryAttachment> getItems() {
        return this.items;
    }
    
    public GetHistoryAttachmentsResponse setItems(final List<HistoryAttachment> items) {
        this.items = items;
        return this;
    }
    
    public String getNextFrom() {
        return this.nextFrom;
    }
    
    public GetHistoryAttachmentsResponse setNextFrom(final String nextFrom) {
        this.nextFrom = nextFrom;
        return this;
    }
    
    public List<UserFull> getProfiles() {
        return this.profiles;
    }
    
    public GetHistoryAttachmentsResponse setProfiles(final List<UserFull> profiles) {
        this.profiles = profiles;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.profiles, this.groups, this.nextFrom, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetHistoryAttachmentsResponse getHistoryAttachmentsResponse = (GetHistoryAttachmentsResponse)o;
        return Objects.equals(this.nextFrom, getHistoryAttachmentsResponse.nextFrom) && Objects.equals(this.profiles, getHistoryAttachmentsResponse.profiles) && Objects.equals(this.groups, getHistoryAttachmentsResponse.groups) && Objects.equals(this.items, getHistoryAttachmentsResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetHistoryAttachmentsResponse{");
        sb.append("nextFrom='").append(this.nextFrom).append("'");
        sb.append(", profiles=").append(this.profiles);
        sb.append(", groups=").append(this.groups);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
