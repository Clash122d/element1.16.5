// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.appwidgets;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Image;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Photo implements Validable
{
    @SerializedName("id")
    @Required
    private String id;
    @SerializedName("images")
    @Required
    private List<Image> images;
    
    public String getId() {
        return this.id;
    }
    
    public Photo setId(final String id) {
        this.id = id;
        return this;
    }
    
    public List<Image> getImages() {
        return this.images;
    }
    
    public Photo setImages(final List<Image> images) {
        this.images = images;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.images, this.id);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Photo photo = (Photo)o;
        return Objects.equals(this.images, photo.images) && Objects.equals(this.id, photo.id);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Photo{");
        sb.append("images=").append(this.images);
        sb.append(", id='").append(this.id).append("'");
        sb.append('}');
        return sb.toString();
    }
}
