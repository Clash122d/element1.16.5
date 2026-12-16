// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.WallpostFull;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class SearchResponse implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("items")
    @Required
    private List<WallpostFull> items;
    @SerializedName("next_from")
    private String nextFrom;
    @SerializedName("suggested_queries")
    private List<String> suggestedQueries;
    @SerializedName("total_count")
    private Integer totalCount;
    
    public Integer getCount() {
        return this.count;
    }
    
    public SearchResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<WallpostFull> getItems() {
        return this.items;
    }
    
    public SearchResponse setItems(final List<WallpostFull> items) {
        this.items = items;
        return this;
    }
    
    public String getNextFrom() {
        return this.nextFrom;
    }
    
    public SearchResponse setNextFrom(final String nextFrom) {
        this.nextFrom = nextFrom;
        return this;
    }
    
    public List<String> getSuggestedQueries() {
        return this.suggestedQueries;
    }
    
    public SearchResponse setSuggestedQueries(final List<String> suggestedQueries) {
        this.suggestedQueries = suggestedQueries;
        return this;
    }
    
    public Integer getTotalCount() {
        return this.totalCount;
    }
    
    public SearchResponse setTotalCount(final Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.suggestedQueries, this.count, this.totalCount, this.nextFrom, this.items);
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
        return Objects.equals(this.nextFrom, searchResponse.nextFrom) && Objects.equals(this.totalCount, searchResponse.totalCount) && Objects.equals(this.suggestedQueries, searchResponse.suggestedQueries) && Objects.equals(this.count, searchResponse.count) && Objects.equals(this.items, searchResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("SearchResponse{");
        sb.append("nextFrom='").append(this.nextFrom).append("'");
        sb.append(", totalCount=").append(this.totalCount);
        sb.append(", suggestedQueries='").append(this.suggestedQueries).append("'");
        sb.append(", count=").append(this.count);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
