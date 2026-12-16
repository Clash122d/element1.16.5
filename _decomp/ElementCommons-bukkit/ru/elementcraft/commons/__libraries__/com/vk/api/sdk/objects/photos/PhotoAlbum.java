// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class PhotoAlbum implements Validable
{
    @SerializedName("created")
    @Required
    private Integer created;
    @SerializedName("description")
    private String description;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("owner_id")
    @Required
    private Long ownerId;
    @SerializedName("size")
    @Required
    private Integer size;
    @SerializedName("thumb")
    private Photo thumb;
    @SerializedName("title")
    @Required
    private String title;
    @SerializedName("updated")
    @Required
    private Integer updated;
    
    public Integer getCreated() {
        return this.created;
    }
    
    public PhotoAlbum setCreated(final Integer created) {
        this.created = created;
        return this;
    }
    
    public String getDescription() {
        return this.description;
    }
    
    public PhotoAlbum setDescription(final String description) {
        this.description = description;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public PhotoAlbum setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public PhotoAlbum setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public Integer getSize() {
        return this.size;
    }
    
    public PhotoAlbum setSize(final Integer size) {
        this.size = size;
        return this;
    }
    
    public Photo getThumb() {
        return this.thumb;
    }
    
    public PhotoAlbum setThumb(final Photo thumb) {
        this.thumb = thumb;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public PhotoAlbum setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    public Integer getUpdated() {
        return this.updated;
    }
    
    public PhotoAlbum setUpdated(final Integer updated) {
        this.updated = updated;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.size, this.thumb, this.created, this.description, this.id, this.ownerId, this.title, this.updated);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PhotoAlbum photoAlbum = (PhotoAlbum)o;
        return Objects.equals(this.size, photoAlbum.size) && Objects.equals(this.thumb, photoAlbum.thumb) && Objects.equals(this.created, photoAlbum.created) && Objects.equals(this.ownerId, photoAlbum.ownerId) && Objects.equals(this.description, photoAlbum.description) && Objects.equals(this.id, photoAlbum.id) && Objects.equals(this.title, photoAlbum.title) && Objects.equals(this.updated, photoAlbum.updated);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("PhotoAlbum{");
        sb.append("size=").append(this.size);
        sb.append(", thumb=").append(this.thumb);
        sb.append(", created=").append(this.created);
        sb.append(", ownerId=").append(this.ownerId);
        sb.append(", description='").append(this.description).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", title='").append(this.title).append("'");
        sb.append(", updated=").append(this.updated);
        sb.append('}');
        return sb.toString();
    }
}
