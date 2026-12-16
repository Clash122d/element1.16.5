// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.Photo;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class MarketAlbum implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("is_blur_enabled")
    private Boolean isBlurEnabled;
    @SerializedName("is_hidden")
    private Boolean isHidden;
    @SerializedName("is_main")
    private Boolean isMain;
    @SerializedName("owner_id")
    @Required
    private Long ownerId;
    @SerializedName("photo")
    private Photo photo;
    @SerializedName("title")
    @Required
    private String title;
    @SerializedName("type")
    private MarketAlbumType type;
    @SerializedName("updated_time")
    @Required
    private Integer updatedTime;
    
    public Integer getCount() {
        return this.count;
    }
    
    public MarketAlbum setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public MarketAlbum setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Boolean getIsBlurEnabled() {
        return this.isBlurEnabled;
    }
    
    public MarketAlbum setIsBlurEnabled(final Boolean isBlurEnabled) {
        this.isBlurEnabled = isBlurEnabled;
        return this;
    }
    
    public Boolean getIsHidden() {
        return this.isHidden;
    }
    
    public MarketAlbum setIsHidden(final Boolean isHidden) {
        this.isHidden = isHidden;
        return this;
    }
    
    public Boolean getIsMain() {
        return this.isMain;
    }
    
    public MarketAlbum setIsMain(final Boolean isMain) {
        this.isMain = isMain;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public MarketAlbum setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public Photo getPhoto() {
        return this.photo;
    }
    
    public MarketAlbum setPhoto(final Photo photo) {
        this.photo = photo;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public MarketAlbum setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    public MarketAlbumType getType() {
        return this.type;
    }
    
    public MarketAlbum setType(final MarketAlbumType type) {
        this.type = type;
        return this;
    }
    
    public Integer getUpdatedTime() {
        return this.updatedTime;
    }
    
    public MarketAlbum setUpdatedTime(final Integer updatedTime) {
        this.updatedTime = updatedTime;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.updatedTime, this.isBlurEnabled, this.isMain, this.count, this.photo, this.id, this.ownerId, this.title, this.type, this.isHidden);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MarketAlbum marketAlbum = (MarketAlbum)o;
        return Objects.equals(this.updatedTime, marketAlbum.updatedTime) && Objects.equals(this.ownerId, marketAlbum.ownerId) && Objects.equals(this.isMain, marketAlbum.isMain) && Objects.equals(this.count, marketAlbum.count) && Objects.equals(this.isHidden, marketAlbum.isHidden) && Objects.equals(this.photo, marketAlbum.photo) && Objects.equals(this.id, marketAlbum.id) && Objects.equals(this.isBlurEnabled, marketAlbum.isBlurEnabled) && Objects.equals(this.title, marketAlbum.title) && Objects.equals(this.type, marketAlbum.type);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("MarketAlbum{");
        sb.append("updatedTime=").append(this.updatedTime);
        sb.append(", ownerId=").append(this.ownerId);
        sb.append(", isMain=").append(this.isMain);
        sb.append(", count=").append(this.count);
        sb.append(", isHidden=").append(this.isHidden);
        sb.append(", photo=").append(this.photo);
        sb.append(", id=").append(this.id);
        sb.append(", isBlurEnabled=").append(this.isBlurEnabled);
        sb.append(", title='").append(this.title).append("'");
        sb.append(", type=").append(this.type);
        sb.append('}');
        return sb.toString();
    }
}
