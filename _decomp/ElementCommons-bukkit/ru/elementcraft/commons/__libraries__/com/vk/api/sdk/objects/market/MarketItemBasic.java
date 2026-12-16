// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class MarketItemBasic implements Validable
{
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("is_favorite")
    private Boolean isFavorite;
    @SerializedName("owner_id")
    @Required
    private Long ownerId;
    @SerializedName("price")
    @Required
    private Price price;
    @SerializedName("thumb_photo")
    private URI thumbPhoto;
    @SerializedName("title")
    @Required
    private String title;
    
    public Integer getId() {
        return this.id;
    }
    
    public MarketItemBasic setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Boolean getIsFavorite() {
        return this.isFavorite;
    }
    
    public MarketItemBasic setIsFavorite(final Boolean isFavorite) {
        this.isFavorite = isFavorite;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public MarketItemBasic setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public Price getPrice() {
        return this.price;
    }
    
    public MarketItemBasic setPrice(final Price price) {
        this.price = price;
        return this;
    }
    
    public URI getThumbPhoto() {
        return this.thumbPhoto;
    }
    
    public MarketItemBasic setThumbPhoto(final URI thumbPhoto) {
        this.thumbPhoto = thumbPhoto;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public MarketItemBasic setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.thumbPhoto, this.price, this.id, this.ownerId, this.title, this.isFavorite);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MarketItemBasic marketItemBasic = (MarketItemBasic)o;
        return Objects.equals(this.thumbPhoto, marketItemBasic.thumbPhoto) && Objects.equals(this.isFavorite, marketItemBasic.isFavorite) && Objects.equals(this.ownerId, marketItemBasic.ownerId) && Objects.equals(this.price, marketItemBasic.price) && Objects.equals(this.id, marketItemBasic.id) && Objects.equals(this.title, marketItemBasic.title);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("MarketItemBasic{");
        sb.append("thumbPhoto=").append(this.thumbPhoto);
        sb.append(", isFavorite=").append(this.isFavorite);
        sb.append(", ownerId=").append(this.ownerId);
        sb.append(", price=").append(this.price);
        sb.append(", id=").append(this.id);
        sb.append(", title='").append(this.title).append("'");
        sb.append('}');
        return sb.toString();
    }
}
