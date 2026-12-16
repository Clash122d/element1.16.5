// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.notes;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.net.URI;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Note implements Validable
{
    @SerializedName("can_comment")
    private BoolInt canComment;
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
    
    public boolean canComment() {
        return this.canComment == BoolInt.YES;
    }
    
    public BoolInt getCanComment() {
        return this.canComment;
    }
    
    public Integer getComments() {
        return this.comments;
    }
    
    public Note setComments(final Integer comments) {
        this.comments = comments;
        return this;
    }
    
    public Integer getDate() {
        return this.date;
    }
    
    public Note setDate(final Integer date) {
        this.date = date;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public Note setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public Note setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public List<String> getPrivacyComment() {
        return this.privacyComment;
    }
    
    public Note setPrivacyComment(final List<String> privacyComment) {
        this.privacyComment = privacyComment;
        return this;
    }
    
    public List<String> getPrivacyView() {
        return this.privacyView;
    }
    
    public Note setPrivacyView(final List<String> privacyView) {
        this.privacyView = privacyView;
        return this;
    }
    
    public Integer getReadComments() {
        return this.readComments;
    }
    
    public Note setReadComments(final Integer readComments) {
        this.readComments = readComments;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public Note setText(final String text) {
        this.text = text;
        return this;
    }
    
    public String getTextWiki() {
        return this.textWiki;
    }
    
    public Note setTextWiki(final String textWiki) {
        this.textWiki = textWiki;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public Note setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    public URI getViewUrl() {
        return this.viewUrl;
    }
    
    public Note setViewUrl(final URI viewUrl) {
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
        final Note note = (Note)o;
        return Objects.equals(this.date, note.date) && Objects.equals(this.canComment, note.canComment) && Objects.equals(this.comments, note.comments) && Objects.equals(this.ownerId, note.ownerId) && Objects.equals(this.privacyComment, note.privacyComment) && Objects.equals(this.readComments, note.readComments) && Objects.equals(this.viewUrl, note.viewUrl) && Objects.equals(this.id, note.id) && Objects.equals(this.text, note.text) && Objects.equals(this.textWiki, note.textWiki) && Objects.equals(this.title, note.title) && Objects.equals(this.privacyView, note.privacyView);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Note{");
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
