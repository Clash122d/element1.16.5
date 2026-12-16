// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class CreateTargetPixelResponse implements Validable
{
    @SerializedName("id")
    private Integer id;
    @SerializedName("pixel")
    private String pixel;
    
    public Integer getId() {
        return this.id;
    }
    
    public CreateTargetPixelResponse setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public String getPixel() {
        return this.pixel;
    }
    
    public CreateTargetPixelResponse setPixel(final String pixel) {
        this.pixel = pixel;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.pixel);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CreateTargetPixelResponse createTargetPixelResponse = (CreateTargetPixelResponse)o;
        return Objects.equals(this.id, createTargetPixelResponse.id) && Objects.equals(this.pixel, createTargetPixelResponse.pixel);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("CreateTargetPixelResponse{");
        sb.append("id=").append(this.id);
        sb.append(", pixel='").append(this.pixel).append("'");
        sb.append('}');
        return sb.toString();
    }
}
