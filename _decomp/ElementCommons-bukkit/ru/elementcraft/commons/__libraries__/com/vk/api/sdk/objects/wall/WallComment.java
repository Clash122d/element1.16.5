// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.comment.Thread;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.LikesInfo;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class WallComment implements Validable
{
    @SerializedName("attachments")
    private List<WallpostAttachment> attachments;
    @SerializedName("can_edit")
    private BoolInt canEdit;
    @SerializedName("date")
    @Required
    private Integer date;
    @SerializedName("deleted")
    private Boolean deleted;
    @SerializedName("donut")
    private WallCommentDonut donut;
    @SerializedName("from_id")
    @Required
    private Long fromId;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("is_from_post_author")
    private Boolean isFromPostAuthor;
    @SerializedName("likes")
    private LikesInfo likes;
    @SerializedName("owner_id")
    private Long ownerId;
    @SerializedName("parents_stack")
    private List<Integer> parentsStack;
    @SerializedName("photo_id")
    private Integer photoId;
    @SerializedName("pid")
    private Integer pid;
    @SerializedName("post_id")
    private Integer postId;
    @SerializedName("real_offset")
    private Integer realOffset;
    @SerializedName("reply_to_comment")
    private Integer replyToComment;
    @SerializedName("reply_to_user")
    private Long replyToUser;
    @SerializedName("text")
    @Required
    private String text;
    @SerializedName("thread")
    private Thread thread;
    @SerializedName("video_id")
    private Integer videoId;
    
    public List<WallpostAttachment> getAttachments() {
        return this.attachments;
    }
    
    public WallComment setAttachments(final List<WallpostAttachment> attachments) {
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
    
    public WallComment setDate(final Integer date) {
        this.date = date;
        return this;
    }
    
    public Boolean getDeleted() {
        return this.deleted;
    }
    
    public WallComment setDeleted(final Boolean deleted) {
        this.deleted = deleted;
        return this;
    }
    
    public WallCommentDonut getDonut() {
        return this.donut;
    }
    
    public WallComment setDonut(final WallCommentDonut donut) {
        this.donut = donut;
        return this;
    }
    
    public Long getFromId() {
        return this.fromId;
    }
    
    public WallComment setFromId(final Long fromId) {
        this.fromId = fromId;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public WallComment setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Boolean getIsFromPostAuthor() {
        return this.isFromPostAuthor;
    }
    
    public WallComment setIsFromPostAuthor(final Boolean isFromPostAuthor) {
        this.isFromPostAuthor = isFromPostAuthor;
        return this;
    }
    
    public LikesInfo getLikes() {
        return this.likes;
    }
    
    public WallComment setLikes(final LikesInfo likes) {
        this.likes = likes;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public WallComment setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public List<Integer> getParentsStack() {
        return this.parentsStack;
    }
    
    public WallComment setParentsStack(final List<Integer> parentsStack) {
        this.parentsStack = parentsStack;
        return this;
    }
    
    public Integer getPhotoId() {
        return this.photoId;
    }
    
    public WallComment setPhotoId(final Integer photoId) {
        this.photoId = photoId;
        return this;
    }
    
    public Integer getPid() {
        return this.pid;
    }
    
    public WallComment setPid(final Integer pid) {
        this.pid = pid;
        return this;
    }
    
    public Integer getPostId() {
        return this.postId;
    }
    
    public WallComment setPostId(final Integer postId) {
        this.postId = postId;
        return this;
    }
    
    public Integer getRealOffset() {
        return this.realOffset;
    }
    
    public WallComment setRealOffset(final Integer realOffset) {
        this.realOffset = realOffset;
        return this;
    }
    
    public Integer getReplyToComment() {
        return this.replyToComment;
    }
    
    public WallComment setReplyToComment(final Integer replyToComment) {
        this.replyToComment = replyToComment;
        return this;
    }
    
    public Long getReplyToUser() {
        return this.replyToUser;
    }
    
    public WallComment setReplyToUser(final Long replyToUser) {
        this.replyToUser = replyToUser;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public WallComment setText(final String text) {
        this.text = text;
        return this;
    }
    
    public Thread getThread() {
        return this.thread;
    }
    
    public WallComment setThread(final Thread thread) {
        this.thread = thread;
        return this;
    }
    
    public Integer getVideoId() {
        return this.videoId;
    }
    
    public WallComment setVideoId(final Integer videoId) {
        this.videoId = videoId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.attachments, this.canEdit, this.photoId, this.pid, this.isFromPostAuthor, this.videoId, this.thread, this.postId, this.ownerId, this.fromId, this.replyToComment, this.parentsStack, this.realOffset, this.deleted, this.donut, this.id, this.text, this.replyToUser, this.likes);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final WallComment wallComment = (WallComment)o;
        return Objects.equals(this.date, wallComment.date) && Objects.equals(this.attachments, wallComment.attachments) && Objects.equals(this.fromId, wallComment.fromId) && Objects.equals(this.replyToComment, wallComment.replyToComment) && Objects.equals(this.photoId, wallComment.photoId) && Objects.equals(this.parentsStack, wallComment.parentsStack) && Objects.equals(this.ownerId, wallComment.ownerId) && Objects.equals(this.canEdit, wallComment.canEdit) && Objects.equals(this.pid, wallComment.pid) && Objects.equals(this.thread, wallComment.thread) && Objects.equals(this.realOffset, wallComment.realOffset) && Objects.equals(this.deleted, wallComment.deleted) && Objects.equals(this.postId, wallComment.postId) && Objects.equals(this.replyToUser, wallComment.replyToUser) && Objects.equals(this.donut, wallComment.donut) && Objects.equals(this.id, wallComment.id) && Objects.equals(this.isFromPostAuthor, wallComment.isFromPostAuthor) && Objects.equals(this.text, wallComment.text) && Objects.equals(this.likes, wallComment.likes) && Objects.equals(this.videoId, wallComment.videoId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("WallComment{");
        sb.append("date=").append(this.date);
        sb.append(", attachments=").append(this.attachments);
        sb.append(", fromId=").append(this.fromId);
        sb.append(", replyToComment=").append(this.replyToComment);
        sb.append(", photoId=").append(this.photoId);
        sb.append(", parentsStack=").append(this.parentsStack);
        sb.append(", ownerId=").append(this.ownerId);
        sb.append(", canEdit=").append(this.canEdit);
        sb.append(", pid=").append(this.pid);
        sb.append(", thread=").append(this.thread);
        sb.append(", realOffset=").append(this.realOffset);
        sb.append(", deleted=").append(this.deleted);
        sb.append(", postId=").append(this.postId);
        sb.append(", replyToUser=").append(this.replyToUser);
        sb.append(", donut=").append(this.donut);
        sb.append(", id=").append(this.id);
        sb.append(", isFromPostAuthor=").append(this.isFromPostAuthor);
        sb.append(", text='").append(this.text).append("'");
        sb.append(", likes=").append(this.likes);
        sb.append(", videoId=").append(this.videoId);
        sb.append('}');
        return sb.toString();
    }
}
