// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.utils.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.utils.LastShortenedLink;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetLastShortenedLinksResponse implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("items")
    @Required
    private List<LastShortenedLink> items;
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetLastShortenedLinksResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<LastShortenedLink> getItems() {
        return this.items;
    }
    
    public GetLastShortenedLinksResponse setItems(final List<LastShortenedLink> items) {
        this.items = items;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.count, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetLastShortenedLinksResponse getLastShortenedLinksResponse = (GetLastShortenedLinksResponse)o;
        return Objects.equals(this.count, getLastShortenedLinksResponse.count) && Objects.equals(this.items, getLastShortenedLinksResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetLastShortenedLinksResponse{");
        sb.append("count=").append(this.count);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
