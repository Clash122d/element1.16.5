// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class PostedPhoto implements Validable
{
    @SerializedName("id")
    private Integer id;
    @SerializedName("owner_id")
    private Long ownerId;
    @SerializedName("photo_130")
    private URI photo130;
    @SerializedName("photo_604")
    private URI photo604;
    
    public Integer getId() {
        return this.id;
    }
    
    public PostedPhoto setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public PostedPhoto setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public URI getPhoto130() {
        return this.photo130;
    }
    
    public PostedPhoto setPhoto130(final URI photo130) {
        this.photo130 = photo130;
        return this;
    }
    
    public URI getPhoto604() {
        return this.photo604;
    }
    
    public PostedPhoto setPhoto604(final URI photo604) {
        this.photo604 = photo604;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.photo604, this.photo130, this.id, this.ownerId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PostedPhoto postedPhoto = (PostedPhoto)o;
        return Objects.equals(this.photo604, postedPhoto.photo604) && Objects.equals(this.ownerId, postedPhoto.ownerId) && Objects.equals(this.photo130, postedPhoto.photo130) && Objects.equals(this.id, postedPhoto.id);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("PostedPhoto{");
        sb.append("photo604=").append(this.photo604);
        sb.append(", ownerId=").append(this.ownerId);
        sb.append(", photo130=").append(this.photo130);
        sb.append(", id=").append(this.id);
        sb.append('}');
        return sb.toString();
    }
}
