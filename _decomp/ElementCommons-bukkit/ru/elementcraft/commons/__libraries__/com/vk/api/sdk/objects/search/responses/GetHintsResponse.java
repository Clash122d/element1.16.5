// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.search.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.search.Hint;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetHintsResponse implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("items")
    @Required
    private List<Hint> items;
    @SerializedName("suggested_queries")
    private List<String> suggestedQueries;
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetHintsResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<Hint> getItems() {
        return this.items;
    }
    
    public GetHintsResponse setItems(final List<Hint> items) {
        this.items = items;
        return this;
    }
    
    public List<String> getSuggestedQueries() {
        return this.suggestedQueries;
    }
    
    public GetHintsResponse setSuggestedQueries(final List<String> suggestedQueries) {
        this.suggestedQueries = suggestedQueries;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.suggestedQueries, this.count, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetHintsResponse getHintsResponse = (GetHintsResponse)o;
        return Objects.equals(this.suggestedQueries, getHintsResponse.suggestedQueries) && Objects.equals(this.count, getHintsResponse.count) && Objects.equals(this.items, getHintsResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetHintsResponse{");
        sb.append("suggestedQueries='").append(this.suggestedQueries).append("'");
        sb.append(", count=").append(this.count);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
