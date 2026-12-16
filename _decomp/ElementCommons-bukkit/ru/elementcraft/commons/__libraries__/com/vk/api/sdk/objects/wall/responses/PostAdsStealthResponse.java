// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class PostAdsStealthResponse implements Validable
{
    @SerializedName("post_id")
    @Required
    private Integer postId;
    
    public Integer getPostId() {
        return this.postId;
    }
    
    public PostAdsStealthResponse setPostId(final Integer postId) {
        this.postId = postId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.postId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PostAdsStealthResponse postAdsStealthResponse = (PostAdsStealthResponse)o;
        return Objects.equals(this.postId, postAdsStealthResponse.postId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("PostAdsStealthResponse{");
        sb.append("postId=").append(this.postId);
        sb.append('}');
        return sb.toString();
    }
}
