// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.UserFull;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.WallComment;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupFull;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetCommentExtendedResponse implements Validable
{
    @SerializedName("can_post")
    private Boolean canPost;
    @SerializedName("groups")
    @Required
    private List<GroupFull> groups;
    @SerializedName("groups_can_post")
    private Boolean groupsCanPost;
    @SerializedName("items")
    @Required
    private List<WallComment> items;
    @SerializedName("post_author_id")
    private Long postAuthorId;
    @SerializedName("profiles")
    @Required
    private List<UserFull> profiles;
    @SerializedName("show_reply_button")
    private Boolean showReplyButton;
    
    public Boolean getCanPost() {
        return this.canPost;
    }
    
    public GetCommentExtendedResponse setCanPost(final Boolean canPost) {
        this.canPost = canPost;
        return this;
    }
    
    public List<GroupFull> getGroups() {
        return this.groups;
    }
    
    public GetCommentExtendedResponse setGroups(final List<GroupFull> groups) {
        this.groups = groups;
        return this;
    }
    
    public Boolean getGroupsCanPost() {
        return this.groupsCanPost;
    }
    
    public GetCommentExtendedResponse setGroupsCanPost(final Boolean groupsCanPost) {
        this.groupsCanPost = groupsCanPost;
        return this;
    }
    
    public List<WallComment> getItems() {
        return this.items;
    }
    
    public GetCommentExtendedResponse setItems(final List<WallComment> items) {
        this.items = items;
        return this;
    }
    
    public Long getPostAuthorId() {
        return this.postAuthorId;
    }
    
    public GetCommentExtendedResponse setPostAuthorId(final Long postAuthorId) {
        this.postAuthorId = postAuthorId;
        return this;
    }
    
    public List<UserFull> getProfiles() {
        return this.profiles;
    }
    
    public GetCommentExtendedResponse setProfiles(final List<UserFull> profiles) {
        this.profiles = profiles;
        return this;
    }
    
    public Boolean getShowReplyButton() {
        return this.showReplyButton;
    }
    
    public GetCommentExtendedResponse setShowReplyButton(final Boolean showReplyButton) {
        this.showReplyButton = showReplyButton;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.postAuthorId, this.canPost, this.profiles, this.groups, this.groupsCanPost, this.items, this.showReplyButton);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetCommentExtendedResponse getCommentExtendedResponse = (GetCommentExtendedResponse)o;
        return Objects.equals(this.groupsCanPost, getCommentExtendedResponse.groupsCanPost) && Objects.equals(this.profiles, getCommentExtendedResponse.profiles) && Objects.equals(this.groups, getCommentExtendedResponse.groups) && Objects.equals(this.canPost, getCommentExtendedResponse.canPost) && Objects.equals(this.postAuthorId, getCommentExtendedResponse.postAuthorId) && Objects.equals(this.showReplyButton, getCommentExtendedResponse.showReplyButton) && Objects.equals(this.items, getCommentExtendedResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetCommentExtendedResponse{");
        sb.append("groupsCanPost=").append(this.groupsCanPost);
        sb.append(", profiles=").append(this.profiles);
        sb.append(", groups=").append(this.groups);
        sb.append(", canPost=").append(this.canPost);
        sb.append(", postAuthorId=").append(this.postAuthorId);
        sb.append(", showReplyButton=").append(this.showReplyButton);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
