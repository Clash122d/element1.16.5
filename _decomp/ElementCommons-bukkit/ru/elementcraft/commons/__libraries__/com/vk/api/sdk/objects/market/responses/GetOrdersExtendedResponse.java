// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.Order;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupFull;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetOrdersExtendedResponse implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("groups")
    private List<GroupFull> groups;
    @SerializedName("items")
    @Required
    private List<Order> items;
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetOrdersExtendedResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<GroupFull> getGroups() {
        return this.groups;
    }
    
    public GetOrdersExtendedResponse setGroups(final List<GroupFull> groups) {
        this.groups = groups;
        return this;
    }
    
    public List<Order> getItems() {
        return this.items;
    }
    
    public GetOrdersExtendedResponse setItems(final List<Order> items) {
        this.items = items;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.count, this.groups, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetOrdersExtendedResponse getOrdersExtendedResponse = (GetOrdersExtendedResponse)o;
        return Objects.equals(this.count, getOrdersExtendedResponse.count) && Objects.equals(this.groups, getOrdersExtendedResponse.groups) && Objects.equals(this.items, getOrdersExtendedResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetOrdersExtendedResponse{");
        sb.append("count=").append(this.count);
        sb.append(", groups=").append(this.groups);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
