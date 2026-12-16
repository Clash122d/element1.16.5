// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.UserFull;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetFieldsResponse implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("items")
    @Required
    private List<UserFull> items;
    @SerializedName("profiles")
    private List<UserFull> profiles;
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetFieldsResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<UserFull> getItems() {
        return this.items;
    }
    
    public GetFieldsResponse setItems(final List<UserFull> items) {
        this.items = items;
        return this;
    }
    
    public List<UserFull> getProfiles() {
        return this.profiles;
    }
    
    public GetFieldsResponse setProfiles(final List<UserFull> profiles) {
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
        final GetFieldsResponse getFieldsResponse = (GetFieldsResponse)o;
        return Objects.equals(this.count, getFieldsResponse.count) && Objects.equals(this.profiles, getFieldsResponse.profiles) && Objects.equals(this.items, getFieldsResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetFieldsResponse{");
        sb.append("count=").append(this.count);
        sb.append(", profiles=").append(this.profiles);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
