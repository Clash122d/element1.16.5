// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.WallComment;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetCommentResponse implements Validable
{
    @SerializedName("can_post")
    private Boolean canPost;
    @SerializedName("groups_can_post")
    private Boolean groupsCanPost;
    @SerializedName("items")
    @Required
    private List<WallComment> items;
    @SerializedName("show_reply_button")
    private Boolean showReplyButton;
    
    public Boolean getCanPost() {
        return this.canPost;
    }
    
    public GetCommentResponse setCanPost(final Boolean canPost) {
        this.canPost = canPost;
        return this;
    }
    
    public Boolean getGroupsCanPost() {
        return this.groupsCanPost;
    }
    
    public GetCommentResponse setGroupsCanPost(final Boolean groupsCanPost) {
        this.groupsCanPost = groupsCanPost;
        return this;
    }
    
    public List<WallComment> getItems() {
        return this.items;
    }
    
    public GetCommentResponse setItems(final List<WallComment> items) {
        this.items = items;
        return this;
    }
    
    public Boolean getShowReplyButton() {
        return this.showReplyButton;
    }
    
    public GetCommentResponse setShowReplyButton(final Boolean showReplyButton) {
        this.showReplyButton = showReplyButton;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.canPost, this.groupsCanPost, this.items, this.showReplyButton);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetCommentResponse getCommentResponse = (GetCommentResponse)o;
        return Objects.equals(this.groupsCanPost, getCommentResponse.groupsCanPost) && Objects.equals(this.canPost, getCommentResponse.canPost) && Objects.equals(this.showReplyButton, getCommentResponse.showReplyButton) && Objects.equals(this.items, getCommentResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetCommentResponse{");
        sb.append("groupsCanPost=").append(this.groupsCanPost);
        sb.append(", canPost=").append(this.canPost);
        sb.append(", showReplyButton=").append(this.showReplyButton);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
