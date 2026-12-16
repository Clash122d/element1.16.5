// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.MarketItemFull;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetExtendedResponse implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("items")
    @Required
    private List<MarketItemFull> items;
    @SerializedName("variants")
    private List<MarketItemFull> variants;
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetExtendedResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<MarketItemFull> getItems() {
        return this.items;
    }
    
    public GetExtendedResponse setItems(final List<MarketItemFull> items) {
        this.items = items;
        return this;
    }
    
    public List<MarketItemFull> getVariants() {
        return this.variants;
    }
    
    public GetExtendedResponse setVariants(final List<MarketItemFull> variants) {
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
        final GetExtendedResponse getExtendedResponse = (GetExtendedResponse)o;
        return Objects.equals(this.count, getExtendedResponse.count) && Objects.equals(this.variants, getExtendedResponse.variants) && Objects.equals(this.items, getExtendedResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetExtendedResponse{");
        sb.append("count=").append(this.count);
        sb.append(", variants=").append(this.variants);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
