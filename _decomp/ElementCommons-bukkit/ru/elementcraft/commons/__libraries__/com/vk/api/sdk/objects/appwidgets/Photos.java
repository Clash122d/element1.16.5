// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.appwidgets;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Photos implements Validable
{
    @SerializedName("count")
    private Integer count;
    @SerializedName("items")
    private List<Photo> items;
    
    public Integer getCount() {
        return this.count;
    }
    
    public Photos setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<Photo> getItems() {
        return this.items;
    }
    
    public Photos setItems(final List<Photo> items) {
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
        final Photos photos = (Photos)o;
        return Objects.equals(this.count, photos.count) && Objects.equals(this.items, photos.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Photos{");
        sb.append("count=").append(this.count);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
