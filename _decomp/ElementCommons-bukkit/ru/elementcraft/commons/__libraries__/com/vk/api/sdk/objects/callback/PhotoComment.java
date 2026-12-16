// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.events.CallbackEvent;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.WallComment;

public class PhotoComment extends WallComment implements Validable, CallbackEvent
{
    @SerializedName("photo_owner_id")
    @Required
    private Long photoOwnerId;
    
    public Long getPhotoOwnerId() {
        return this.photoOwnerId;
    }
    
    public PhotoComment setPhotoOwnerId(final Long photoOwnerId) {
        this.photoOwnerId = photoOwnerId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.photoOwnerId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PhotoComment photoComment = (PhotoComment)o;
        return Objects.equals(this.photoOwnerId, photoComment.photoOwnerId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("PhotoComment{");
        sb.append("photoOwnerId=").append(this.photoOwnerId);
        sb.append('}');
        return sb.toString();
    }
}
