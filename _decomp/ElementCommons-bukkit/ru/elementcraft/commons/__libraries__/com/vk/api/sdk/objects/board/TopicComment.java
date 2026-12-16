// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.board;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.LikesInfo;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.CommentAttachment;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class TopicComment implements Validable
{
    @SerializedName("attachments")
    private List<CommentAttachment> attachments;
    @SerializedName("can_edit")
    private BoolInt canEdit;
    @SerializedName("date")
    @Required
    private Integer date;
    @SerializedName("from_id")
    @Required
    private Long fromId;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("likes")
    private LikesInfo likes;
    @SerializedName("real_offset")
    private Integer realOffset;
    @SerializedName("text")
    @Required
    private String text;
    
    public List<CommentAttachment> getAttachments() {
        return this.attachments;
    }
    
    public TopicComment setAttachments(final List<CommentAttachment> attachments) {
        this.attachments = attachments;
        return this;
    }
    
    public boolean canEdit() {
        return this.canEdit == BoolInt.YES;
    }
    
    public BoolInt getCanEdit() {
        return this.canEdit;
    }
    
    public Integer getDate() {
        return this.date;
    }
    
    public TopicComment setDate(final Integer date) {
        this.date = date;
        return this;
    }
    
    public Long getFromId() {
        return this.fromId;
    }
    
    public TopicComment setFromId(final Long fromId) {
        this.fromId = fromId;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public TopicComment setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public LikesInfo getLikes() {
        return this.likes;
    }
    
    public TopicComment setLikes(final LikesInfo likes) {
        this.likes = likes;
        return this;
    }
    
    public Integer getRealOffset() {
        return this.realOffset;
    }
    
    public TopicComment setRealOffset(final Integer realOffset) {
        this.realOffset = realOffset;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public TopicComment setText(final String text) {
        this.text = text;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.realOffset, this.attachments, this.canEdit, this.id, this.text, this.fromId, this.likes);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final TopicComment topicComment = (TopicComment)o;
        return Objects.equals(this.date, topicComment.date) && Objects.equals(this.realOffset, topicComment.realOffset) && Objects.equals(this.attachments, topicComment.attachments) && Objects.equals(this.fromId, topicComment.fromId) && Objects.equals(this.canEdit, topicComment.canEdit) && Objects.equals(this.id, topicComment.id) && Objects.equals(this.text, topicComment.text) && Objects.equals(this.likes, topicComment.likes);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("TopicComment{");
        sb.append("date=").append(this.date);
        sb.append(", realOffset=").append(this.realOffset);
        sb.append(", attachments=").append(this.attachments);
        sb.append(", fromId=").append(this.fromId);
        sb.append(", canEdit=").append(this.canEdit);
        sb.append(", id=").append(this.id);
        sb.append(", text='").append(this.text).append("'");
        sb.append(", likes=").append(this.likes);
        sb.append('}');
        return sb.toString();
    }
}
