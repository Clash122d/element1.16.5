// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.GsonHolder;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.SubscriptionsItem;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetSubscriptionsExtendedResponse implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("items")
    @Required
    private List<JsonObject> items;
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetSubscriptionsExtendedResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<SubscriptionsItem> getItems() {
        return this.items.stream().map(item -> new GsonHolder().getGson().fromJson(item, SubscriptionsItem.class)).collect((Collector<? super Object, ?, List<SubscriptionsItem>>)Collectors.toList());
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.count, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetSubscriptionsExtendedResponse getSubscriptionsExtendedResponse = (GetSubscriptionsExtendedResponse)o;
        return Objects.equals(this.count, getSubscriptionsExtendedResponse.count) && Objects.equals(this.items, getSubscriptionsExtendedResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetSubscriptionsExtendedResponse{");
        sb.append("count=").append(this.count);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
