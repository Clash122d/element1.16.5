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

public class DocPreviewVideo implements Validable
{
    @SerializedName("file_size")
    @Required
    private Integer fileSize;
    @SerializedName("height")
    @Required
    private Integer height;
    @SerializedName("src")
    @Required
    private URI src;
    @SerializedName("width")
    @Required
    private Integer width;
    
    public Integer getFileSize() {
        return this.fileSize;
    }
    
    public DocPreviewVideo setFileSize(final Integer fileSize) {
        this.fileSize = fileSize;
        return this;
    }
    
    public Integer getHeight() {
        return this.height;
    }
    
    public DocPreviewVideo setHeight(final Integer height) {
        this.height = height;
        return this;
    }
    
    public URI getSrc() {
        return this.src;
    }
    
    public DocPreviewVideo setSrc(final URI src) {
        this.src = src;
        return this;
    }
    
    public Integer getWidth() {
        return this.width;
    }
    
    public DocPreviewVideo setWidth(final Integer width) {
        this.width = width;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.src, this.fileSize, this.width, this.height);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final DocPreviewVideo docPreviewVideo = (DocPreviewVideo)o;
        return Objects.equals(this.src, docPreviewVideo.src) && Objects.equals(this.width, docPreviewVideo.width) && Objects.equals(this.fileSize, docPreviewVideo.fileSize) && Objects.equals(this.height, docPreviewVideo.height);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("DocPreviewVideo{");
        sb.append("src=").append(this.src);
        sb.append(", width=").append(this.width);
        sb.append(", fileSize=").append(this.fileSize);
        sb.append(", height=").append(this.height);
        sb.append('}');
        return sb.toString();
    }
}
