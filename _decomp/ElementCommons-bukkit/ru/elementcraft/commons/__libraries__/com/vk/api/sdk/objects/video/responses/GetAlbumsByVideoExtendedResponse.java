// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.VideoAlbumFull;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetAlbumsByVideoExtendedResponse implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("items")
    @Required
    private List<VideoAlbumFull> items;
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetAlbumsByVideoExtendedResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<VideoAlbumFull> getItems() {
        return this.items;
    }
    
    public GetAlbumsByVideoExtendedResponse setItems(final List<VideoAlbumFull> items) {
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
        final GetAlbumsByVideoExtendedResponse getAlbumsByVideoExtendedResponse = (GetAlbumsByVideoExtendedResponse)o;
        return Objects.equals(this.count, getAlbumsByVideoExtendedResponse.count) && Objects.equals(this.items, getAlbumsByVideoExtendedResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetAlbumsByVideoExtendedResponse{");
        sb.append("count=").append(this.count);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
