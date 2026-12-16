// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.UserFull;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.WallComment;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.GroupFull;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetCommentsExtendedResponse implements Validable
{
    @SerializedName("can_post")
    private Boolean canPost;
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("current_level_count")
    private Integer currentLevelCount;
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
    
    public GetCommentsExtendedResponse setCanPost(final Boolean canPost) {
        this.canPost = canPost;
        return this;
    }
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetCommentsExtendedResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public Integer getCurrentLevelCount() {
        return this.currentLevelCount;
    }
    
    public GetCommentsExtendedResponse setCurrentLevelCount(final Integer currentLevelCount) {
        this.currentLevelCount = currentLevelCount;
        return this;
    }
    
    public List<GroupFull> getGroups() {
        return this.groups;
    }
    
    public GetCommentsExtendedResponse setGroups(final List<GroupFull> groups) {
        this.groups = groups;
        return this;
    }
    
    public Boolean getGroupsCanPost() {
        return this.groupsCanPost;
    }
    
    public GetCommentsExtendedResponse setGroupsCanPost(final Boolean groupsCanPost) {
        this.groupsCanPost = groupsCanPost;
        return this;
    }
    
    public List<WallComment> getItems() {
        return this.items;
    }
    
    public GetCommentsExtendedResponse setItems(final List<WallComment> items) {
        this.items = items;
        return this;
    }
    
    public Long getPostAuthorId() {
        return this.postAuthorId;
    }
    
    public GetCommentsExtendedResponse setPostAuthorId(final Long postAuthorId) {
        this.postAuthorId = postAuthorId;
        return this;
    }
    
    public List<UserFull> getProfiles() {
        return this.profiles;
    }
    
    public GetCommentsExtendedResponse setProfiles(final List<UserFull> profiles) {
        this.profiles = profiles;
        return this;
    }
    
    public Boolean getShowReplyButton() {
        return this.showReplyButton;
    }
    
    public GetCommentsExtendedResponse setShowReplyButton(final Boolean showReplyButton) {
        this.showReplyButton = showReplyButton;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.postAuthorId, this.canPost, this.count, this.profiles, this.groups, this.groupsCanPost, this.currentLevelCount, this.items, this.showReplyButton);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetCommentsExtendedResponse getCommentsExtendedResponse = (GetCommentsExtendedResponse)o;
        return Objects.equals(this.currentLevelCount, getCommentsExtendedResponse.currentLevelCount) && Objects.equals(this.count, getCommentsExtendedResponse.count) && Objects.equals(this.groupsCanPost, getCommentsExtendedResponse.groupsCanPost) && Objects.equals(this.profiles, getCommentsExtendedResponse.profiles) && Objects.equals(this.groups, getCommentsExtendedResponse.groups) && Objects.equals(this.canPost, getCommentsExtendedResponse.canPost) && Objects.equals(this.postAuthorId, getCommentsExtendedResponse.postAuthorId) && Objects.equals(this.showReplyButton, getCommentsExtendedResponse.showReplyButton) && Objects.equals(this.items, getCommentsExtendedResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetCommentsExtendedResponse{");
        sb.append("currentLevelCount=").append(this.currentLevelCount);
        sb.append(", count=").append(this.count);
        sb.append(", groupsCanPost=").append(this.groupsCanPost);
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
