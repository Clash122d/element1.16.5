// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.RepostsInfo;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Likes;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.PropertyExists;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.ObjectCount;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Photo implements Validable
{
    @SerializedName("access_key")
    private String accessKey;
    @SerializedName("album_id")
    @Required
    private Integer albumId;
    @SerializedName("can_comment")
    private BoolInt canComment;
    @SerializedName("comments")
    private ObjectCount comments;
    @SerializedName("date")
    @Required
    private Integer date;
    @SerializedName("has_tags")
    @Required
    private Boolean hasTags;
    @SerializedName("height")
    private Integer height;
    @SerializedName("hidden")
    private PropertyExists hidden;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("images")
    private List<Image> images;
    @SerializedName("lat")
    private Number lat;
    @SerializedName("likes")
    private Likes likes;
    @SerializedName("long")
    private Number lng;
    @SerializedName("owner_id")
    @Required
    private Long ownerId;
    @SerializedName("photo_256")
    private URI photo256;
    @SerializedName("place")
    private String place;
    @SerializedName("post_id")
    private Integer postId;
    @SerializedName("real_offset")
    private Integer realOffset;
    @SerializedName("reposts")
    private RepostsInfo reposts;
    @SerializedName("sizes")
    private List<PhotoSizes> sizes;
    @SerializedName("square_crop")
    private String squareCrop;
    @SerializedName("tags")
    private ObjectCount tags;
    @SerializedName("text")
    private String text;
    @SerializedName("thumb_hash")
    private String thumbHash;
    @SerializedName("user_id")
    private Long userId;
    @SerializedName("vertical_align")
    private PhotoVerticalAlign verticalAlign;
    @SerializedName("width")
    private Integer width;
    
    public String getAccessKey() {
        return this.accessKey;
    }
    
    public Photo setAccessKey(final String accessKey) {
        this.accessKey = accessKey;
        return this;
    }
    
    public Integer getAlbumId() {
        return this.albumId;
    }
    
    public Photo setAlbumId(final Integer albumId) {
        this.albumId = albumId;
        return this;
    }
    
    public boolean canComment() {
        return this.canComment == BoolInt.YES;
    }
    
    public BoolInt getCanComment() {
        return this.canComment;
    }
    
    public ObjectCount getComments() {
        return this.comments;
    }
    
    public Photo setComments(final ObjectCount comments) {
        this.comments = comments;
        return this;
    }
    
    public Integer getDate() {
        return this.date;
    }
    
    public Photo setDate(final Integer date) {
        this.date = date;
        return this;
    }
    
    public Boolean getHasTags() {
        return this.hasTags;
    }
    
    public Photo setHasTags(final Boolean hasTags) {
        this.hasTags = hasTags;
        return this;
    }
    
    public Integer getHeight() {
        return this.height;
    }
    
    public Photo setHeight(final Integer height) {
        this.height = height;
        return this;
    }
    
    public boolean isHidden() {
        return this.hidden == PropertyExists.PROPERTY_EXISTS;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public Photo setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public List<Image> getImages() {
        return this.images;
    }
    
    public Photo setImages(final List<Image> images) {
        this.images = images;
        return this;
    }
    
    public Number getLat() {
        return this.lat;
    }
    
    public Photo setLat(final Number lat) {
        this.lat = lat;
        return this;
    }
    
    public Likes getLikes() {
        return this.likes;
    }
    
    public Photo setLikes(final Likes likes) {
        this.likes = likes;
        return this;
    }
    
    public Number getLng() {
        return this.lng;
    }
    
    public Photo setLng(final Number lng) {
        this.lng = lng;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public Photo setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public URI getPhoto256() {
        return this.photo256;
    }
    
    public Photo setPhoto256(final URI photo256) {
        this.photo256 = photo256;
        return this;
    }
    
    public String getPlace() {
        return this.place;
    }
    
    public Photo setPlace(final String place) {
        this.place = place;
        return this;
    }
    
    public Integer getPostId() {
        return this.postId;
    }
    
    public Photo setPostId(final Integer postId) {
        this.postId = postId;
        return this;
    }
    
    public Integer getRealOffset() {
        return this.realOffset;
    }
    
    public Photo setRealOffset(final Integer realOffset) {
        this.realOffset = realOffset;
        return this;
    }
    
    public RepostsInfo getReposts() {
        return this.reposts;
    }
    
    public Photo setReposts(final RepostsInfo reposts) {
        this.reposts = reposts;
        return this;
    }
    
    public List<PhotoSizes> getSizes() {
        return this.sizes;
    }
    
    public Photo setSizes(final List<PhotoSizes> sizes) {
        this.sizes = sizes;
        return this;
    }
    
    public String getSquareCrop() {
        return this.squareCrop;
    }
    
    public Photo setSquareCrop(final String squareCrop) {
        this.squareCrop = squareCrop;
        return this;
    }
    
    public ObjectCount getTags() {
        return this.tags;
    }
    
    public Photo setTags(final ObjectCount tags) {
        this.tags = tags;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public Photo setText(final String text) {
        this.text = text;
        return this;
    }
    
    public String getThumbHash() {
        return this.thumbHash;
    }
    
    public Photo setThumbHash(final String thumbHash) {
        this.thumbHash = thumbHash;
        return this;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public Photo setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    public PhotoVerticalAlign getVerticalAlign() {
        return this.verticalAlign;
    }
    
    public Photo setVerticalAlign(final PhotoVerticalAlign verticalAlign) {
        this.verticalAlign = verticalAlign;
        return this;
    }
    
    public Integer getWidth() {
        return this.width;
    }
    
    public Photo setWidth(final Integer width) {
        this.width = width;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.hidden, this.albumId, this.ownerId, this.realOffset, this.sizes, this.hasTags, this.canComment, this.id, this.place, this.text, this.squareCrop, this.lat, this.height, this.likes, this.verticalAlign, this.images, this.comments, this.lng, this.photo256, this.postId, this.userId, this.tags, this.accessKey, this.width, this.thumbHash, this.reposts);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Photo photo = (Photo)o;
        return Objects.equals(this.date, photo.date) && Objects.equals(this.hidden, photo.hidden) && Objects.equals(this.ownerId, photo.ownerId) && Objects.equals(this.lng, photo.lng) && Objects.equals(this.canComment, photo.canComment) && Objects.equals(this.sizes, photo.sizes) && Objects.equals(this.id, photo.id) && Objects.equals(this.place, photo.place) && Objects.equals(this.text, photo.text) && Objects.equals(this.lat, photo.lat) && Objects.equals(this.height, photo.height) && Objects.equals(this.likes, photo.likes) && Objects.equals(this.images, photo.images) && Objects.equals(this.comments, photo.comments) && Objects.equals(this.verticalAlign, photo.verticalAlign) && Objects.equals(this.tags, photo.tags) && Objects.equals(this.realOffset, photo.realOffset) && Objects.equals(this.postId, photo.postId) && Objects.equals(this.userId, photo.userId) && Objects.equals(this.accessKey, photo.accessKey) && Objects.equals(this.width, photo.width) && Objects.equals(this.albumId, photo.albumId) && Objects.equals(this.hasTags, photo.hasTags) && Objects.equals(this.squareCrop, photo.squareCrop) && Objects.equals(this.thumbHash, photo.thumbHash) && Objects.equals(this.photo256, photo.photo256) && Objects.equals(this.reposts, photo.reposts);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Photo{");
        sb.append("date=").append(this.date);
        sb.append(", hidden=").append(this.hidden);
        sb.append(", ownerId=").append(this.ownerId);
        sb.append(", lng=").append(this.lng);
        sb.append(", canComment=").append(this.canComment);
        sb.append(", sizes=").append(this.sizes);
        sb.append(", id=").append(this.id);
        sb.append(", place='").append(this.place).append("'");
        sb.append(", text='").append(this.text).append("'");
        sb.append(", lat=").append(this.lat);
        sb.append(", height=").append(this.height);
        sb.append(", likes=").append(this.likes);
        sb.append(", images=").append(this.images);
        sb.append(", comments=").append(this.comments);
        sb.append(", verticalAlign='").append(this.verticalAlign).append("'");
        sb.append(", tags=").append(this.tags);
        sb.append(", realOffset=").append(this.realOffset);
        sb.append(", postId=").append(this.postId);
        sb.append(", userId=").append(this.userId);
        sb.append(", accessKey='").append(this.accessKey).append("'");
        sb.append(", width=").append(this.width);
        sb.append(", albumId=").append(this.albumId);
        sb.append(", hasTags=").append(this.hasTags);
        sb.append(", squareCrop='").append(this.squareCrop).append("'");
        sb.append(", thumbHash='").append(this.thumbHash).append("'");
        sb.append(", photo256=").append(this.photo256);
        sb.append(", reposts=").append(this.reposts);
        sb.append('}');
        return sb.toString();
    }
}
