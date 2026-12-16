// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stats;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Activity implements Validable
{
    @SerializedName("comments")
    private Integer comments;
    @SerializedName("copies")
    private Integer copies;
    @SerializedName("hidden")
    private Integer hidden;
    @SerializedName("likes")
    private Integer likes;
    @SerializedName("subscribed")
    private Integer subscribed;
    @SerializedName("unsubscribed")
    private Integer unsubscribed;
    
    public Integer getComments() {
        return this.comments;
    }
    
    public Activity setComments(final Integer comments) {
        this.comments = comments;
        return this;
    }
    
    public Integer getCopies() {
        return this.copies;
    }
    
    public Activity setCopies(final Integer copies) {
        this.copies = copies;
        return this;
    }
    
    public Integer getHidden() {
        return this.hidden;
    }
    
    public Activity setHidden(final Integer hidden) {
        this.hidden = hidden;
        return this;
    }
    
    public Integer getLikes() {
        return this.likes;
    }
    
    public Activity setLikes(final Integer likes) {
        this.likes = likes;
        return this;
    }
    
    public Integer getSubscribed() {
        return this.subscribed;
    }
    
    public Activity setSubscribed(final Integer subscribed) {
        this.subscribed = subscribed;
        return this;
    }
    
    public Integer getUnsubscribed() {
        return this.unsubscribed;
    }
    
    public Activity setUnsubscribed(final Integer unsubscribed) {
        this.unsubscribed = unsubscribed;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.subscribed, this.unsubscribed, this.comments, this.copies, this.hidden, this.likes);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Activity activity = (Activity)o;
        return Objects.equals(this.subscribed, activity.subscribed) && Objects.equals(this.unsubscribed, activity.unsubscribed) && Objects.equals(this.comments, activity.comments) && Objects.equals(this.copies, activity.copies) && Objects.equals(this.hidden, activity.hidden) && Objects.equals(this.likes, activity.likes);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Activity{");
        sb.append("subscribed=").append(this.subscribed);
        sb.append(", unsubscribed=").append(this.unsubscribed);
        sb.append(", comments=").append(this.comments);
        sb.append(", copies=").append(this.copies);
        sb.append(", hidden=").append(this.hidden);
        sb.append(", likes=").append(this.likes);
        sb.append('}');
        return sb.toString();
    }
}
