// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.docs;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class DocPreviewPhoto implements Validable
{
    @SerializedName("sizes")
    private List<DocPreviewPhotoSizes> sizes;
    
    public List<DocPreviewPhotoSizes> getSizes() {
        return this.sizes;
    }
    
    public DocPreviewPhoto setSizes(final List<DocPreviewPhotoSizes> sizes) {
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
        final DocPreviewPhoto docPreviewPhoto = (DocPreviewPhoto)o;
        return Objects.equals(this.sizes, docPreviewPhoto.sizes);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("DocPreviewPhoto{");
        sb.append("sizes=").append(this.sizes);
        sb.append('}');
        return sb.toString();
    }
}
