// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class CreateCommentResponse implements Validable
{
    @SerializedName("comment_id")
    @Required
    private Integer commentId;
    @SerializedName("parents_stack")
    private List<Integer> parentsStack;
    
    public Integer getCommentId() {
        return this.commentId;
    }
    
    public CreateCommentResponse setCommentId(final Integer commentId) {
        this.commentId = commentId;
        return this;
    }
    
    public List<Integer> getParentsStack() {
        return this.parentsStack;
    }
    
    public CreateCommentResponse setParentsStack(final List<Integer> parentsStack) {
        this.parentsStack = parentsStack;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.parentsStack, this.commentId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CreateCommentResponse createCommentResponse = (CreateCommentResponse)o;
        return Objects.equals(this.parentsStack, createCommentResponse.parentsStack) && Objects.equals(this.commentId, createCommentResponse.commentId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("CreateCommentResponse{");
        sb.append("parentsStack=").append(this.parentsStack);
        sb.append(", commentId=").append(this.commentId);
        sb.append('}');
        return sb.toString();
    }
}
