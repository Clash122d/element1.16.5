// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.notifications;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.LikesInfo;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Geo;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.WallpostAttachment;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Feedback implements Validable
{
    @SerializedName("attachments")
    private List<WallpostAttachment> attachments;
    @SerializedName("from_id")
    private Integer fromId;
    @SerializedName("geo")
    private Geo geo;
    @SerializedName("id")
    private Integer id;
    @SerializedName("likes")
    private LikesInfo likes;
    @SerializedName("text")
    private String text;
    @SerializedName("to_id")
    private Integer toId;
    
    public List<WallpostAttachment> getAttachments() {
        return this.attachments;
    }
    
    public Feedback setAttachments(final List<WallpostAttachment> attachments) {
        this.attachments = attachments;
        return this;
    }
    
    public Integer getFromId() {
        return this.fromId;
    }
    
    public Feedback setFromId(final Integer fromId) {
        this.fromId = fromId;
        return this;
    }
    
    public Geo getGeo() {
        return this.geo;
    }
    
    public Feedback setGeo(final Geo geo) {
        this.geo = geo;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public Feedback setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public LikesInfo getLikes() {
        return this.likes;
    }
    
    public Feedback setLikes(final LikesInfo likes) {
        this.likes = likes;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public Feedback setText(final String text) {
        this.text = text;
        return this;
    }
    
    public Integer getToId() {
        return this.toId;
    }
    
    public Feedback setToId(final Integer toId) {
        this.toId = toId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.geo, this.toId, this.attachments, this.id, this.text, this.fromId, this.likes);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Feedback feedback = (Feedback)o;
        return Objects.equals(this.geo, feedback.geo) && Objects.equals(this.attachments, feedback.attachments) && Objects.equals(this.fromId, feedback.fromId) && Objects.equals(this.toId, feedback.toId) && Objects.equals(this.id, feedback.id) && Objects.equals(this.text, feedback.text) && Objects.equals(this.likes, feedback.likes);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Feedback{");
        sb.append("geo=").append(this.geo);
        sb.append(", attachments=").append(this.attachments);
        sb.append(", fromId=").append(this.fromId);
        sb.append(", toId=").append(this.toId);
        sb.append(", id=").append(this.id);
        sb.append(", text='").append(this.text).append("'");
        sb.append(", likes=").append(this.likes);
        sb.append('}');
        return sb.toString();
    }
}
