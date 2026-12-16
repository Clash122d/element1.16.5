// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.comment;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.WallComment;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Thread implements Validable
{
    @SerializedName("author_replied")
    private Boolean authorReplied;
    @SerializedName("can_post")
    private Boolean canPost;
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("groups_can_post")
    private Boolean groupsCanPost;
    @SerializedName("items")
    private List<WallComment> items;
    @SerializedName("show_reply_button")
    private Boolean showReplyButton;
    
    public Boolean getAuthorReplied() {
        return this.authorReplied;
    }
    
    public Thread setAuthorReplied(final Boolean authorReplied) {
        this.authorReplied = authorReplied;
        return this;
    }
    
    public Boolean getCanPost() {
        return this.canPost;
    }
    
    public Thread setCanPost(final Boolean canPost) {
        this.canPost = canPost;
        return this;
    }
    
    public Integer getCount() {
        return this.count;
    }
    
    public Thread setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public Boolean getGroupsCanPost() {
        return this.groupsCanPost;
    }
    
    public Thread setGroupsCanPost(final Boolean groupsCanPost) {
        this.groupsCanPost = groupsCanPost;
        return this;
    }
    
    public List<WallComment> getItems() {
        return this.items;
    }
    
    public Thread setItems(final List<WallComment> items) {
        this.items = items;
        return this;
    }
    
    public Boolean getShowReplyButton() {
        return this.showReplyButton;
    }
    
    public Thread setShowReplyButton(final Boolean showReplyButton) {
        this.showReplyButton = showReplyButton;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.canPost, this.count, this.authorReplied, this.groupsCanPost, this.items, this.showReplyButton);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Thread thread = (Thread)o;
        return Objects.equals(this.authorReplied, thread.authorReplied) && Objects.equals(this.count, thread.count) && Objects.equals(this.groupsCanPost, thread.groupsCanPost) && Objects.equals(this.canPost, thread.canPost) && Objects.equals(this.showReplyButton, thread.showReplyButton) && Objects.equals(this.items, thread.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Thread{");
        sb.append("authorReplied=").append(this.authorReplied);
        sb.append(", count=").append(this.count);
        sb.append(", groupsCanPost=").append(this.groupsCanPost);
        sb.append(", canPost=").append(this.canPost);
        sb.append(", showReplyButton=").append(this.showReplyButton);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
