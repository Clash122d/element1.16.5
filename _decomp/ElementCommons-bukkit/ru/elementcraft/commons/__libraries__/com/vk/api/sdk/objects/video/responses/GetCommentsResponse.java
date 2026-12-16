// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.WallComment;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetCommentsResponse implements Validable
{
    @SerializedName("can_post")
    private Boolean canPost;
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("current_level_count")
    private Integer currentLevelCount;
    @SerializedName("groups_can_post")
    private Boolean groupsCanPost;
    @SerializedName("items")
    @Required
    private List<WallComment> items;
    @SerializedName("real_offset")
    private Integer realOffset;
    @SerializedName("show_reply_button")
    private Boolean showReplyButton;
    
    public Boolean getCanPost() {
        return this.canPost;
    }
    
    public GetCommentsResponse setCanPost(final Boolean canPost) {
        this.canPost = canPost;
        return this;
    }
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetCommentsResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public Integer getCurrentLevelCount() {
        return this.currentLevelCount;
    }
    
    public GetCommentsResponse setCurrentLevelCount(final Integer currentLevelCount) {
        this.currentLevelCount = currentLevelCount;
        return this;
    }
    
    public Boolean getGroupsCanPost() {
        return this.groupsCanPost;
    }
    
    public GetCommentsResponse setGroupsCanPost(final Boolean groupsCanPost) {
        this.groupsCanPost = groupsCanPost;
        return this;
    }
    
    public List<WallComment> getItems() {
        return this.items;
    }
    
    public GetCommentsResponse setItems(final List<WallComment> items) {
        this.items = items;
        return this;
    }
    
    public Integer getRealOffset() {
        return this.realOffset;
    }
    
    public GetCommentsResponse setRealOffset(final Integer realOffset) {
        this.realOffset = realOffset;
        return this;
    }
    
    public Boolean getShowReplyButton() {
        return this.showReplyButton;
    }
    
    public GetCommentsResponse setShowReplyButton(final Boolean showReplyButton) {
        this.showReplyButton = showReplyButton;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.realOffset, this.canPost, this.count, this.groupsCanPost, this.currentLevelCount, this.items, this.showReplyButton);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetCommentsResponse getCommentsResponse = (GetCommentsResponse)o;
        return Objects.equals(this.currentLevelCount, getCommentsResponse.currentLevelCount) && Objects.equals(this.realOffset, getCommentsResponse.realOffset) && Objects.equals(this.count, getCommentsResponse.count) && Objects.equals(this.groupsCanPost, getCommentsResponse.groupsCanPost) && Objects.equals(this.canPost, getCommentsResponse.canPost) && Objects.equals(this.showReplyButton, getCommentsResponse.showReplyButton) && Objects.equals(this.items, getCommentsResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetCommentsResponse{");
        sb.append("currentLevelCount=").append(this.currentLevelCount);
        sb.append(", realOffset=").append(this.realOffset);
        sb.append(", count=").append(this.count);
        sb.append(", groupsCanPost=").append(this.groupsCanPost);
        sb.append(", canPost=").append(this.canPost);
        sb.append(", showReplyButton=").append(this.showReplyButton);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
