// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.net.URI;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class PhotoAlbumFull implements Validable
{
    @SerializedName("can_delete")
    private Boolean canDelete;
    @SerializedName("can_include_to_feed")
    private Boolean canIncludeToFeed;
    @SerializedName("can_upload")
    private BoolInt canUpload;
    @SerializedName("comments_disabled")
    private BoolInt commentsDisabled;
    @SerializedName("created")
    private Integer created;
    @SerializedName("description")
    private String description;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("is_locked")
    private Boolean isLocked;
    @SerializedName("owner_id")
    @Required
    private Long ownerId;
    @SerializedName("size")
    @Required
    private Integer size;
    @SerializedName("sizes")
    private List<PhotoSizes> sizes;
    @SerializedName("thumb_id")
    private Integer thumbId;
    @SerializedName("thumb_is_last")
    private BoolInt thumbIsLast;
    @SerializedName("thumb_src")
    private URI thumbSrc;
    @SerializedName("title")
    @Required
    private String title;
    @SerializedName("updated")
    private Integer updated;
    @SerializedName("upload_by_admins_only")
    private BoolInt uploadByAdminsOnly;
    
    public Boolean getCanDelete() {
        return this.canDelete;
    }
    
    public PhotoAlbumFull setCanDelete(final Boolean canDelete) {
        this.canDelete = canDelete;
        return this;
    }
    
    public Boolean getCanIncludeToFeed() {
        return this.canIncludeToFeed;
    }
    
    public PhotoAlbumFull setCanIncludeToFeed(final Boolean canIncludeToFeed) {
        this.canIncludeToFeed = canIncludeToFeed;
        return this;
    }
    
    public boolean canUpload() {
        return this.canUpload == BoolInt.YES;
    }
    
    public BoolInt getCanUpload() {
        return this.canUpload;
    }
    
    public boolean isCommentsDisabled() {
        return this.commentsDisabled == BoolInt.YES;
    }
    
    public BoolInt getCommentsDisabled() {
        return this.commentsDisabled;
    }
    
    public Integer getCreated() {
        return this.created;
    }
    
    public PhotoAlbumFull setCreated(final Integer created) {
        this.created = created;
        return this;
    }
    
    public String getDescription() {
        return this.description;
    }
    
    public PhotoAlbumFull setDescription(final String description) {
        this.description = description;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public PhotoAlbumFull setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Boolean getIsLocked() {
        return this.isLocked;
    }
    
    public PhotoAlbumFull setIsLocked(final Boolean isLocked) {
        this.isLocked = isLocked;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public PhotoAlbumFull setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public Integer getSize() {
        return this.size;
    }
    
    public PhotoAlbumFull setSize(final Integer size) {
        this.size = size;
        return this;
    }
    
    public List<PhotoSizes> getSizes() {
        return this.sizes;
    }
    
    public PhotoAlbumFull setSizes(final List<PhotoSizes> sizes) {
        this.sizes = sizes;
        return this;
    }
    
    public Integer getThumbId() {
        return this.thumbId;
    }
    
    public PhotoAlbumFull setThumbId(final Integer thumbId) {
        this.thumbId = thumbId;
        return this;
    }
    
    public boolean isThumbIsLast() {
        return this.thumbIsLast == BoolInt.YES;
    }
    
    public BoolInt getThumbIsLast() {
        return this.thumbIsLast;
    }
    
    public URI getThumbSrc() {
        return this.thumbSrc;
    }
    
    public PhotoAlbumFull setThumbSrc(final URI thumbSrc) {
        this.thumbSrc = thumbSrc;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public PhotoAlbumFull setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    public Integer getUpdated() {
        return this.updated;
    }
    
    public PhotoAlbumFull setUpdated(final Integer updated) {
        this.updated = updated;
        return this;
    }
    
    public boolean isUploadByAdminsOnly() {
        return this.uploadByAdminsOnly == BoolInt.YES;
    }
    
    public BoolInt getUploadByAdminsOnly() {
        return this.uploadByAdminsOnly;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.created, this.description, this.thumbSrc, this.canIncludeToFeed, this.ownerId, this.title, this.uploadByAdminsOnly, this.canUpload, this.size, this.sizes, this.commentsDisabled, this.isLocked, this.canDelete, this.id, this.thumbIsLast, this.updated, this.thumbId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PhotoAlbumFull photoAlbumFull = (PhotoAlbumFull)o;
        return Objects.equals(this.isLocked, photoAlbumFull.isLocked) && Objects.equals(this.thumbId, photoAlbumFull.thumbId) && Objects.equals(this.canIncludeToFeed, photoAlbumFull.canIncludeToFeed) && Objects.equals(this.created, photoAlbumFull.created) && Objects.equals(this.ownerId, photoAlbumFull.ownerId) && Objects.equals(this.description, photoAlbumFull.description) && Objects.equals(this.title, photoAlbumFull.title) && Objects.equals(this.thumbIsLast, photoAlbumFull.thumbIsLast) && Objects.equals(this.uploadByAdminsOnly, photoAlbumFull.uploadByAdminsOnly) && Objects.equals(this.size, photoAlbumFull.size) && Objects.equals(this.sizes, photoAlbumFull.sizes) && Objects.equals(this.canDelete, photoAlbumFull.canDelete) && Objects.equals(this.canUpload, photoAlbumFull.canUpload) && Objects.equals(this.commentsDisabled, photoAlbumFull.commentsDisabled) && Objects.equals(this.id, photoAlbumFull.id) && Objects.equals(this.thumbSrc, photoAlbumFull.thumbSrc) && Objects.equals(this.updated, photoAlbumFull.updated);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("PhotoAlbumFull{");
        sb.append("isLocked=").append(this.isLocked);
        sb.append(", thumbId=").append(this.thumbId);
        sb.append(", canIncludeToFeed=").append(this.canIncludeToFeed);
        sb.append(", created=").append(this.created);
        sb.append(", ownerId=").append(this.ownerId);
        sb.append(", description='").append(this.description).append("'");
        sb.append(", title='").append(this.title).append("'");
        sb.append(", thumbIsLast=").append(this.thumbIsLast);
        sb.append(", uploadByAdminsOnly=").append(this.uploadByAdminsOnly);
        sb.append(", size=").append(this.size);
        sb.append(", sizes=").append(this.sizes);
        sb.append(", canDelete=").append(this.canDelete);
        sb.append(", canUpload=").append(this.canUpload);
        sb.append(", commentsDisabled=").append(this.commentsDisabled);
        sb.append(", id=").append(this.id);
        sb.append(", thumbSrc=").append(this.thumbSrc);
        sb.append(", updated=").append(this.updated);
        sb.append('}');
        return sb.toString();
    }
}
