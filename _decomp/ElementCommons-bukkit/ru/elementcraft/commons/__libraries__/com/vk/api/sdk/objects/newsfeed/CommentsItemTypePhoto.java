// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.PhotoSizes;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.RepostsInfo;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Likes;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.Image;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.PropertyExists;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.ObjectCount;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class CommentsItemTypePhoto extends CommentsItemBase implements CommentsItem, Validable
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
    private CommentsItemTypePhotoVerticalAlign verticalAlign;
    @SerializedName("width")
    private Integer width;
    
    public String getAccessKey() {
        return this.accessKey;
    }
    
    public CommentsItemTypePhoto setAccessKey(final String accessKey) {
        this.accessKey = accessKey;
        return this;
    }
    
    public Integer getAlbumId() {
        return this.albumId;
    }
    
    public CommentsItemTypePhoto setAlbumId(final Integer albumId) {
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
    
    public CommentsItemTypePhoto setComments(final ObjectCount comments) {
        this.comments = comments;
        return this;
    }
    
    public Boolean getHasTags() {
        return this.hasTags;
    }
    
    public CommentsItemTypePhoto setHasTags(final Boolean hasTags) {
        this.hasTags = hasTags;
        return this;
    }
    
    public Integer getHeight() {
        return this.height;
    }
    
    public CommentsItemTypePhoto setHeight(final Integer height) {
        this.height = height;
        return this;
    }
    
    public boolean isHidden() {
        return this.hidden == PropertyExists.PROPERTY_EXISTS;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public CommentsItemTypePhoto setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public List<Image> getImages() {
        return this.images;
    }
    
    public CommentsItemTypePhoto setImages(final List<Image> images) {
        this.images = images;
        return this;
    }
    
    public Number getLat() {
        return this.lat;
    }
    
    public CommentsItemTypePhoto setLat(final Number lat) {
        this.lat = lat;
        return this;
    }
    
    public Likes getLikes() {
        return this.likes;
    }
    
    public CommentsItemTypePhoto setLikes(final Likes likes) {
        this.likes = likes;
        return this;
    }
    
    public Number getLng() {
        return this.lng;
    }
    
    public CommentsItemTypePhoto setLng(final Number lng) {
        this.lng = lng;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public CommentsItemTypePhoto setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public URI getPhoto256() {
        return this.photo256;
    }
    
    public CommentsItemTypePhoto setPhoto256(final URI photo256) {
        this.photo256 = photo256;
        return this;
    }
    
    public String getPlace() {
        return this.place;
    }
    
    public CommentsItemTypePhoto setPlace(final String place) {
        this.place = place;
        return this;
    }
    
    public Integer getRealOffset() {
        return this.realOffset;
    }
    
    public CommentsItemTypePhoto setRealOffset(final Integer realOffset) {
        this.realOffset = realOffset;
        return this;
    }
    
    public RepostsInfo getReposts() {
        return this.reposts;
    }
    
    public CommentsItemTypePhoto setReposts(final RepostsInfo reposts) {
        this.reposts = reposts;
        return this;
    }
    
    public List<PhotoSizes> getSizes() {
        return this.sizes;
    }
    
    public CommentsItemTypePhoto setSizes(final List<PhotoSizes> sizes) {
        this.sizes = sizes;
        return this;
    }
    
    public String getSquareCrop() {
        return this.squareCrop;
    }
    
    public CommentsItemTypePhoto setSquareCrop(final String squareCrop) {
        this.squareCrop = squareCrop;
        return this;
    }
    
    public ObjectCount getTags() {
        return this.tags;
    }
    
    public CommentsItemTypePhoto setTags(final ObjectCount tags) {
        this.tags = tags;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public CommentsItemTypePhoto setText(final String text) {
        this.text = text;
        return this;
    }
    
    public String getThumbHash() {
        return this.thumbHash;
    }
    
    public CommentsItemTypePhoto setThumbHash(final String thumbHash) {
        this.thumbHash = thumbHash;
        return this;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public CommentsItemTypePhoto setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    public CommentsItemTypePhotoVerticalAlign getVerticalAlign() {
        return this.verticalAlign;
    }
    
    public CommentsItemTypePhoto setVerticalAlign(final CommentsItemTypePhotoVerticalAlign verticalAlign) {
        this.verticalAlign = verticalAlign;
        return this;
    }
    
    public Integer getWidth() {
        return this.width;
    }
    
    public CommentsItemTypePhoto setWidth(final Integer width) {
        this.width = width;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.hidden, this.albumId, this.ownerId, this.realOffset, this.sizes, this.hasTags, this.canComment, this.id, this.place, this.text, this.squareCrop, this.lat, this.height, this.likes, this.verticalAlign, this.images, this.comments, this.lng, this.photo256, this.userId, this.tags, this.accessKey, this.width, this.thumbHash, this.reposts);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CommentsItemTypePhoto commentsItemTypePhoto = (CommentsItemTypePhoto)o;
        return Objects.equals(this.hidden, commentsItemTypePhoto.hidden) && Objects.equals(this.ownerId, commentsItemTypePhoto.ownerId) && Objects.equals(this.lng, commentsItemTypePhoto.lng) && Objects.equals(this.canComment, commentsItemTypePhoto.canComment) && Objects.equals(this.sizes, commentsItemTypePhoto.sizes) && Objects.equals(this.id, commentsItemTypePhoto.id) && Objects.equals(this.place, commentsItemTypePhoto.place) && Objects.equals(this.text, commentsItemTypePhoto.text) && Objects.equals(this.lat, commentsItemTypePhoto.lat) && Objects.equals(this.height, commentsItemTypePhoto.height) && Objects.equals(this.likes, commentsItemTypePhoto.likes) && Objects.equals(this.images, commentsItemTypePhoto.images) && Objects.equals(this.comments, commentsItemTypePhoto.comments) && Objects.equals(this.verticalAlign, commentsItemTypePhoto.verticalAlign) && Objects.equals(this.tags, commentsItemTypePhoto.tags) && Objects.equals(this.realOffset, commentsItemTypePhoto.realOffset) && Objects.equals(this.userId, commentsItemTypePhoto.userId) && Objects.equals(this.accessKey, commentsItemTypePhoto.accessKey) && Objects.equals(this.width, commentsItemTypePhoto.width) && Objects.equals(this.albumId, commentsItemTypePhoto.albumId) && Objects.equals(this.hasTags, commentsItemTypePhoto.hasTags) && Objects.equals(this.squareCrop, commentsItemTypePhoto.squareCrop) && Objects.equals(this.thumbHash, commentsItemTypePhoto.thumbHash) && Objects.equals(this.photo256, commentsItemTypePhoto.photo256) && Objects.equals(this.reposts, commentsItemTypePhoto.reposts);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("CommentsItemTypePhoto{");
        sb.append("hidden=").append(this.hidden);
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
