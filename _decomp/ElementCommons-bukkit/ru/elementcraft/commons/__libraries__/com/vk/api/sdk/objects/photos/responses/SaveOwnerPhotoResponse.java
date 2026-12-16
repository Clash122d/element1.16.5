// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class SaveOwnerPhotoResponse implements Validable
{
    @SerializedName("photo_hash")
    @Required
    private String photoHash;
    @SerializedName("photo_src")
    @Required
    private String photoSrc;
    @SerializedName("photo_src_big")
    private String photoSrcBig;
    @SerializedName("photo_src_small")
    private String photoSrcSmall;
    @SerializedName("post_id")
    private Integer postId;
    @SerializedName("saved")
    private Integer saved;
    
    public String getPhotoHash() {
        return this.photoHash;
    }
    
    public SaveOwnerPhotoResponse setPhotoHash(final String photoHash) {
        this.photoHash = photoHash;
        return this;
    }
    
    public String getPhotoSrc() {
        return this.photoSrc;
    }
    
    public SaveOwnerPhotoResponse setPhotoSrc(final String photoSrc) {
        this.photoSrc = photoSrc;
        return this;
    }
    
    public String getPhotoSrcBig() {
        return this.photoSrcBig;
    }
    
    public SaveOwnerPhotoResponse setPhotoSrcBig(final String photoSrcBig) {
        this.photoSrcBig = photoSrcBig;
        return this;
    }
    
    public String getPhotoSrcSmall() {
        return this.photoSrcSmall;
    }
    
    public SaveOwnerPhotoResponse setPhotoSrcSmall(final String photoSrcSmall) {
        this.photoSrcSmall = photoSrcSmall;
        return this;
    }
    
    public Integer getPostId() {
        return this.postId;
    }
    
    public SaveOwnerPhotoResponse setPostId(final Integer postId) {
        this.postId = postId;
        return this;
    }
    
    public Integer getSaved() {
        return this.saved;
    }
    
    public SaveOwnerPhotoResponse setSaved(final Integer saved) {
        this.saved = saved;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.photoSrcSmall, this.saved, this.postId, this.photoSrcBig, this.photoSrc, this.photoHash);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final SaveOwnerPhotoResponse saveOwnerPhotoResponse = (SaveOwnerPhotoResponse)o;
        return Objects.equals(this.photoHash, saveOwnerPhotoResponse.photoHash) && Objects.equals(this.postId, saveOwnerPhotoResponse.postId) && Objects.equals(this.saved, saveOwnerPhotoResponse.saved) && Objects.equals(this.photoSrcBig, saveOwnerPhotoResponse.photoSrcBig) && Objects.equals(this.photoSrcSmall, saveOwnerPhotoResponse.photoSrcSmall) && Objects.equals(this.photoSrc, saveOwnerPhotoResponse.photoSrc);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("SaveOwnerPhotoResponse{");
        sb.append("photoHash='").append(this.photoHash).append("'");
        sb.append(", postId=").append(this.postId);
        sb.append(", saved=").append(this.saved);
        sb.append(", photoSrcBig='").append(this.photoSrcBig).append("'");
        sb.append(", photoSrcSmall='").append(this.photoSrcSmall).append("'");
        sb.append(", photoSrc='").append(this.photoSrc).append("'");
        sb.append('}');
        return sb.toString();
    }
}
