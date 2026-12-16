// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.ServicesViewType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.MarketItem;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupFull;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.GlobalSearchFilters;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class SearchResponse implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("filters")
    private GlobalSearchFilters filters;
    @SerializedName("groups")
    private List<GroupFull> groups;
    @SerializedName("items")
    @Required
    private List<MarketItem> items;
    @SerializedName("variants")
    private List<MarketItem> variants;
    @SerializedName("view_type")
    @Required
    private ServicesViewType viewType;
    
    public Integer getCount() {
        return this.count;
    }
    
    public SearchResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public GlobalSearchFilters getFilters() {
        return this.filters;
    }
    
    public SearchResponse setFilters(final GlobalSearchFilters filters) {
        this.filters = filters;
        return this;
    }
    
    public List<GroupFull> getGroups() {
        return this.groups;
    }
    
    public SearchResponse setGroups(final List<GroupFull> groups) {
        this.groups = groups;
        return this;
    }
    
    public List<MarketItem> getItems() {
        return this.items;
    }
    
    public SearchResponse setItems(final List<MarketItem> items) {
        this.items = items;
        return this;
    }
    
    public List<MarketItem> getVariants() {
        return this.variants;
    }
    
    public SearchResponse setVariants(final List<MarketItem> variants) {
        this.variants = variants;
        return this;
    }
    
    public ServicesViewType getViewType() {
        return this.viewType;
    }
    
    public SearchResponse setViewType(final ServicesViewType viewType) {
        this.viewType = viewType;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.count, this.viewType, this.groups, this.filters, this.variants, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final SearchResponse searchResponse = (SearchResponse)o;
        return Objects.equals(this.count, searchResponse.count) && Objects.equals(this.groups, searchResponse.groups) && Objects.equals(this.viewType, searchResponse.viewType) && Objects.equals(this.filters, searchResponse.filters) && Objects.equals(this.variants, searchResponse.variants) && Objects.equals(this.items, searchResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("SearchResponse{");
        sb.append("count=").append(this.count);
        sb.append(", groups=").append(this.groups);
        sb.append(", viewType=").append(this.viewType);
        sb.append(", filters=").append(this.filters);
        sb.append(", variants=").append(this.variants);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
