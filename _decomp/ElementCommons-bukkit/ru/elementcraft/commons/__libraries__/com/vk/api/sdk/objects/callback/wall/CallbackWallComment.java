// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.wall;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.WallComment;

public class CallbackWallComment extends WallComment
{
    @SerializedName("post_id")
    private Integer postId;
    
    @Override
    public Integer getPostId() {
        return this.postId;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final CallbackWallComment that = (CallbackWallComment)o;
        return Objects.equals(this.postId, that.postId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), super.hashCode(), this.postId);
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("CallbackWallComment{");
        sb.append("postId=").append(this.postId);
        sb.append('}');
        return sb.toString();
    }
}
