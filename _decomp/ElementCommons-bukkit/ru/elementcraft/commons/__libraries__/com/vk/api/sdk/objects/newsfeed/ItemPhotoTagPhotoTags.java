// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.Photo;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ItemPhotoTagPhotoTags implements Validable
{
    @SerializedName("count")
    private Integer count;
    @SerializedName("items")
    private List<Photo> items;
    
    public Integer getCount() {
        return this.count;
    }
    
    public ItemPhotoTagPhotoTags setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<Photo> getItems() {
        return this.items;
    }
    
    public ItemPhotoTagPhotoTags setItems(final List<Photo> items) {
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
        final ItemPhotoTagPhotoTags itemPhotoTagPhotoTags = (ItemPhotoTagPhotoTags)o;
        return Objects.equals(this.count, itemPhotoTagPhotoTags.count) && Objects.equals(this.items, itemPhotoTagPhotoTags.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ItemPhotoTagPhotoTags{");
        sb.append("count=").append(this.count);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
