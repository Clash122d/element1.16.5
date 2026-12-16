// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.likes.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class IsLikedResponse implements Validable
{
    @SerializedName("copied")
    @Required
    private BoolInt copied;
    @SerializedName("liked")
    @Required
    private BoolInt liked;
    
    public boolean isCopied() {
        return this.copied == BoolInt.YES;
    }
    
    public BoolInt getCopied() {
        return this.copied;
    }
    
    public boolean isLiked() {
        return this.liked == BoolInt.YES;
    }
    
    public BoolInt getLiked() {
        return this.liked;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.copied, this.liked);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final IsLikedResponse isLikedResponse = (IsLikedResponse)o;
        return Objects.equals(this.copied, isLikedResponse.copied) && Objects.equals(this.liked, isLikedResponse.liked);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("IsLikedResponse{");
        sb.append("copied=").append(this.copied);
        sb.append(", liked=").append(this.liked);
        sb.append('}');
        return sb.toString();
    }
}
