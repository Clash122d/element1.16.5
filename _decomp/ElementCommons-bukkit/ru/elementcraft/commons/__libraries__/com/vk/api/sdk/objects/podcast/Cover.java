// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.podcast;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.PhotoSizes;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Cover implements Validable
{
    @SerializedName("sizes")
    private List<PhotoSizes> sizes;
    
    public List<PhotoSizes> getSizes() {
        return this.sizes;
    }
    
    public Cover setSizes(final List<PhotoSizes> sizes) {
        this.sizes = sizes;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.sizes);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Cover cover = (Cover)o;
        return Objects.equals(this.sizes, cover.sizes);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Cover{");
        sb.append("sizes=").append(this.sizes);
        sb.append('}');
        return sb.toString();
    }
}
