// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.board.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.board.Topic;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.board.DefaultOrder;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetTopicsResponse implements Validable
{
    @SerializedName("can_add_topics")
    @Required
    private BoolInt canAddTopics;
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("default_order")
    @Required
    private DefaultOrder defaultOrder;
    @SerializedName("items")
    @Required
    private List<Topic> items;
    
    public boolean canAddTopics() {
        return this.canAddTopics == BoolInt.YES;
    }
    
    public BoolInt getCanAddTopics() {
        return this.canAddTopics;
    }
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetTopicsResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public DefaultOrder getDefaultOrder() {
        return this.defaultOrder;
    }
    
    public GetTopicsResponse setDefaultOrder(final DefaultOrder defaultOrder) {
        this.defaultOrder = defaultOrder;
        return this;
    }
    
    public List<Topic> getItems() {
        return this.items;
    }
    
    public GetTopicsResponse setItems(final List<Topic> items) {
        this.items = items;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.canAddTopics, this.defaultOrder, this.count, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetTopicsResponse getTopicsResponse = (GetTopicsResponse)o;
        return Objects.equals(this.canAddTopics, getTopicsResponse.canAddTopics) && Objects.equals(this.count, getTopicsResponse.count) && Objects.equals(this.items, getTopicsResponse.items) && Objects.equals(this.defaultOrder, getTopicsResponse.defaultOrder);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetTopicsResponse{");
        sb.append("canAddTopics=").append(this.canAddTopics);
        sb.append(", count=").append(this.count);
        sb.append(", items=").append(this.items);
        sb.append(", defaultOrder=").append(this.defaultOrder);
        sb.append('}');
        return sb.toString();
    }
}
