// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.Photo;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetAllResponse implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("items")
    @Required
    private List<Photo> items;
    @SerializedName("more")
    private BoolInt more;
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetAllResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<Photo> getItems() {
        return this.items;
    }
    
    public GetAllResponse setItems(final List<Photo> items) {
        this.items = items;
        return this;
    }
    
    public boolean isMore() {
        return this.more == BoolInt.YES;
    }
    
    public BoolInt getMore() {
        return this.more;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.more, this.count, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetAllResponse getAllResponse = (GetAllResponse)o;
        return Objects.equals(this.more, getAllResponse.more) && Objects.equals(this.count, getAllResponse.count) && Objects.equals(this.items, getAllResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetAllResponse{");
        sb.append("more=").append(this.more);
        sb.append(", count=").append(this.count);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
