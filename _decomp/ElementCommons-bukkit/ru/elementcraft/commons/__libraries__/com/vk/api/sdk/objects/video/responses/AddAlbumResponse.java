// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class AddAlbumResponse implements Validable
{
    @SerializedName("album_id")
    @Required
    private Integer albumId;
    
    public Integer getAlbumId() {
        return this.albumId;
    }
    
    public AddAlbumResponse setAlbumId(final Integer albumId) {
        this.albumId = albumId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.albumId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final AddAlbumResponse addAlbumResponse = (AddAlbumResponse)o;
        return Objects.equals(this.albumId, addAlbumResponse.albumId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("AddAlbumResponse{");
        sb.append("albumId=").append(this.albumId);
        sb.append('}');
        return sb.toString();
    }
}
