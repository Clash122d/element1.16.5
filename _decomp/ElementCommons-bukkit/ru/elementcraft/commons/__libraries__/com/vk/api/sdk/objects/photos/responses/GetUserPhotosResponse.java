// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.Photo;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetUserPhotosResponse implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("items")
    @Required
    private List<Photo> items;
    @SerializedName("next_from")
    private String nextFrom;
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetUserPhotosResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<Photo> getItems() {
        return this.items;
    }
    
    public GetUserPhotosResponse setItems(final List<Photo> items) {
        this.items = items;
        return this;
    }
    
    public String getNextFrom() {
        return this.nextFrom;
    }
    
    public GetUserPhotosResponse setNextFrom(final String nextFrom) {
        this.nextFrom = nextFrom;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.count, this.nextFrom, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetUserPhotosResponse getUserPhotosResponse = (GetUserPhotosResponse)o;
        return Objects.equals(this.nextFrom, getUserPhotosResponse.nextFrom) && Objects.equals(this.count, getUserPhotosResponse.count) && Objects.equals(this.items, getUserPhotosResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetUserPhotosResponse{");
        sb.append("nextFrom='").append(this.nextFrom).append("'");
        sb.append(", count=").append(this.count);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
