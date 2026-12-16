// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.LikesInfo;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.CommentsInfo;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ItemTopic extends ItemBase implements NewsfeedItem, Validable
{
    @SerializedName("comments")
    private CommentsInfo comments;
    @SerializedName("likes")
    private LikesInfo likes;
    @SerializedName("post_id")
    @Required
    private Integer postId;
    @SerializedName("text")
    @Required
    private String text;
    
    public CommentsInfo getComments() {
        return this.comments;
    }
    
    public ItemTopic setComments(final CommentsInfo comments) {
        this.comments = comments;
        return this;
    }
    
    public LikesInfo getLikes() {
        return this.likes;
    }
    
    public ItemTopic setLikes(final LikesInfo likes) {
        this.likes = likes;
        return this;
    }
    
    public Integer getPostId() {
        return this.postId;
    }
    
    public ItemTopic setPostId(final Integer postId) {
        this.postId = postId;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public ItemTopic setText(final String text) {
        this.text = text;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.comments, this.postId, this.text, this.likes);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ItemTopic itemTopic = (ItemTopic)o;
        return Objects.equals(this.comments, itemTopic.comments) && Objects.equals(this.postId, itemTopic.postId) && Objects.equals(this.text, itemTopic.text) && Objects.equals(this.likes, itemTopic.likes);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ItemTopic{");
        sb.append("comments=").append(this.comments);
        sb.append(", postId=").append(this.postId);
        sb.append(", text='").append(this.text).append("'");
        sb.append(", likes=").append(this.likes);
        sb.append('}');
        return sb.toString();
    }
}
