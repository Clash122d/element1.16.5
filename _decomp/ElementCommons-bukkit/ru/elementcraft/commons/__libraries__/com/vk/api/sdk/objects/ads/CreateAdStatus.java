// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class CreateAdStatus implements Validable
{
    @SerializedName("error_code")
    private Integer errorCode;
    @SerializedName("error_desc")
    private String errorDesc;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("post_id")
    private Integer postId;
    
    public Integer getErrorCode() {
        return this.errorCode;
    }
    
    public CreateAdStatus setErrorCode(final Integer errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    
    public String getErrorDesc() {
        return this.errorDesc;
    }
    
    public CreateAdStatus setErrorDesc(final String errorDesc) {
        this.errorDesc = errorDesc;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public CreateAdStatus setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Integer getPostId() {
        return this.postId;
    }
    
    public CreateAdStatus setPostId(final Integer postId) {
        this.postId = postId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.errorDesc, this.errorCode, this.postId, this.id);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CreateAdStatus createAdStatus = (CreateAdStatus)o;
        return Objects.equals(this.postId, createAdStatus.postId) && Objects.equals(this.errorDesc, createAdStatus.errorDesc) && Objects.equals(this.errorCode, createAdStatus.errorCode) && Objects.equals(this.id, createAdStatus.id);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("CreateAdStatus{");
        sb.append("postId=").append(this.postId);
        sb.append(", errorDesc='").append(this.errorDesc).append("'");
        sb.append(", errorCode=").append(this.errorCode);
        sb.append(", id=").append(this.id);
        sb.append('}');
        return sb.toString();
    }
}
