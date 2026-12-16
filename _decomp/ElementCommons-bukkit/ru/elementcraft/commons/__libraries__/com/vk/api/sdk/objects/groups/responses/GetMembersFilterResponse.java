// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.MemberRole;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetMembersFilterResponse implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("items")
    @Required
    private List<MemberRole> items;
    @SerializedName("next_from")
    private String nextFrom;
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetMembersFilterResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<MemberRole> getItems() {
        return this.items;
    }
    
    public GetMembersFilterResponse setItems(final List<MemberRole> items) {
        this.items = items;
        return this;
    }
    
    public String getNextFrom() {
        return this.nextFrom;
    }
    
    public GetMembersFilterResponse setNextFrom(final String nextFrom) {
        this.nextFrom = nextFrom;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.count, this.nextFrom, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetMembersFilterResponse getMembersFilterResponse = (GetMembersFilterResponse)o;
        return Objects.equals(this.nextFrom, getMembersFilterResponse.nextFrom) && Objects.equals(this.count, getMembersFilterResponse.count) && Objects.equals(this.items, getMembersFilterResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetMembersFilterResponse{");
        sb.append("nextFrom='").append(this.nextFrom).append("'");
        sb.append(", count=").append(this.count);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
