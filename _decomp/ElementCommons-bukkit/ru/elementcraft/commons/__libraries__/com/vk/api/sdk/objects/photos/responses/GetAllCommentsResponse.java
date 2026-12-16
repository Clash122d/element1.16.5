// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.WallComment;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetAllCommentsResponse implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("items")
    @Required
    private List<WallComment> items;
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetAllCommentsResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<WallComment> getItems() {
        return this.items;
    }
    
    public GetAllCommentsResponse setItems(final List<WallComment> items) {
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
        final GetAllCommentsResponse getAllCommentsResponse = (GetAllCommentsResponse)o;
        return Objects.equals(this.count, getAllCommentsResponse.count) && Objects.equals(this.items, getAllCommentsResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetAllCommentsResponse{");
        sb.append("count=").append(this.count);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
