// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.MarketItemBasicWithGroup;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class SearchBasicResponse implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("has_more")
    private Boolean hasMore;
    @SerializedName("items")
    @Required
    private List<MarketItemBasicWithGroup> items;
    @SerializedName("total")
    @Required
    private Integer total;
    
    public Integer getCount() {
        return this.count;
    }
    
    public SearchBasicResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public Boolean getHasMore() {
        return this.hasMore;
    }
    
    public SearchBasicResponse setHasMore(final Boolean hasMore) {
        this.hasMore = hasMore;
        return this;
    }
    
    public List<MarketItemBasicWithGroup> getItems() {
        return this.items;
    }
    
    public SearchBasicResponse setItems(final List<MarketItemBasicWithGroup> items) {
        this.items = items;
        return this;
    }
    
    public Integer getTotal() {
        return this.total;
    }
    
    public SearchBasicResponse setTotal(final Integer total) {
        this.total = total;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.total, this.count, this.hasMore, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final SearchBasicResponse searchBasicResponse = (SearchBasicResponse)o;
        return Objects.equals(this.total, searchBasicResponse.total) && Objects.equals(this.count, searchBasicResponse.count) && Objects.equals(this.hasMore, searchBasicResponse.hasMore) && Objects.equals(this.items, searchBasicResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("SearchBasicResponse{");
        sb.append("total=").append(this.total);
        sb.append(", count=").append(this.count);
        sb.append(", hasMore=").append(this.hasMore);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
