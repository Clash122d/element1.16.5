// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.widgets;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.UserFull;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.RepostsInfo;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.PostSource;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.LikesInfo;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.CommentAttachment;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class WidgetComment implements Validable
{
    @SerializedName("attachments")
    private List<CommentAttachment> attachments;
    @SerializedName("can_delete")
    private BoolInt canDelete;
    @SerializedName("comments")
    private CommentReplies comments;
    @SerializedName("date")
    @Required
    private Integer date;
    @SerializedName("from_id")
    @Required
    private Integer fromId;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("is_favorite")
    private BoolInt isFavorite;
    @SerializedName("likes")
    private LikesInfo likes;
    @SerializedName("media")
    private CommentMedia media;
    @SerializedName("owner_id")
    private Long ownerId;
    @SerializedName("post_source")
    private PostSource postSource;
    @SerializedName("post_type")
    @Required
    private String postType;
    @SerializedName("reposts")
    private RepostsInfo reposts;
    @SerializedName("short_text_rate")
    private Number shortTextRate;
    @SerializedName("text")
    @Required
    private String text;
    @SerializedName("to_id")
    @Required
    private Integer toId;
    @SerializedName("user")
    private UserFull user;
    
    public List<CommentAttachment> getAttachments() {
        return this.attachments;
    }
    
    public WidgetComment setAttachments(final List<CommentAttachment> attachments) {
        this.attachments = attachments;
        return this;
    }
    
    public boolean canDelete() {
        return this.canDelete == BoolInt.YES;
    }
    
    public BoolInt getCanDelete() {
        return this.canDelete;
    }
    
    public CommentReplies getComments() {
        return this.comments;
    }
    
    public WidgetComment setComments(final CommentReplies comments) {
        this.comments = comments;
        return this;
    }
    
    public Integer getDate() {
        return this.date;
    }
    
    public WidgetComment setDate(final Integer date) {
        this.date = date;
        return this;
    }
    
    public Integer getFromId() {
        return this.fromId;
    }
    
    public WidgetComment setFromId(final Integer fromId) {
        this.fromId = fromId;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public WidgetComment setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public boolean isFavorite() {
        return this.isFavorite == BoolInt.YES;
    }
    
    public BoolInt getIsFavorite() {
        return this.isFavorite;
    }
    
    public LikesInfo getLikes() {
        return this.likes;
    }
    
    public WidgetComment setLikes(final LikesInfo likes) {
        this.likes = likes;
        return this;
    }
    
    public CommentMedia getMedia() {
        return this.media;
    }
    
    public WidgetComment setMedia(final CommentMedia media) {
        this.media = media;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public WidgetComment setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public PostSource getPostSource() {
        return this.postSource;
    }
    
    public WidgetComment setPostSource(final PostSource postSource) {
        this.postSource = postSource;
        return this;
    }
    
    public String getPostType() {
        return this.postType;
    }
    
    public WidgetComment setPostType(final String postType) {
        this.postType = postType;
        return this;
    }
    
    public RepostsInfo getReposts() {
        return this.reposts;
    }
    
    public WidgetComment setReposts(final RepostsInfo reposts) {
        this.reposts = reposts;
        return this;
    }
    
    public Number getShortTextRate() {
        return this.shortTextRate;
    }
    
    public WidgetComment setShortTextRate(final Number shortTextRate) {
        this.shortTextRate = shortTextRate;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public WidgetComment setText(final String text) {
        this.text = text;
        return this;
    }
    
    public Integer getToId() {
        return this.toId;
    }
    
    public WidgetComment setToId(final Integer toId) {
        this.toId = toId;
        return this;
    }
    
    public UserFull getUser() {
        return this.user;
    }
    
    public WidgetComment setUser(final UserFull user) {
        this.user = user;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.toId, this.attachments, this.comments, this.postType, this.shortTextRate, this.postSource, this.media, this.ownerId, this.fromId, this.canDelete, this.id, this.text, this.user, this.reposts, this.isFavorite, this.likes);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final WidgetComment widgetComment = (WidgetComment)o;
        return Objects.equals(this.date, widgetComment.date) && Objects.equals(this.attachments, widgetComment.attachments) && Objects.equals(this.comments, widgetComment.comments) && Objects.equals(this.fromId, widgetComment.fromId) && Objects.equals(this.isFavorite, widgetComment.isFavorite) && Objects.equals(this.ownerId, widgetComment.ownerId) && Objects.equals(this.toId, widgetComment.toId) && Objects.equals(this.media, widgetComment.media) && Objects.equals(this.shortTextRate, widgetComment.shortTextRate) && Objects.equals(this.canDelete, widgetComment.canDelete) && Objects.equals(this.postSource, widgetComment.postSource) && Objects.equals(this.postType, widgetComment.postType) && Objects.equals(this.id, widgetComment.id) && Objects.equals(this.text, widgetComment.text) && Objects.equals(this.user, widgetComment.user) && Objects.equals(this.reposts, widgetComment.reposts) && Objects.equals(this.likes, widgetComment.likes);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("WidgetComment{");
        sb.append("date=").append(this.date);
        sb.append(", attachments=").append(this.attachments);
        sb.append(", comments=").append(this.comments);
        sb.append(", fromId=").append(this.fromId);
        sb.append(", isFavorite=").append(this.isFavorite);
        sb.append(", ownerId=").append(this.ownerId);
        sb.append(", toId=").append(this.toId);
        sb.append(", media=").append(this.media);
        sb.append(", shortTextRate=").append(this.shortTextRate);
        sb.append(", canDelete=").append(this.canDelete);
        sb.append(", postSource=").append(this.postSource);
        sb.append(", postType='").append(this.postType).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", text='").append(this.text).append("'");
        sb.append(", user=").append(this.user);
        sb.append(", reposts=").append(this.reposts);
        sb.append(", likes=").append(this.likes);
        sb.append('}');
        return sb.toString();
    }
}
