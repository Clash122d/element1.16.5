// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.bugtracker.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.bugtracker.BugreportSubscribeState;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.bugtracker.Comment;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class CreateCommentResponse implements Validable
{
    @SerializedName("comment")
    @Required
    private Comment comment;
    @SerializedName("comment_flood")
    private Boolean commentFlood;
    @SerializedName("subscribe_state")
    private BugreportSubscribeState subscribeState;
    
    public Comment getComment() {
        return this.comment;
    }
    
    public CreateCommentResponse setComment(final Comment comment) {
        this.comment = comment;
        return this;
    }
    
    public Boolean getCommentFlood() {
        return this.commentFlood;
    }
    
    public CreateCommentResponse setCommentFlood(final Boolean commentFlood) {
        this.commentFlood = commentFlood;
        return this;
    }
    
    public BugreportSubscribeState getSubscribeState() {
        return this.subscribeState;
    }
    
    public CreateCommentResponse setSubscribeState(final BugreportSubscribeState subscribeState) {
        this.subscribeState = subscribeState;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.subscribeState, this.commentFlood, this.comment);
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
        return Objects.equals(this.subscribeState, createCommentResponse.subscribeState) && Objects.equals(this.commentFlood, createCommentResponse.commentFlood) && Objects.equals(this.comment, createCommentResponse.comment);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("CreateCommentResponse{");
        sb.append("subscribeState=").append(this.subscribeState);
        sb.append(", commentFlood=").append(this.commentFlood);
        sb.append(", comment=").append(this.comment);
        sb.append('}');
        return sb.toString();
    }
}
