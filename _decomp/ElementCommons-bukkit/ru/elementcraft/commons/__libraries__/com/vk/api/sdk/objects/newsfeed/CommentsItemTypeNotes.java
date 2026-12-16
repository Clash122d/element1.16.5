// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Likes;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class CommentsItemTypeNotes extends CommentsItemBase implements CommentsItem, Validable
{
    @SerializedName("comments")
    private CommentsBase comments;
    @SerializedName("likes")
    private Likes likes;
    @SerializedName("text")
    private String text;
    
    public CommentsBase getComments() {
        return this.comments;
    }
    
    public CommentsItemTypeNotes setComments(final CommentsBase comments) {
        this.comments = comments;
        return this;
    }
    
    public Likes getLikes() {
        return this.likes;
    }
    
    public CommentsItemTypeNotes setLikes(final Likes likes) {
        this.likes = likes;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public CommentsItemTypeNotes setText(final String text) {
        this.text = text;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.comments, this.text, this.likes);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CommentsItemTypeNotes commentsItemTypeNotes = (CommentsItemTypeNotes)o;
        return Objects.equals(this.comments, commentsItemTypeNotes.comments) && Objects.equals(this.text, commentsItemTypeNotes.text) && Objects.equals(this.likes, commentsItemTypeNotes.likes);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("CommentsItemTypeNotes{");
        sb.append("comments=").append(this.comments);
        sb.append(", text='").append(this.text).append("'");
        sb.append(", likes=").append(this.likes);
        sb.append('}');
        return sb.toString();
    }
}
