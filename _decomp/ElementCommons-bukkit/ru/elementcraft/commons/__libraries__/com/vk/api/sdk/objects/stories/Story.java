// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.VideoFull;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.Photo;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Story implements Validable
{
    @SerializedName("access_key")
    private String accessKey;
    @SerializedName("can_ask")
    private BoolInt canAsk;
    @SerializedName("can_ask_anonymous")
    private BoolInt canAskAnonymous;
    @SerializedName("can_comment")
    private BoolInt canComment;
    @SerializedName("can_hide")
    private BoolInt canHide;
    @SerializedName("can_like")
    private Boolean canLike;
    @SerializedName("can_reply")
    private BoolInt canReply;
    @SerializedName("can_see")
    private BoolInt canSee;
    @SerializedName("can_share")
    private BoolInt canShare;
    @SerializedName("can_use_in_narrative")
    private Boolean canUseInNarrative;
    @SerializedName("clickable_stickers")
    private ClickableStickers clickableStickers;
    @SerializedName("date")
    private Integer date;
    @SerializedName("expires_at")
    private Integer expiresAt;
    @SerializedName("first_narrative_title")
    private String firstNarrativeTitle;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("is_deleted")
    private Boolean isDeleted;
    @SerializedName("is_expired")
    private Boolean isExpired;
    @SerializedName("link")
    private StoryLink link;
    @SerializedName("narratives_count")
    private Integer narrativesCount;
    @SerializedName("owner_id")
    @Required
    private Long ownerId;
    @SerializedName("parent_story")
    private Story parentStory;
    @SerializedName("parent_story_access_key")
    private String parentStoryAccessKey;
    @SerializedName("parent_story_id")
    private Integer parentStoryId;
    @SerializedName("parent_story_owner_id")
    private Integer parentStoryOwnerId;
    @SerializedName("photo")
    private Photo photo;
    @SerializedName("replies")
    private Replies replies;
    @SerializedName("seen")
    private BoolInt seen;
    @SerializedName("type")
    private StoryType type;
    @SerializedName("video")
    private VideoFull video;
    @SerializedName("views")
    private Integer views;
    
    public String getAccessKey() {
        return this.accessKey;
    }
    
    public Story setAccessKey(final String accessKey) {
        this.accessKey = accessKey;
        return this;
    }
    
    public boolean canAsk() {
        return this.canAsk == BoolInt.YES;
    }
    
    public BoolInt getCanAsk() {
        return this.canAsk;
    }
    
    public boolean canAskAnonymous() {
        return this.canAskAnonymous == BoolInt.YES;
    }
    
    public BoolInt getCanAskAnonymous() {
        return this.canAskAnonymous;
    }
    
    public boolean canComment() {
        return this.canComment == BoolInt.YES;
    }
    
    public BoolInt getCanComment() {
        return this.canComment;
    }
    
    public boolean canHide() {
        return this.canHide == BoolInt.YES;
    }
    
    public BoolInt getCanHide() {
        return this.canHide;
    }
    
    public Boolean getCanLike() {
        return this.canLike;
    }
    
    public Story setCanLike(final Boolean canLike) {
        this.canLike = canLike;
        return this;
    }
    
    public boolean canReply() {
        return this.canReply == BoolInt.YES;
    }
    
    public BoolInt getCanReply() {
        return this.canReply;
    }
    
    public boolean canSee() {
        return this.canSee == BoolInt.YES;
    }
    
    public BoolInt getCanSee() {
        return this.canSee;
    }
    
    public boolean canShare() {
        return this.canShare == BoolInt.YES;
    }
    
    public BoolInt getCanShare() {
        return this.canShare;
    }
    
    public Boolean getCanUseInNarrative() {
        return this.canUseInNarrative;
    }
    
    public Story setCanUseInNarrative(final Boolean canUseInNarrative) {
        this.canUseInNarrative = canUseInNarrative;
        return this;
    }
    
    public ClickableStickers getClickableStickers() {
        return this.clickableStickers;
    }
    
    public Story setClickableStickers(final ClickableStickers clickableStickers) {
        this.clickableStickers = clickableStickers;
        return this;
    }
    
    public Integer getDate() {
        return this.date;
    }
    
    public Story setDate(final Integer date) {
        this.date = date;
        return this;
    }
    
    public Integer getExpiresAt() {
        return this.expiresAt;
    }
    
    public Story setExpiresAt(final Integer expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }
    
    public String getFirstNarrativeTitle() {
        return this.firstNarrativeTitle;
    }
    
    public Story setFirstNarrativeTitle(final String firstNarrativeTitle) {
        this.firstNarrativeTitle = firstNarrativeTitle;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public Story setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Boolean getIsDeleted() {
        return this.isDeleted;
    }
    
    public Story setIsDeleted(final Boolean isDeleted) {
        this.isDeleted = isDeleted;
        return this;
    }
    
    public Boolean getIsExpired() {
        return this.isExpired;
    }
    
    public Story setIsExpired(final Boolean isExpired) {
        this.isExpired = isExpired;
        return this;
    }
    
    public StoryLink getLink() {
        return this.link;
    }
    
    public Story setLink(final StoryLink link) {
        this.link = link;
        return this;
    }
    
    public Integer getNarrativesCount() {
        return this.narrativesCount;
    }
    
    public Story setNarrativesCount(final Integer narrativesCount) {
        this.narrativesCount = narrativesCount;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public Story setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public Story getParentStory() {
        return this.parentStory;
    }
    
    public Story setParentStory(final Story parentStory) {
        this.parentStory = parentStory;
        return this;
    }
    
    public String getParentStoryAccessKey() {
        return this.parentStoryAccessKey;
    }
    
    public Story setParentStoryAccessKey(final String parentStoryAccessKey) {
        this.parentStoryAccessKey = parentStoryAccessKey;
        return this;
    }
    
    public Integer getParentStoryId() {
        return this.parentStoryId;
    }
    
    public Story setParentStoryId(final Integer parentStoryId) {
        this.parentStoryId = parentStoryId;
        return this;
    }
    
    public Integer getParentStoryOwnerId() {
        return this.parentStoryOwnerId;
    }
    
    public Story setParentStoryOwnerId(final Integer parentStoryOwnerId) {
        this.parentStoryOwnerId = parentStoryOwnerId;
        return this;
    }
    
    public Photo getPhoto() {
        return this.photo;
    }
    
    public Story setPhoto(final Photo photo) {
        this.photo = photo;
        return this;
    }
    
    public Replies getReplies() {
        return this.replies;
    }
    
    public Story setReplies(final Replies replies) {
        this.replies = replies;
        return this;
    }
    
    public boolean isSeen() {
        return this.seen == BoolInt.YES;
    }
    
    public BoolInt getSeen() {
        return this.seen;
    }
    
    public StoryType getType() {
        return this.type;
    }
    
    public Story setType(final StoryType type) {
        this.type = type;
        return this;
    }
    
    public VideoFull getVideo() {
        return this.video;
    }
    
    public Story setVideo(final VideoFull video) {
        this.video = video;
        return this;
    }
    
    public Integer getViews() {
        return this.views;
    }
    
    public Story setViews(final Integer views) {
        this.views = views;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.canReply, this.canLike, this.link, this.narrativesCount, this.video, this.ownerId, this.type, this.canHide, this.seen, this.isDeleted, this.canUseInNarrative, this.canSee, this.canComment, this.id, this.views, this.parentStoryAccessKey, this.canAskAnonymous, this.clickableStickers, this.canShare, this.photo, this.parentStoryId, this.expiresAt, this.firstNarrativeTitle, this.canAsk, this.parentStory, this.replies, this.accessKey, this.parentStoryOwnerId, this.isExpired);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Story story = (Story)o;
        return Objects.equals(this.date, story.date) && Objects.equals(this.canAsk, story.canAsk) && Objects.equals(this.ownerId, story.ownerId) && Objects.equals(this.link, story.link) && Objects.equals(this.video, story.video) && Objects.equals(this.type, story.type) && Objects.equals(this.seen, story.seen) && Objects.equals(this.clickableStickers, story.clickableStickers) && Objects.equals(this.parentStoryId, story.parentStoryId) && Objects.equals(this.canAskAnonymous, story.canAskAnonymous) && Objects.equals(this.canComment, story.canComment) && Objects.equals(this.expiresAt, story.expiresAt) && Objects.equals(this.isDeleted, story.isDeleted) && Objects.equals(this.canLike, story.canLike) && Objects.equals(this.firstNarrativeTitle, story.firstNarrativeTitle) && Objects.equals(this.id, story.id) && Objects.equals(this.narrativesCount, story.narrativesCount) && Objects.equals(this.views, story.views) && Objects.equals(this.canHide, story.canHide) && Objects.equals(this.canShare, story.canShare) && Objects.equals(this.photo, story.photo) && Objects.equals(this.parentStoryAccessKey, story.parentStoryAccessKey) && Objects.equals(this.canSee, story.canSee) && Objects.equals(this.canUseInNarrative, story.canUseInNarrative) && Objects.equals(this.parentStory, story.parentStory) && Objects.equals(this.parentStoryOwnerId, story.parentStoryOwnerId) && Objects.equals(this.canReply, story.canReply) && Objects.equals(this.isExpired, story.isExpired) && Objects.equals(this.replies, story.replies) && Objects.equals(this.accessKey, story.accessKey);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Story{");
        sb.append("date=").append(this.date);
        sb.append(", canAsk=").append(this.canAsk);
        sb.append(", ownerId=").append(this.ownerId);
        sb.append(", link=").append(this.link);
        sb.append(", video=").append(this.video);
        sb.append(", type=").append(this.type);
        sb.append(", seen=").append(this.seen);
        sb.append(", clickableStickers=").append(this.clickableStickers);
        sb.append(", parentStoryId=").append(this.parentStoryId);
        sb.append(", canAskAnonymous=").append(this.canAskAnonymous);
        sb.append(", canComment=").append(this.canComment);
        sb.append(", expiresAt=").append(this.expiresAt);
        sb.append(", isDeleted=").append(this.isDeleted);
        sb.append(", canLike=").append(this.canLike);
        sb.append(", firstNarrativeTitle='").append(this.firstNarrativeTitle).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", narrativesCount=").append(this.narrativesCount);
        sb.append(", views=").append(this.views);
        sb.append(", canHide=").append(this.canHide);
        sb.append(", canShare=").append(this.canShare);
        sb.append(", photo=").append(this.photo);
        sb.append(", parentStoryAccessKey='").append(this.parentStoryAccessKey).append("'");
        sb.append(", canSee=").append(this.canSee);
        sb.append(", canUseInNarrative=").append(this.canUseInNarrative);
        sb.append(", parentStory=").append(this.parentStory);
        sb.append(", parentStoryOwnerId=").append(this.parentStoryOwnerId);
        sb.append(", canReply=").append(this.canReply);
        sb.append(", isExpired=").append(this.isExpired);
        sb.append(", replies=").append(this.replies);
        sb.append(", accessKey='").append(this.accessKey).append("'");
        sb.append('}');
        return sb.toString();
    }
}
