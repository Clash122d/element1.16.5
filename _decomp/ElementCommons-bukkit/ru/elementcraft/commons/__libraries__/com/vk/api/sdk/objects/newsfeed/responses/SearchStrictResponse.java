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

public class SearchStrictResponse implements Validable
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
    
    public SearchStrictResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<WallpostFull> getItems() {
        return this.items;
    }
    
    public SearchStrictResponse setItems(final List<WallpostFull> items) {
        this.items = items;
        return this;
    }
    
    public String getNextFrom() {
        return this.nextFrom;
    }
    
    public SearchStrictResponse setNextFrom(final String nextFrom) {
        this.nextFrom = nextFrom;
        return this;
    }
    
    public List<String> getSuggestedQueries() {
        return this.suggestedQueries;
    }
    
    public SearchStrictResponse setSuggestedQueries(final List<String> suggestedQueries) {
        this.suggestedQueries = suggestedQueries;
        return this;
    }
    
    public Integer getTotalCount() {
        return this.totalCount;
    }
    
    public SearchStrictResponse setTotalCount(final Integer totalCount) {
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
        final SearchStrictResponse searchStrictResponse = (SearchStrictResponse)o;
        return Objects.equals(this.nextFrom, searchStrictResponse.nextFrom) && Objects.equals(this.totalCount, searchStrictResponse.totalCount) && Objects.equals(this.suggestedQueries, searchStrictResponse.suggestedQueries) && Objects.equals(this.count, searchStrictResponse.count) && Objects.equals(this.items, searchStrictResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("SearchStrictResponse{");
        sb.append("nextFrom='").append(this.nextFrom).append("'");
        sb.append(", totalCount=").append(this.totalCount);
        sb.append(", suggestedQueries='").append(this.suggestedQueries).append("'");
        sb.append(", count=").append(this.count);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
