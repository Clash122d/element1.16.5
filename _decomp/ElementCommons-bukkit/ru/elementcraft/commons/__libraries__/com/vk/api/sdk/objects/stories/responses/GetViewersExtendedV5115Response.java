// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories.ViewersItem;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetViewersExtendedV5115Response implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("hidden_reason")
    private String hiddenReason;
    @SerializedName("items")
    @Required
    private List<ViewersItem> items;
    @SerializedName("next_from")
    private String nextFrom;
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetViewersExtendedV5115Response setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public String getHiddenReason() {
        return this.hiddenReason;
    }
    
    public GetViewersExtendedV5115Response setHiddenReason(final String hiddenReason) {
        this.hiddenReason = hiddenReason;
        return this;
    }
    
    public List<ViewersItem> getItems() {
        return this.items;
    }
    
    public GetViewersExtendedV5115Response setItems(final List<ViewersItem> items) {
        this.items = items;
        return this;
    }
    
    public String getNextFrom() {
        return this.nextFrom;
    }
    
    public GetViewersExtendedV5115Response setNextFrom(final String nextFrom) {
        this.nextFrom = nextFrom;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.count, this.hiddenReason, this.nextFrom, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetViewersExtendedV5115Response getViewersExtendedV5115Response = (GetViewersExtendedV5115Response)o;
        return Objects.equals(this.nextFrom, getViewersExtendedV5115Response.nextFrom) && Objects.equals(this.count, getViewersExtendedV5115Response.count) && Objects.equals(this.hiddenReason, getViewersExtendedV5115Response.hiddenReason) && Objects.equals(this.items, getViewersExtendedV5115Response.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetViewersExtendedV5115Response{");
        sb.append("nextFrom='").append(this.nextFrom).append("'");
        sb.append(", count=").append(this.count);
        sb.append(", hiddenReason='").append(this.hiddenReason).append("'");
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
