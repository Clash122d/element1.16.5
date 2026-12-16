// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.board;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Topic implements Validable
{
    @SerializedName("comments")
    private Integer comments;
    @SerializedName("created")
    private Integer created;
    @SerializedName("created_by")
    private Long createdBy;
    @SerializedName("first_comment")
    private String firstComment;
    @SerializedName("id")
    private Integer id;
    @SerializedName("is_closed")
    private BoolInt isClosed;
    @SerializedName("is_fixed")
    private BoolInt isFixed;
    @SerializedName("last_comment")
    private String lastComment;
    @SerializedName("title")
    private String title;
    @SerializedName("updated")
    private Integer updated;
    @SerializedName("updated_by")
    private Long updatedBy;
    
    public Integer getComments() {
        return this.comments;
    }
    
    public Topic setComments(final Integer comments) {
        this.comments = comments;
        return this;
    }
    
    public Integer getCreated() {
        return this.created;
    }
    
    public Topic setCreated(final Integer created) {
        this.created = created;
        return this;
    }
    
    public Long getCreatedBy() {
        return this.createdBy;
    }
    
    public Topic setCreatedBy(final Long createdBy) {
        this.createdBy = createdBy;
        return this;
    }
    
    public String getFirstComment() {
        return this.firstComment;
    }
    
    public Topic setFirstComment(final String firstComment) {
        this.firstComment = firstComment;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public Topic setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public boolean isClosed() {
        return this.isClosed == BoolInt.YES;
    }
    
    public BoolInt getIsClosed() {
        return this.isClosed;
    }
    
    public boolean isFixed() {
        return this.isFixed == BoolInt.YES;
    }
    
    public BoolInt getIsFixed() {
        return this.isFixed;
    }
    
    public String getLastComment() {
        return this.lastComment;
    }
    
    public Topic setLastComment(final String lastComment) {
        this.lastComment = lastComment;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public Topic setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    public Integer getUpdated() {
        return this.updated;
    }
    
    public Topic setUpdated(final Integer updated) {
        this.updated = updated;
        return this;
    }
    
    public Long getUpdatedBy() {
        return this.updatedBy;
    }
    
    public Topic setUpdatedBy(final Long updatedBy) {
        this.updatedBy = updatedBy;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.firstComment, this.comments, this.updatedBy, this.isClosed, this.createdBy, this.created, this.lastComment, this.id, this.title, this.isFixed, this.updated);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Topic topic = (Topic)o;
        return Objects.equals(this.comments, topic.comments) && Objects.equals(this.created, topic.created) && Objects.equals(this.updatedBy, topic.updatedBy) && Objects.equals(this.lastComment, topic.lastComment) && Objects.equals(this.id, topic.id) && Objects.equals(this.isFixed, topic.isFixed) && Objects.equals(this.title, topic.title) && Objects.equals(this.createdBy, topic.createdBy) && Objects.equals(this.updated, topic.updated) && Objects.equals(this.firstComment, topic.firstComment) && Objects.equals(this.isClosed, topic.isClosed);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Topic{");
        sb.append("comments=").append(this.comments);
        sb.append(", created=").append(this.created);
        sb.append(", updatedBy=").append(this.updatedBy);
        sb.append(", lastComment='").append(this.lastComment).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", isFixed=").append(this.isFixed);
        sb.append(", title='").append(this.title).append("'");
        sb.append(", createdBy=").append(this.createdBy);
        sb.append(", updated=").append(this.updated);
        sb.append(", firstComment='").append(this.firstComment).append("'");
        sb.append(", isClosed=").append(this.isClosed);
        sb.append('}');
        return sb.toString();
    }
}
