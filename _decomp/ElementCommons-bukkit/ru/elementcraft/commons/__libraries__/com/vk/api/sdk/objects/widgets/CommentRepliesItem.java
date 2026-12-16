// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.widgets;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.UserFull;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class CommentRepliesItem implements Validable
{
    @SerializedName("cid")
    private Integer cid;
    @SerializedName("date")
    private Integer date;
    @SerializedName("likes")
    private WidgetLikes likes;
    @SerializedName("text")
    private String text;
    @SerializedName("uid")
    private Integer uid;
    @SerializedName("user")
    private UserFull user;
    
    public Integer getCid() {
        return this.cid;
    }
    
    public CommentRepliesItem setCid(final Integer cid) {
        this.cid = cid;
        return this;
    }
    
    public Integer getDate() {
        return this.date;
    }
    
    public CommentRepliesItem setDate(final Integer date) {
        this.date = date;
        return this;
    }
    
    public WidgetLikes getLikes() {
        return this.likes;
    }
    
    public CommentRepliesItem setLikes(final WidgetLikes likes) {
        this.likes = likes;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public CommentRepliesItem setText(final String text) {
        this.text = text;
        return this;
    }
    
    public Integer getUid() {
        return this.uid;
    }
    
    public CommentRepliesItem setUid(final Integer uid) {
        this.uid = uid;
        return this;
    }
    
    public UserFull getUser() {
        return this.user;
    }
    
    public CommentRepliesItem setUser(final UserFull user) {
        this.user = user;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.uid, this.text, this.user, this.cid, this.likes);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CommentRepliesItem commentRepliesItem = (CommentRepliesItem)o;
        return Objects.equals(this.date, commentRepliesItem.date) && Objects.equals(this.uid, commentRepliesItem.uid) && Objects.equals(this.text, commentRepliesItem.text) && Objects.equals(this.user, commentRepliesItem.user) && Objects.equals(this.cid, commentRepliesItem.cid) && Objects.equals(this.likes, commentRepliesItem.likes);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("CommentRepliesItem{");
        sb.append("date=").append(this.date);
        sb.append(", uid=").append(this.uid);
        sb.append(", text='").append(this.text).append("'");
        sb.append(", user=").append(this.user);
        sb.append(", cid=").append(this.cid);
        sb.append(", likes=").append(this.likes);
        sb.append('}');
        return sb.toString();
    }
}
