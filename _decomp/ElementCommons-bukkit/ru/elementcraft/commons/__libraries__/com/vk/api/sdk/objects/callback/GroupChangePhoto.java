// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.Photo;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.events.CallbackEvent;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GroupChangePhoto implements Validable, CallbackEvent
{
    @SerializedName("photo")
    @Required
    private Photo photo;
    @SerializedName("user_id")
    @Required
    private Long userId;
    
    public Photo getPhoto() {
        return this.photo;
    }
    
    public GroupChangePhoto setPhoto(final Photo photo) {
        this.photo = photo;
        return this;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public GroupChangePhoto setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.photo, this.userId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GroupChangePhoto groupChangePhoto = (GroupChangePhoto)o;
        return Objects.equals(this.userId, groupChangePhoto.userId) && Objects.equals(this.photo, groupChangePhoto.photo);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GroupChangePhoto{");
        sb.append("userId=").append(this.userId);
        sb.append(", photo=").append(this.photo);
        sb.append('}');
        return sb.toString();
    }
}
