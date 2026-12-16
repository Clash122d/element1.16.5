// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.Views;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.RepostsInfo;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.PostType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.PostSource;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.LikesInfo;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.Geo;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.WallpostDonut;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.PostCopyright;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.WallpostFull;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.CommentsInfo;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.WallpostAttachment;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class CommentsItemTypePost extends CommentsItemBase implements CommentsItem, Validable
{
    @SerializedName("access_key")
    private String accessKey;
    @SerializedName("attachments")
    private List<WallpostAttachment> attachments;
    @SerializedName("can_delete")
    private BoolInt canDelete;
    @SerializedName("can_edit")
    private BoolInt canEdit;
    @SerializedName("can_pin")
    private BoolInt canPin;
    @SerializedName("carousel_offset")
    private Integer carouselOffset;
    @SerializedName("comments")
    private CommentsInfo comments;
    @SerializedName("copy_history")
    private List<WallpostFull> copyHistory;
    @SerializedName("copyright")
    private PostCopyright copyright;
    @SerializedName("created_by")
    private Long createdBy;
    @SerializedName("deleted_details")
    private String deletedDetails;
    @SerializedName("deleted_reason")
    private String deletedReason;
    @SerializedName("donut")
    private WallpostDonut donut;
    @SerializedName("donut_miniapp_url")
    private URI donutMiniappUrl;
    @SerializedName("edited")
    private Integer edited;
    @SerializedName("feedback")
    private ItemWallpostFeedback feedback;
    @SerializedName("from_id")
    private Long fromId;
    @SerializedName("geo")
    private Geo geo;
    @SerializedName("hash")
    private String hash;
    @SerializedName("id")
    private Integer id;
    @SerializedName("inner_type")
    @Required
    private CommentsItemTypePostInnerType innerType;
    @SerializedName("is_archived")
    private Boolean isArchived;
    @SerializedName("is_deleted")
    private Boolean isDeleted;
    @SerializedName("is_favorite")
    private Boolean isFavorite;
    @SerializedName("is_pinned")
    private BoolInt isPinned;
    @SerializedName("likes")
    private LikesInfo likes;
    @SerializedName("marked_as_ads")
    private BoolInt markedAsAds;
    @SerializedName("owner_id")
    private Long ownerId;
    @SerializedName("parents_stack")
    private List<Integer> parentsStack;
    @SerializedName("post_source")
    private PostSource postSource;
    @SerializedName("post_type")
    private PostType postType;
    @SerializedName("reposts")
    private RepostsInfo reposts;
    @SerializedName("short_text_rate")
    private Number shortTextRate;
    @SerializedName("signer_id")
    private Long signerId;
    @SerializedName("text")
    private String text;
    @SerializedName("to_id")
    private Long toId;
    @SerializedName("topic_id")
    private CommentsItemTypePostTopicId topicId;
    @SerializedName("views")
    private Views views;
    
    public String getAccessKey() {
        return this.accessKey;
    }
    
    public CommentsItemTypePost setAccessKey(final String accessKey) {
        this.accessKey = accessKey;
        return this;
    }
    
    public List<WallpostAttachment> getAttachments() {
        return this.attachments;
    }
    
    public CommentsItemTypePost setAttachments(final List<WallpostAttachment> attachments) {
        this.attachments = attachments;
        return this;
    }
    
    public boolean canDelete() {
        return this.canDelete == BoolInt.YES;
    }
    
    public BoolInt getCanDelete() {
        return this.canDelete;
    }
    
    public boolean canEdit() {
        return this.canEdit == BoolInt.YES;
    }
    
    public BoolInt getCanEdit() {
        return this.canEdit;
    }
    
    public boolean canPin() {
        return this.canPin == BoolInt.YES;
    }
    
    public BoolInt getCanPin() {
        return this.canPin;
    }
    
    public Integer getCarouselOffset() {
        return this.carouselOffset;
    }
    
    public CommentsItemTypePost setCarouselOffset(final Integer carouselOffset) {
        this.carouselOffset = carouselOffset;
        return this;
    }
    
    public CommentsInfo getComments() {
        return this.comments;
    }
    
    public CommentsItemTypePost setComments(final CommentsInfo comments) {
        this.comments = comments;
        return this;
    }
    
    public List<WallpostFull> getCopyHistory() {
        return this.copyHistory;
    }
    
    public CommentsItemTypePost setCopyHistory(final List<WallpostFull> copyHistory) {
        this.copyHistory = copyHistory;
        return this;
    }
    
    public PostCopyright getCopyright() {
        return this.copyright;
    }
    
    public CommentsItemTypePost setCopyright(final PostCopyright copyright) {
        this.copyright = copyright;
        return this;
    }
    
    public Long getCreatedBy() {
        return this.createdBy;
    }
    
    public CommentsItemTypePost setCreatedBy(final Long createdBy) {
        this.createdBy = createdBy;
        return this;
    }
    
    public String getDeletedDetails() {
        return this.deletedDetails;
    }
    
    public CommentsItemTypePost setDeletedDetails(final String deletedDetails) {
        this.deletedDetails = deletedDetails;
        return this;
    }
    
    public String getDeletedReason() {
        return this.deletedReason;
    }
    
    public CommentsItemTypePost setDeletedReason(final String deletedReason) {
        this.deletedReason = deletedReason;
        return this;
    }
    
    public WallpostDonut getDonut() {
        return this.donut;
    }
    
    public CommentsItemTypePost setDonut(final WallpostDonut donut) {
        this.donut = donut;
        return this;
    }
    
    public URI getDonutMiniappUrl() {
        return this.donutMiniappUrl;
    }
    
    public CommentsItemTypePost setDonutMiniappUrl(final URI donutMiniappUrl) {
        this.donutMiniappUrl = donutMiniappUrl;
        return this;
    }
    
    public Integer getEdited() {
        return this.edited;
    }
    
    public CommentsItemTypePost setEdited(final Integer edited) {
        this.edited = edited;
        return this;
    }
    
    public ItemWallpostFeedback getFeedback() {
        return this.feedback;
    }
    
    public CommentsItemTypePost setFeedback(final ItemWallpostFeedback feedback) {
        this.feedback = feedback;
        return this;
    }
    
    public Long getFromId() {
        return this.fromId;
    }
    
    public CommentsItemTypePost setFromId(final Long fromId) {
        this.fromId = fromId;
        return this;
    }
    
    public Geo getGeo() {
        return this.geo;
    }
    
    public CommentsItemTypePost setGeo(final Geo geo) {
        this.geo = geo;
        return this;
    }
    
    public String getHash() {
        return this.hash;
    }
    
    public CommentsItemTypePost setHash(final String hash) {
        this.hash = hash;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public CommentsItemTypePost setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public CommentsItemTypePostInnerType getInnerType() {
        return this.innerType;
    }
    
    public CommentsItemTypePost setInnerType(final CommentsItemTypePostInnerType innerType) {
        this.innerType = innerType;
        return this;
    }
    
    public Boolean getIsArchived() {
        return this.isArchived;
    }
    
    public CommentsItemTypePost setIsArchived(final Boolean isArchived) {
        this.isArchived = isArchived;
        return this;
    }
    
    public Boolean getIsDeleted() {
        return this.isDeleted;
    }
    
    public CommentsItemTypePost setIsDeleted(final Boolean isDeleted) {
        this.isDeleted = isDeleted;
        return this;
    }
    
    public Boolean getIsFavorite() {
        return this.isFavorite;
    }
    
    public CommentsItemTypePost setIsFavorite(final Boolean isFavorite) {
        this.isFavorite = isFavorite;
        return this;
    }
    
    public boolean isPinned() {
        return this.isPinned == BoolInt.YES;
    }
    
    public BoolInt getIsPinned() {
        return this.isPinned;
    }
    
    public LikesInfo getLikes() {
        return this.likes;
    }
    
    public CommentsItemTypePost setLikes(final LikesInfo likes) {
        this.likes = likes;
        return this;
    }
    
    public boolean isMarkedAsAds() {
        return this.markedAsAds == BoolInt.YES;
    }
    
    public BoolInt getMarkedAsAds() {
        return this.markedAsAds;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public CommentsItemTypePost setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public List<Integer> getParentsStack() {
        return this.parentsStack;
    }
    
    public CommentsItemTypePost setParentsStack(final List<Integer> parentsStack) {
        this.parentsStack = parentsStack;
        return this;
    }
    
    public PostSource getPostSource() {
        return this.postSource;
    }
    
    public CommentsItemTypePost setPostSource(final PostSource postSource) {
        this.postSource = postSource;
        return this;
    }
    
    public PostType getPostType() {
        return this.postType;
    }
    
    public CommentsItemTypePost setPostType(final PostType postType) {
        this.postType = postType;
        return this;
    }
    
    public RepostsInfo getReposts() {
        return this.reposts;
    }
    
    public CommentsItemTypePost setReposts(final RepostsInfo reposts) {
        this.reposts = reposts;
        return this;
    }
    
    public Number getShortTextRate() {
        return this.shortTextRate;
    }
    
    public CommentsItemTypePost setShortTextRate(final Number shortTextRate) {
        this.shortTextRate = shortTextRate;
        return this;
    }
    
    public Long getSignerId() {
        return this.signerId;
    }
    
    public CommentsItemTypePost setSignerId(final Long signerId) {
        this.signerId = signerId;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public CommentsItemTypePost setText(final String text) {
        this.text = text;
        return this;
    }
    
    public Long getToId() {
        return this.toId;
    }
    
    public CommentsItemTypePost setToId(final Long toId) {
        this.toId = toId;
        return this;
    }
    
    public CommentsItemTypePostTopicId getTopicId() {
        return this.topicId;
    }
    
    public CommentsItemTypePost setTopicId(final CommentsItemTypePostTopicId topicId) {
        this.topicId = topicId;
        return this;
    }
    
    public Views getViews() {
        return this.views;
    }
    
    public CommentsItemTypePost setViews(final Views views) {
        this.views = views;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.toId, this.carouselOffset, this.copyright, this.attachments, this.isArchived, this.canEdit, this.ownerId, this.feedback, this.geo, this.deletedReason, this.parentsStack, this.isDeleted, this.donut, this.canDelete, this.id, this.text, this.donutMiniappUrl, this.markedAsAds, this.canPin, this.views, this.likes, this.comments, this.isPinned, this.postType, this.edited, this.deletedDetails, this.shortTextRate, this.postSource, this.fromId, this.topicId, this.signerId, this.createdBy, this.accessKey, this.innerType, this.hash, this.reposts, this.isFavorite, this.copyHistory);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CommentsItemTypePost commentsItemTypePost = (CommentsItemTypePost)o;
        return Objects.equals(this.copyright, commentsItemTypePost.copyright) && Objects.equals(this.donutMiniappUrl, commentsItemTypePost.donutMiniappUrl) && Objects.equals(this.attachments, commentsItemTypePost.attachments) && Objects.equals(this.fromId, commentsItemTypePost.fromId) && Objects.equals(this.isFavorite, commentsItemTypePost.isFavorite) && Objects.equals(this.ownerId, commentsItemTypePost.ownerId) && Objects.equals(this.toId, commentsItemTypePost.toId) && Objects.equals(this.deletedDetails, commentsItemTypePost.deletedDetails) && Objects.equals(this.isPinned, commentsItemTypePost.isPinned) && Objects.equals(this.feedback, commentsItemTypePost.feedback) && Objects.equals(this.geo, commentsItemTypePost.geo) && Objects.equals(this.isDeleted, commentsItemTypePost.isDeleted) && Objects.equals(this.innerType, commentsItemTypePost.innerType) && Objects.equals(this.canDelete, commentsItemTypePost.canDelete) && Objects.equals(this.donut, commentsItemTypePost.donut) && Objects.equals(this.deletedReason, commentsItemTypePost.deletedReason) && Objects.equals(this.markedAsAds, commentsItemTypePost.markedAsAds) && Objects.equals(this.postType, commentsItemTypePost.postType) && Objects.equals(this.id, commentsItemTypePost.id) && Objects.equals(this.text, commentsItemTypePost.text) && Objects.equals(this.topicId, commentsItemTypePost.topicId) && Objects.equals(this.views, commentsItemTypePost.views) && Objects.equals(this.likes, commentsItemTypePost.likes) && Objects.equals(this.comments, commentsItemTypePost.comments) && Objects.equals(this.signerId, commentsItemTypePost.signerId) && Objects.equals(this.edited, commentsItemTypePost.edited) && Objects.equals(this.parentsStack, commentsItemTypePost.parentsStack) && Objects.equals(this.canEdit, commentsItemTypePost.canEdit) && Objects.equals(this.createdBy, commentsItemTypePost.createdBy) && Objects.equals(this.canPin, commentsItemTypePost.canPin) && Objects.equals(this.copyHistory, commentsItemTypePost.copyHistory) && Objects.equals(this.shortTextRate, commentsItemTypePost.shortTextRate) && Objects.equals(this.isArchived, commentsItemTypePost.isArchived) && Objects.equals(this.postSource, commentsItemTypePost.postSource) && Objects.equals(this.accessKey, commentsItemTypePost.accessKey) && Objects.equals(this.carouselOffset, commentsItemTypePost.carouselOffset) && Objects.equals(this.hash, commentsItemTypePost.hash) && Objects.equals(this.reposts, commentsItemTypePost.reposts);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("CommentsItemTypePost{");
        sb.append("copyright=").append(this.copyright);
        sb.append(", donutMiniappUrl=").append(this.donutMiniappUrl);
        sb.append(", attachments=").append(this.attachments);
        sb.append(", fromId=").append(this.fromId);
        sb.append(", isFavorite=").append(this.isFavorite);
        sb.append(", ownerId=").append(this.ownerId);
        sb.append(", toId=").append(this.toId);
        sb.append(", deletedDetails='").append(this.deletedDetails).append("'");
        sb.append(", isPinned=").append(this.isPinned);
        sb.append(", feedback=").append(this.feedback);
        sb.append(", geo=").append(this.geo);
        sb.append(", isDeleted=").append(this.isDeleted);
        sb.append(", innerType='").append(this.innerType).append("'");
        sb.append(", canDelete=").append(this.canDelete);
        sb.append(", donut=").append(this.donut);
        sb.append(", deletedReason='").append(this.deletedReason).append("'");
        sb.append(", markedAsAds=").append(this.markedAsAds);
        sb.append(", postType=").append(this.postType);
        sb.append(", id=").append(this.id);
        sb.append(", text='").append(this.text).append("'");
        sb.append(", topicId=").append(this.topicId);
        sb.append(", views=").append(this.views);
        sb.append(", likes=").append(this.likes);
        sb.append(", comments=").append(this.comments);
        sb.append(", signerId=").append(this.signerId);
        sb.append(", edited=").append(this.edited);
        sb.append(", parentsStack=").append(this.parentsStack);
        sb.append(", canEdit=").append(this.canEdit);
        sb.append(", createdBy=").append(this.createdBy);
        sb.append(", canPin=").append(this.canPin);
        sb.append(", copyHistory=").append(this.copyHistory);
        sb.append(", shortTextRate=").append(this.shortTextRate);
        sb.append(", isArchived=").append(this.isArchived);
        sb.append(", postSource=").append(this.postSource);
        sb.append(", accessKey='").append(this.accessKey).append("'");
        sb.append(", carouselOffset=").append(this.carouselOffset);
        sb.append(", hash='").append(this.hash).append("'");
        sb.append(", reposts=").append(this.reposts);
        sb.append('}');
        return sb.toString();
    }
}
