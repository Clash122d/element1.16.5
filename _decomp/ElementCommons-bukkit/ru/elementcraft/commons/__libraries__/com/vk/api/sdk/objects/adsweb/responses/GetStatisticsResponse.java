// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.adsweb.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.adsweb.GetStatisticsResponseItemsItem;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetStatisticsResponse implements Validable
{
    @SerializedName("items")
    @Required
    private List<GetStatisticsResponseItemsItem> items;
    @SerializedName("next_page_id")
    private String nextPageId;
    
    public List<GetStatisticsResponseItemsItem> getItems() {
        return this.items;
    }
    
    public GetStatisticsResponse setItems(final List<GetStatisticsResponseItemsItem> items) {
        this.items = items;
        return this;
    }
    
    public String getNextPageId() {
        return this.nextPageId;
    }
    
    public GetStatisticsResponse setNextPageId(final String nextPageId) {
        this.nextPageId = nextPageId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.nextPageId, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetStatisticsResponse getStatisticsResponse = (GetStatisticsResponse)o;
        return Objects.equals(this.nextPageId, getStatisticsResponse.nextPageId) && Objects.equals(this.items, getStatisticsResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetStatisticsResponse{");
        sb.append("nextPageId='").append(this.nextPageId).append("'");
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
