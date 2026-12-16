// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class AddAlbumResponse implements Validable
{
    @SerializedName("albums_count")
    private Integer albumsCount;
    @SerializedName("market_album_id")
    private Integer marketAlbumId;
    
    public Integer getAlbumsCount() {
        return this.albumsCount;
    }
    
    public AddAlbumResponse setAlbumsCount(final Integer albumsCount) {
        this.albumsCount = albumsCount;
        return this;
    }
    
    public Integer getMarketAlbumId() {
        return this.marketAlbumId;
    }
    
    public AddAlbumResponse setMarketAlbumId(final Integer marketAlbumId) {
        this.marketAlbumId = marketAlbumId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.albumsCount, this.marketAlbumId);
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
        return Objects.equals(this.marketAlbumId, addAlbumResponse.marketAlbumId) && Objects.equals(this.albumsCount, addAlbumResponse.albumsCount);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("AddAlbumResponse{");
        sb.append("marketAlbumId=").append(this.marketAlbumId);
        sb.append(", albumsCount=").append(this.albumsCount);
        sb.append('}');
        return sb.toString();
    }
}
