// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.net.URI;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class AttachedNote implements Validable
{
    @SerializedName("can_comment")
    private Integer canComment;
    @SerializedName("comments")
    @Required
    private Integer comments;
    @SerializedName("date")
    @Required
    private Integer date;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("owner_id")
    @Required
    private Long ownerId;
    @SerializedName("privacy_comment")
    private List<String> privacyComment;
    @SerializedName("privacy_view")
    private List<String> privacyView;
    @SerializedName("read_comments")
    @Required
    private Integer readComments;
    @SerializedName("text")
    private String text;
    @SerializedName("text_wiki")
    private String textWiki;
    @SerializedName("title")
    @Required
    private String title;
    @SerializedName("view_url")
    @Required
    private URI viewUrl;
    
    public Integer getCanComment() {
        return this.canComment;
    }
    
    public AttachedNote setCanComment(final Integer canComment) {
        this.canComment = canComment;
        return this;
    }
    
    public Integer getComments() {
        return this.comments;
    }
    
    public AttachedNote setComments(final Integer comments) {
        this.comments = comments;
        return this;
    }
    
    public Integer getDate() {
        return this.date;
    }
    
    public AttachedNote setDate(final Integer date) {
        this.date = date;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public AttachedNote setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public AttachedNote setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public List<String> getPrivacyComment() {
        return this.privacyComment;
    }
    
    public AttachedNote setPrivacyComment(final List<String> privacyComment) {
        this.privacyComment = privacyComment;
        return this;
    }
    
    public List<String> getPrivacyView() {
        return this.privacyView;
    }
    
    public AttachedNote setPrivacyView(final List<String> privacyView) {
        this.privacyView = privacyView;
        return this;
    }
    
    public Integer getReadComments() {
        return this.readComments;
    }
    
    public AttachedNote setReadComments(final Integer readComments) {
        this.readComments = readComments;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public AttachedNote setText(final String text) {
        this.text = text;
        return this;
    }
    
    public String getTextWiki() {
        return this.textWiki;
    }
    
    public AttachedNote setTextWiki(final String textWiki) {
        this.textWiki = textWiki;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public AttachedNote setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    public URI getViewUrl() {
        return this.viewUrl;
    }
    
    public AttachedNote setViewUrl(final URI viewUrl) {
        this.viewUrl = viewUrl;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.privacyView, this.textWiki, this.comments, this.privacyComment, this.viewUrl, this.canComment, this.id, this.text, this.ownerId, this.title, this.readComments);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final AttachedNote attachedNote = (AttachedNote)o;
        return Objects.equals(this.date, attachedNote.date) && Objects.equals(this.canComment, attachedNote.canComment) && Objects.equals(this.comments, attachedNote.comments) && Objects.equals(this.ownerId, attachedNote.ownerId) && Objects.equals(this.privacyComment, attachedNote.privacyComment) && Objects.equals(this.readComments, attachedNote.readComments) && Objects.equals(this.viewUrl, attachedNote.viewUrl) && Objects.equals(this.id, attachedNote.id) && Objects.equals(this.text, attachedNote.text) && Objects.equals(this.textWiki, attachedNote.textWiki) && Objects.equals(this.title, attachedNote.title) && Objects.equals(this.privacyView, attachedNote.privacyView);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("AttachedNote{");
        sb.append("date=").append(this.date);
        sb.append(", canComment=").append(this.canComment);
        sb.append(", comments=").append(this.comments);
        sb.append(", ownerId=").append(this.ownerId);
        sb.append(", privacyComment='").append(this.privacyComment).append("'");
        sb.append(", readComments=").append(this.readComments);
        sb.append(", viewUrl=").append(this.viewUrl);
        sb.append(", id=").append(this.id);
        sb.append(", text='").append(this.text).append("'");
        sb.append(", textWiki='").append(this.textWiki).append("'");
        sb.append(", title='").append(this.title).append("'");
        sb.append(", privacyView='").append(this.privacyView).append("'");
        sb.append('}');
        return sb.toString();
    }
}
