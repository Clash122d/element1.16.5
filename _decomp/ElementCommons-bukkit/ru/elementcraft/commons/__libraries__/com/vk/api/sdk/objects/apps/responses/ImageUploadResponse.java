// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ImageUploadResponse implements Validable
{
    @SerializedName("hash")
    private String hash;
    @SerializedName("image")
    private String image;
    
    public String getHash() {
        return this.hash;
    }
    
    public ImageUploadResponse setHash(final String hash) {
        this.hash = hash;
        return this;
    }
    
    public String getImage() {
        return this.image;
    }
    
    public ImageUploadResponse setImage(final String image) {
        this.image = image;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.image, this.hash);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ImageUploadResponse imageUploadResponse = (ImageUploadResponse)o;
        return Objects.equals(this.image, imageUploadResponse.image) && Objects.equals(this.hash, imageUploadResponse.hash);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ImageUploadResponse{");
        sb.append("image='").append(this.image).append("'");
        sb.append(", hash='").append(this.hash).append("'");
        sb.append('}');
        return sb.toString();
    }
}
