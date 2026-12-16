// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.bugtracker;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Comment implements Validable
{
    @SerializedName("attachments")
    private List<Attachment> attachments;
    @SerializedName("author_name")
    private String authorName;
    @SerializedName("author_photo")
    private String authorPhoto;
    @SerializedName("bugreport_id")
    @Required
    private Integer bugreportId;
    @SerializedName("can_edit")
    private Boolean canEdit;
    @SerializedName("can_remove")
    private Boolean canRemove;
    @SerializedName("comment_id")
    @Required
    private Integer commentId;
    @SerializedName("created")
    @Required
    private Integer created;
    @SerializedName("from_id")
    private Integer fromId;
    @SerializedName("is_hidden")
    private Boolean isHidden;
    @SerializedName("is_unread")
    private Boolean isUnread;
    @SerializedName("meta_text")
    private String metaText;
    @SerializedName("text")
    @Required
    private String text;
    
    public List<Attachment> getAttachments() {
        return this.attachments;
    }
    
    public Comment setAttachments(final List<Attachment> attachments) {
        this.attachments = attachments;
        return this;
    }
    
    public String getAuthorName() {
        return this.authorName;
    }
    
    public Comment setAuthorName(final String authorName) {
        this.authorName = authorName;
        return this;
    }
    
    public String getAuthorPhoto() {
        return this.authorPhoto;
    }
    
    public Comment setAuthorPhoto(final String authorPhoto) {
        this.authorPhoto = authorPhoto;
        return this;
    }
    
    public Integer getBugreportId() {
        return this.bugreportId;
    }
    
    public Comment setBugreportId(final Integer bugreportId) {
        this.bugreportId = bugreportId;
        return this;
    }
    
    public Boolean getCanEdit() {
        return this.canEdit;
    }
    
    public Comment setCanEdit(final Boolean canEdit) {
        this.canEdit = canEdit;
        return this;
    }
    
    public Boolean getCanRemove() {
        return this.canRemove;
    }
    
    public Comment setCanRemove(final Boolean canRemove) {
        this.canRemove = canRemove;
        return this;
    }
    
    public Integer getCommentId() {
        return this.commentId;
    }
    
    public Comment setCommentId(final Integer commentId) {
        this.commentId = commentId;
        return this;
    }
    
    public Integer getCreated() {
        return this.created;
    }
    
    public Comment setCreated(final Integer created) {
        this.created = created;
        return this;
    }
    
    public Integer getFromId() {
        return this.fromId;
    }
    
    public Comment setFromId(final Integer fromId) {
        this.fromId = fromId;
        return this;
    }
    
    public Boolean getIsHidden() {
        return this.isHidden;
    }
    
    public Comment setIsHidden(final Boolean isHidden) {
        this.isHidden = isHidden;
        return this;
    }
    
    public Boolean getIsUnread() {
        return this.isUnread;
    }
    
    public Comment setIsUnread(final Boolean isUnread) {
        this.isUnread = isUnread;
        return this;
    }
    
    public String getMetaText() {
        return this.metaText;
    }
    
    public Comment setMetaText(final String metaText) {
        this.metaText = metaText;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public Comment setText(final String text) {
        this.text = text;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.attachments, this.created, this.canEdit, this.fromId, this.authorPhoto, this.isUnread, this.isHidden, this.canRemove, this.bugreportId, this.metaText, this.authorName, this.commentId, this.text);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Comment comment = (Comment)o;
        return Objects.equals(this.authorName, comment.authorName) && Objects.equals(this.canRemove, comment.canRemove) && Objects.equals(this.attachments, comment.attachments) && Objects.equals(this.fromId, comment.fromId) && Objects.equals(this.metaText, comment.metaText) && Objects.equals(this.created, comment.created) && Objects.equals(this.isHidden, comment.isHidden) && Objects.equals(this.canEdit, comment.canEdit) && Objects.equals(this.commentId, comment.commentId) && Objects.equals(this.authorPhoto, comment.authorPhoto) && Objects.equals(this.bugreportId, comment.bugreportId) && Objects.equals(this.isUnread, comment.isUnread) && Objects.equals(this.text, comment.text);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Comment{");
        sb.append("authorName='").append(this.authorName).append("'");
        sb.append(", canRemove=").append(this.canRemove);
        sb.append(", attachments=").append(this.attachments);
        sb.append(", fromId=").append(this.fromId);
        sb.append(", metaText='").append(this.metaText).append("'");
        sb.append(", created=").append(this.created);
        sb.append(", isHidden=").append(this.isHidden);
        sb.append(", canEdit=").append(this.canEdit);
        sb.append(", commentId=").append(this.commentId);
        sb.append(", authorPhoto='").append(this.authorPhoto).append("'");
        sb.append(", bugreportId=").append(this.bugreportId);
        sb.append(", isUnread=").append(this.isUnread);
        sb.append(", text='").append(this.text).append("'");
        sb.append('}');
        return sb.toString();
    }
}
