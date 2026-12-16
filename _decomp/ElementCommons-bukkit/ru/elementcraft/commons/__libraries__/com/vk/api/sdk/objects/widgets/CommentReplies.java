// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.widgets;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class CommentReplies implements Validable
{
    @SerializedName("can_post")
    private BoolInt canPost;
    @SerializedName("can_view")
    private BoolInt canView;
    @SerializedName("count")
    private Integer count;
    @SerializedName("groups_can_post")
    private BoolInt groupsCanPost;
    @SerializedName("replies")
    private List<CommentRepliesItem> replies;
    
    public boolean canPost() {
        return this.canPost == BoolInt.YES;
    }
    
    public BoolInt getCanPost() {
        return this.canPost;
    }
    
    public boolean canView() {
        return this.canView == BoolInt.YES;
    }
    
    public BoolInt getCanView() {
        return this.canView;
    }
    
    public Integer getCount() {
        return this.count;
    }
    
    public CommentReplies setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public boolean isGroupsCanPost() {
        return this.groupsCanPost == BoolInt.YES;
    }
    
    public BoolInt getGroupsCanPost() {
        return this.groupsCanPost;
    }
    
    public List<CommentRepliesItem> getReplies() {
        return this.replies;
    }
    
    public CommentReplies setReplies(final List<CommentRepliesItem> replies) {
        this.replies = replies;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.canView, this.canPost, this.replies, this.count, this.groupsCanPost);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CommentReplies commentReplies = (CommentReplies)o;
        return Objects.equals(this.canView, commentReplies.canView) && Objects.equals(this.replies, commentReplies.replies) && Objects.equals(this.count, commentReplies.count) && Objects.equals(this.groupsCanPost, commentReplies.groupsCanPost) && Objects.equals(this.canPost, commentReplies.canPost);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("CommentReplies{");
        sb.append("canView=").append(this.canView);
        sb.append(", replies=").append(this.replies);
        sb.append(", count=").append(this.count);
        sb.append(", groupsCanPost=").append(this.groupsCanPost);
        sb.append(", canPost=").append(this.canPost);
        sb.append('}');
        return sb.toString();
    }
}
