// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.MarketCategoryTree;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetCategoriesNewResponse implements Validable
{
    @SerializedName("items")
    @Required
    private List<MarketCategoryTree> items;
    
    public List<MarketCategoryTree> getItems() {
        return this.items;
    }
    
    public GetCategoriesNewResponse setItems(final List<MarketCategoryTree> items) {
        this.items = items;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetCategoriesNewResponse getCategoriesNewResponse = (GetCategoriesNewResponse)o;
        return Objects.equals(this.items, getCategoriesNewResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetCategoriesNewResponse{");
        sb.append("items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
