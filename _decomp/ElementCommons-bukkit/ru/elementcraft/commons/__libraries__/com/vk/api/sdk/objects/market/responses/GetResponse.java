// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.MarketItem;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetResponse implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("items")
    @Required
    private List<MarketItem> items;
    @SerializedName("variants")
    private List<MarketItem> variants;
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<MarketItem> getItems() {
        return this.items;
    }
    
    public GetResponse setItems(final List<MarketItem> items) {
        this.items = items;
        return this;
    }
    
    public List<MarketItem> getVariants() {
        return this.variants;
    }
    
    public GetResponse setVariants(final List<MarketItem> variants) {
        this.variants = variants;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.count, this.variants, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetResponse getResponse = (GetResponse)o;
        return Objects.equals(this.count, getResponse.count) && Objects.equals(this.variants, getResponse.variants) && Objects.equals(this.items, getResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetResponse{");
        sb.append("count=").append(this.count);
        sb.append(", variants=").append(this.variants);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
