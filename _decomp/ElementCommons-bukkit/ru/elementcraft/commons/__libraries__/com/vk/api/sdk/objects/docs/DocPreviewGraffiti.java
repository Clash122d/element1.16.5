// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.docs;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class DocPreviewGraffiti implements Validable
{
    @SerializedName("height")
    @Required
    private Integer height;
    @SerializedName("src")
    @Required
    private URI src;
    @SerializedName("width")
    @Required
    private Integer width;
    
    public Integer getHeight() {
        return this.height;
    }
    
    public DocPreviewGraffiti setHeight(final Integer height) {
        this.height = height;
        return this;
    }
    
    public URI getSrc() {
        return this.src;
    }
    
    public DocPreviewGraffiti setSrc(final URI src) {
        this.src = src;
        return this;
    }
    
    public Integer getWidth() {
        return this.width;
    }
    
    public DocPreviewGraffiti setWidth(final Integer width) {
        this.width = width;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.src, this.width, this.height);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final DocPreviewGraffiti docPreviewGraffiti = (DocPreviewGraffiti)o;
        return Objects.equals(this.src, docPreviewGraffiti.src) && Objects.equals(this.width, docPreviewGraffiti.width) && Objects.equals(this.height, docPreviewGraffiti.height);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("DocPreviewGraffiti{");
        sb.append("src=").append(this.src);
        sb.append(", width=").append(this.width);
        sb.append(", height=").append(this.height);
        sb.append('}');
        return sb.toString();
    }
}
