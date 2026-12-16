// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.UserFull;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetIntentUsersResponse implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("items")
    @Required
    private List<Long> items;
    @SerializedName("profiles")
    private List<UserFull> profiles;
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetIntentUsersResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<Long> getItems() {
        return this.items;
    }
    
    public GetIntentUsersResponse setItems(final List<Long> items) {
        this.items = items;
        return this;
    }
    
    public List<UserFull> getProfiles() {
        return this.profiles;
    }
    
    public GetIntentUsersResponse setProfiles(final List<UserFull> profiles) {
        this.profiles = profiles;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.count, this.profiles, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetIntentUsersResponse getIntentUsersResponse = (GetIntentUsersResponse)o;
        return Objects.equals(this.count, getIntentUsersResponse.count) && Objects.equals(this.profiles, getIntentUsersResponse.profiles) && Objects.equals(this.items, getIntentUsersResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetIntentUsersResponse{");
        sb.append("count=").append(this.count);
        sb.append(", profiles=").append(this.profiles);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
