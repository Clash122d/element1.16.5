// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ChatSettingsPhoto implements Validable
{
    @SerializedName("is_default_call_photo")
    private Boolean isDefaultCallPhoto;
    @SerializedName("is_default_photo")
    private Boolean isDefaultPhoto;
    @SerializedName("photo_100")
    private URI photo100;
    @SerializedName("photo_200")
    private URI photo200;
    @SerializedName("photo_50")
    private URI photo50;
    
    public Boolean getIsDefaultCallPhoto() {
        return this.isDefaultCallPhoto;
    }
    
    public ChatSettingsPhoto setIsDefaultCallPhoto(final Boolean isDefaultCallPhoto) {
        this.isDefaultCallPhoto = isDefaultCallPhoto;
        return this;
    }
    
    public Boolean getIsDefaultPhoto() {
        return this.isDefaultPhoto;
    }
    
    public ChatSettingsPhoto setIsDefaultPhoto(final Boolean isDefaultPhoto) {
        this.isDefaultPhoto = isDefaultPhoto;
        return this;
    }
    
    public URI getPhoto100() {
        return this.photo100;
    }
    
    public ChatSettingsPhoto setPhoto100(final URI photo100) {
        this.photo100 = photo100;
        return this;
    }
    
    public URI getPhoto200() {
        return this.photo200;
    }
    
    public ChatSettingsPhoto setPhoto200(final URI photo200) {
        this.photo200 = photo200;
        return this;
    }
    
    public URI getPhoto50() {
        return this.photo50;
    }
    
    public ChatSettingsPhoto setPhoto50(final URI photo50) {
        this.photo50 = photo50;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.photo100, this.isDefaultCallPhoto, this.photo50, this.photo200, this.isDefaultPhoto);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ChatSettingsPhoto chatSettingsPhoto = (ChatSettingsPhoto)o;
        return Objects.equals(this.photo50, chatSettingsPhoto.photo50) && Objects.equals(this.isDefaultPhoto, chatSettingsPhoto.isDefaultPhoto) && Objects.equals(this.photo100, chatSettingsPhoto.photo100) && Objects.equals(this.photo200, chatSettingsPhoto.photo200) && Objects.equals(this.isDefaultCallPhoto, chatSettingsPhoto.isDefaultCallPhoto);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ChatSettingsPhoto{");
        sb.append("photo50=").append(this.photo50);
        sb.append(", isDefaultPhoto=").append(this.isDefaultPhoto);
        sb.append(", photo100=").append(this.photo100);
        sb.append(", photo200=").append(this.photo200);
        sb.append(", isDefaultCallPhoto=").append(this.isDefaultCallPhoto);
        sb.append('}');
        return sb.toString();
    }
}
