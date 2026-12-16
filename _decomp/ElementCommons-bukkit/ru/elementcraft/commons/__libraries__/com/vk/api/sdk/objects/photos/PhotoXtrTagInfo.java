// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class PhotoXtrTagInfo implements Validable
{
    @SerializedName("access_key")
    private String accessKey;
    @SerializedName("album_id")
    @Required
    private Integer albumId;
    @SerializedName("date")
    @Required
    private Integer date;
    @SerializedName("has_tags")
    private Boolean hasTags;
    @SerializedName("height")
    private Integer height;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("lat")
    private Number lat;
    @SerializedName("long")
    private Number lng;
    @SerializedName("owner_id")
    @Required
    private Long ownerId;
    @SerializedName("photo_1280")
    private URI photo1280;
    @SerializedName("photo_130")
    private URI photo130;
    @SerializedName("photo_2560")
    private URI photo2560;
    @SerializedName("photo_604")
    private URI photo604;
    @SerializedName("photo_75")
    private URI photo75;
    @SerializedName("photo_807")
    private URI photo807;
    @SerializedName("placer_id")
    private Integer placerId;
    @SerializedName("post_id")
    private Integer postId;
    @SerializedName("sizes")
    private List<PhotoSizes> sizes;
    @SerializedName("tag_created")
    private Integer tagCreated;
    @SerializedName("tag_id")
    private Integer tagId;
    @SerializedName("text")
    private String text;
    @SerializedName("user_id")
    private Long userId;
    @SerializedName("width")
    private Integer width;
    
    public String getAccessKey() {
        return this.accessKey;
    }
    
    public PhotoXtrTagInfo setAccessKey(final String accessKey) {
        this.accessKey = accessKey;
        return this;
    }
    
    public Integer getAlbumId() {
        return this.albumId;
    }
    
    public PhotoXtrTagInfo setAlbumId(final Integer albumId) {
        this.albumId = albumId;
        return this;
    }
    
    public Integer getDate() {
        return this.date;
    }
    
    public PhotoXtrTagInfo setDate(final Integer date) {
        this.date = date;
        return this;
    }
    
    public Boolean getHasTags() {
        return this.hasTags;
    }
    
    public PhotoXtrTagInfo setHasTags(final Boolean hasTags) {
        this.hasTags = hasTags;
        return this;
    }
    
    public Integer getHeight() {
        return this.height;
    }
    
    public PhotoXtrTagInfo setHeight(final Integer height) {
        this.height = height;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public PhotoXtrTagInfo setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Number getLat() {
        return this.lat;
    }
    
    public PhotoXtrTagInfo setLat(final Number lat) {
        this.lat = lat;
        return this;
    }
    
    public Number getLng() {
        return this.lng;
    }
    
    public PhotoXtrTagInfo setLng(final Number lng) {
        this.lng = lng;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public PhotoXtrTagInfo setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public URI getPhoto1280() {
        return this.photo1280;
    }
    
    public PhotoXtrTagInfo setPhoto1280(final URI photo1280) {
        this.photo1280 = photo1280;
        return this;
    }
    
    public URI getPhoto130() {
        return this.photo130;
    }
    
    public PhotoXtrTagInfo setPhoto130(final URI photo130) {
        this.photo130 = photo130;
        return this;
    }
    
    public URI getPhoto2560() {
        return this.photo2560;
    }
    
    public PhotoXtrTagInfo setPhoto2560(final URI photo2560) {
        this.photo2560 = photo2560;
        return this;
    }
    
    public URI getPhoto604() {
        return this.photo604;
    }
    
    public PhotoXtrTagInfo setPhoto604(final URI photo604) {
        this.photo604 = photo604;
        return this;
    }
    
    public URI getPhoto75() {
        return this.photo75;
    }
    
    public PhotoXtrTagInfo setPhoto75(final URI photo75) {
        this.photo75 = photo75;
        return this;
    }
    
    public URI getPhoto807() {
        return this.photo807;
    }
    
    public PhotoXtrTagInfo setPhoto807(final URI photo807) {
        this.photo807 = photo807;
        return this;
    }
    
    public Integer getPlacerId() {
        return this.placerId;
    }
    
    public PhotoXtrTagInfo setPlacerId(final Integer placerId) {
        this.placerId = placerId;
        return this;
    }
    
    public Integer getPostId() {
        return this.postId;
    }
    
    public PhotoXtrTagInfo setPostId(final Integer postId) {
        this.postId = postId;
        return this;
    }
    
    public List<PhotoSizes> getSizes() {
        return this.sizes;
    }
    
    public PhotoXtrTagInfo setSizes(final List<PhotoSizes> sizes) {
        this.sizes = sizes;
        return this;
    }
    
    public Integer getTagCreated() {
        return this.tagCreated;
    }
    
    public PhotoXtrTagInfo setTagCreated(final Integer tagCreated) {
        this.tagCreated = tagCreated;
        return this;
    }
    
    public Integer getTagId() {
        return this.tagId;
    }
    
    public PhotoXtrTagInfo setTagId(final Integer tagId) {
        this.tagId = tagId;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public PhotoXtrTagInfo setText(final String text) {
        this.text = text;
        return this;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public PhotoXtrTagInfo setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    public Integer getWidth() {
        return this.width;
    }
    
    public PhotoXtrTagInfo setWidth(final Integer width) {
        this.width = width;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.photo604, this.lng, this.tagId, this.photo807, this.photo1280, this.albumId, this.photo2560, this.placerId, this.postId, this.ownerId, this.userId, this.photo75, this.sizes, this.accessKey, this.photo130, this.width, this.hasTags, this.tagCreated, this.id, this.text, this.lat, this.height);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PhotoXtrTagInfo photoXtrTagInfo = (PhotoXtrTagInfo)o;
        return Objects.equals(this.date, photoXtrTagInfo.date) && Objects.equals(this.ownerId, photoXtrTagInfo.ownerId) && Objects.equals(this.photo75, photoXtrTagInfo.photo75) && Objects.equals(this.photo2560, photoXtrTagInfo.photo2560) && Objects.equals(this.photo807, photoXtrTagInfo.photo807) && Objects.equals(this.lng, photoXtrTagInfo.lng) && Objects.equals(this.placerId, photoXtrTagInfo.placerId) && Objects.equals(this.postId, photoXtrTagInfo.postId) && Objects.equals(this.sizes, photoXtrTagInfo.sizes) && Objects.equals(this.photo604, photoXtrTagInfo.photo604) && Objects.equals(this.userId, photoXtrTagInfo.userId) && Objects.equals(this.accessKey, photoXtrTagInfo.accessKey) && Objects.equals(this.tagCreated, photoXtrTagInfo.tagCreated) && Objects.equals(this.width, photoXtrTagInfo.width) && Objects.equals(this.photo1280, photoXtrTagInfo.photo1280) && Objects.equals(this.photo130, photoXtrTagInfo.photo130) && Objects.equals(this.tagId, photoXtrTagInfo.tagId) && Objects.equals(this.albumId, photoXtrTagInfo.albumId) && Objects.equals(this.hasTags, photoXtrTagInfo.hasTags) && Objects.equals(this.id, photoXtrTagInfo.id) && Objects.equals(this.text, photoXtrTagInfo.text) && Objects.equals(this.lat, photoXtrTagInfo.lat) && Objects.equals(this.height, photoXtrTagInfo.height);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("PhotoXtrTagInfo{");
        sb.append("date=").append(this.date);
        sb.append(", ownerId=").append(this.ownerId);
        sb.append(", photo75=").append(this.photo75);
        sb.append(", photo2560=").append(this.photo2560);
        sb.append(", photo807=").append(this.photo807);
        sb.append(", lng=").append(this.lng);
        sb.append(", placerId=").append(this.placerId);
        sb.append(", postId=").append(this.postId);
        sb.append(", sizes=").append(this.sizes);
        sb.append(", photo604=").append(this.photo604);
        sb.append(", userId=").append(this.userId);
        sb.append(", accessKey='").append(this.accessKey).append("'");
        sb.append(", tagCreated=").append(this.tagCreated);
        sb.append(", width=").append(this.width);
        sb.append(", photo1280=").append(this.photo1280);
        sb.append(", photo130=").append(this.photo130);
        sb.append(", tagId=").append(this.tagId);
        sb.append(", albumId=").append(this.albumId);
        sb.append(", hasTags=").append(this.hasTags);
        sb.append(", id=").append(this.id);
        sb.append(", text='").append(this.text).append("'");
        sb.append(", lat=").append(this.lat);
        sb.append(", height=").append(this.height);
        sb.append('}');
        return sb.toString();
    }
}
