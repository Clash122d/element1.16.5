// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.ServicesViewType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.MarketItemFull;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class SearchExtendedResponse implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("items")
    @Required
    private List<MarketItemFull> items;
    @SerializedName("variants")
    private List<MarketItemFull> variants;
    @SerializedName("view_type")
    @Required
    private ServicesViewType viewType;
    
    public Integer getCount() {
        return this.count;
    }
    
    public SearchExtendedResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<MarketItemFull> getItems() {
        return this.items;
    }
    
    public SearchExtendedResponse setItems(final List<MarketItemFull> items) {
        this.items = items;
        return this;
    }
    
    public List<MarketItemFull> getVariants() {
        return this.variants;
    }
    
    public SearchExtendedResponse setVariants(final List<MarketItemFull> variants) {
        this.variants = variants;
        return this;
    }
    
    public ServicesViewType getViewType() {
        return this.viewType;
    }
    
    public SearchExtendedResponse setViewType(final ServicesViewType viewType) {
        this.viewType = viewType;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.count, this.viewType, this.variants, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final SearchExtendedResponse searchExtendedResponse = (SearchExtendedResponse)o;
        return Objects.equals(this.count, searchExtendedResponse.count) && Objects.equals(this.viewType, searchExtendedResponse.viewType) && Objects.equals(this.variants, searchExtendedResponse.variants) && Objects.equals(this.items, searchExtendedResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("SearchExtendedResponse{");
        sb.append("count=").append(this.count);
        sb.append(", viewType=").append(this.viewType);
        sb.append(", variants=").append(this.variants);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
