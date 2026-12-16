// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.bugtracker;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.Photo;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.docs.Doc;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Attachment implements Validable
{
    @SerializedName("doc")
    private Doc doc;
    @SerializedName("photo")
    private Photo photo;
    @SerializedName("type")
    @Required
    private AttachmentType type;
    
    public Doc getDoc() {
        return this.doc;
    }
    
    public Attachment setDoc(final Doc doc) {
        this.doc = doc;
        return this;
    }
    
    public Photo getPhoto() {
        return this.photo;
    }
    
    public Attachment setPhoto(final Photo photo) {
        this.photo = photo;
        return this;
    }
    
    public AttachmentType getType() {
        return this.type;
    }
    
    public Attachment setType(final AttachmentType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.doc, this.photo, this.type);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Attachment attachment = (Attachment)o;
        return Objects.equals(this.doc, attachment.doc) && Objects.equals(this.photo, attachment.photo) && Objects.equals(this.type, attachment.type);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Attachment{");
        sb.append("doc=").append(this.doc);
        sb.append(", photo=").append(this.photo);
        sb.append(", type='").append(this.type).append("'");
        sb.append('}');
        return sb.toString();
    }
}
