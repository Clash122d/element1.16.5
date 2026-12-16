// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.RepostsInfo;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.PropertyExists;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Likes;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Video implements Validable
{
    @SerializedName("access_key")
    private String accessKey;
    @SerializedName("added")
    private BoolInt added;
    @SerializedName("adding_date")
    private Integer addingDate;
    @SerializedName("balance")
    private Integer balance;
    @SerializedName("can_add")
    private BoolInt canAdd;
    @SerializedName("can_add_to_faves")
    private BoolInt canAddToFaves;
    @SerializedName("can_attach_link")
    private BoolInt canAttachLink;
    @SerializedName("can_comment")
    private BoolInt canComment;
    @SerializedName("can_delete")
    private BoolInt canDelete;
    @SerializedName("can_edit")
    private BoolInt canEdit;
    @SerializedName("can_edit_privacy")
    private BoolInt canEditPrivacy;
    @SerializedName("can_like")
    private BoolInt canLike;
    @SerializedName("can_repost")
    private Integer canRepost;
    @SerializedName("can_subscribe")
    private BoolInt canSubscribe;
    @SerializedName("comments")
    private Integer comments;
    @SerializedName("content_restricted")
    private Integer contentRestricted;
    @SerializedName("content_restricted_message")
    private String contentRestrictedMessage;
    @SerializedName("converting")
    private BoolInt converting;
    @SerializedName("date")
    private Integer date;
    @SerializedName("description")
    private String description;
    @SerializedName("duration")
    private Integer duration;
    @SerializedName("first_frame")
    private List<VideoImage> firstFrame;
    @SerializedName("height")
    private Integer height;
    @SerializedName("id")
    private Integer id;
    @SerializedName("image")
    private List<VideoImage> image;
    @SerializedName("is_favorite")
    private Boolean isFavorite;
    @SerializedName("is_private")
    private BoolInt isPrivate;
    @SerializedName("is_subscribed")
    private BoolInt isSubscribed;
    @SerializedName("likes")
    private Likes likes;
    @SerializedName("live")
    private PropertyExists live;
    @SerializedName("live_notify")
    private BoolInt liveNotify;
    @SerializedName("live_start_time")
    private Integer liveStartTime;
    @SerializedName("local_views")
    private Integer localViews;
    @SerializedName("owner_id")
    private Long ownerId;
    @SerializedName("platform")
    private String platform;
    @SerializedName("player")
    private URI player;
    @SerializedName("processing")
    private PropertyExists processing;
    @SerializedName("repeat")
    private PropertyExists repeat;
    @SerializedName("reposts")
    private RepostsInfo reposts;
    @SerializedName("response_type")
    private VideoResponseType responseType;
    @SerializedName("spectators")
    private Integer spectators;
    @SerializedName("title")
    private String title;
    @SerializedName("track_code")
    private String trackCode;
    @SerializedName("type")
    private VideoType type;
    @SerializedName("upcoming")
    private PropertyExists upcoming;
    @SerializedName("user_id")
    private Long userId;
    @SerializedName("views")
    private Integer views;
    @SerializedName("width")
    private Integer width;
    
    public String getAccessKey() {
        return this.accessKey;
    }
    
    public Video setAccessKey(final String accessKey) {
        this.accessKey = accessKey;
        return this;
    }
    
    public boolean isAdded() {
        return this.added == BoolInt.YES;
    }
    
    public BoolInt getAdded() {
        return this.added;
    }
    
    public Integer getAddingDate() {
        return this.addingDate;
    }
    
    public Video setAddingDate(final Integer addingDate) {
        this.addingDate = addingDate;
        return this;
    }
    
    public Integer getBalance() {
        return this.balance;
    }
    
    public Video setBalance(final Integer balance) {
        this.balance = balance;
        return this;
    }
    
    public boolean canAdd() {
        return this.canAdd == BoolInt.YES;
    }
    
    public BoolInt getCanAdd() {
        return this.canAdd;
    }
    
    public boolean canAddToFaves() {
        return this.canAddToFaves == BoolInt.YES;
    }
    
    public BoolInt getCanAddToFaves() {
        return this.canAddToFaves;
    }
    
    public boolean canAttachLink() {
        return this.canAttachLink == BoolInt.YES;
    }
    
    public BoolInt getCanAttachLink() {
        return this.canAttachLink;
    }
    
    public boolean canComment() {
        return this.canComment == BoolInt.YES;
    }
    
    public BoolInt getCanComment() {
        return this.canComment;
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
    
    public boolean canEditPrivacy() {
        return this.canEditPrivacy == BoolInt.YES;
    }
    
    public BoolInt getCanEditPrivacy() {
        return this.canEditPrivacy;
    }
    
    public boolean canLike() {
        return this.canLike == BoolInt.YES;
    }
    
    public BoolInt getCanLike() {
        return this.canLike;
    }
    
    public Integer getCanRepost() {
        return this.canRepost;
    }
    
    public Video setCanRepost(final Integer canRepost) {
        this.canRepost = canRepost;
        return this;
    }
    
    public boolean canSubscribe() {
        return this.canSubscribe == BoolInt.YES;
    }
    
    public BoolInt getCanSubscribe() {
        return this.canSubscribe;
    }
    
    public Integer getComments() {
        return this.comments;
    }
    
    public Video setComments(final Integer comments) {
        this.comments = comments;
        return this;
    }
    
    public Integer getContentRestricted() {
        return this.contentRestricted;
    }
    
    public Video setContentRestricted(final Integer contentRestricted) {
        this.contentRestricted = contentRestricted;
        return this;
    }
    
    public String getContentRestrictedMessage() {
        return this.contentRestrictedMessage;
    }
    
    public Video setContentRestrictedMessage(final String contentRestrictedMessage) {
        this.contentRestrictedMessage = contentRestrictedMessage;
        return this;
    }
    
    public boolean isConverting() {
        return this.converting == BoolInt.YES;
    }
    
    public BoolInt getConverting() {
        return this.converting;
    }
    
    public Integer getDate() {
        return this.date;
    }
    
    public Video setDate(final Integer date) {
        this.date = date;
        return this;
    }
    
    public String getDescription() {
        return this.description;
    }
    
    public Video setDescription(final String description) {
        this.description = description;
        return this;
    }
    
    public Integer getDuration() {
        return this.duration;
    }
    
    public Video setDuration(final Integer duration) {
        this.duration = duration;
        return this;
    }
    
    public List<VideoImage> getFirstFrame() {
        return this.firstFrame;
    }
    
    public Video setFirstFrame(final List<VideoImage> firstFrame) {
        this.firstFrame = firstFrame;
        return this;
    }
    
    public Integer getHeight() {
        return this.height;
    }
    
    public Video setHeight(final Integer height) {
        this.height = height;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public Video setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public List<VideoImage> getImage() {
        return this.image;
    }
    
    public Video setImage(final List<VideoImage> image) {
        this.image = image;
        return this;
    }
    
    public Boolean getIsFavorite() {
        return this.isFavorite;
    }
    
    public Video setIsFavorite(final Boolean isFavorite) {
        this.isFavorite = isFavorite;
        return this;
    }
    
    public boolean isPrivate() {
        return this.isPrivate == BoolInt.YES;
    }
    
    public BoolInt getIsPrivate() {
        return this.isPrivate;
    }
    
    public boolean isSubscribed() {
        return this.isSubscribed == BoolInt.YES;
    }
    
    public BoolInt getIsSubscribed() {
        return this.isSubscribed;
    }
    
    public Likes getLikes() {
        return this.likes;
    }
    
    public Video setLikes(final Likes likes) {
        this.likes = likes;
        return this;
    }
    
    public boolean isLive() {
        return this.live == PropertyExists.PROPERTY_EXISTS;
    }
    
    public boolean isLiveNotify() {
        return this.liveNotify == BoolInt.YES;
    }
    
    public BoolInt getLiveNotify() {
        return this.liveNotify;
    }
    
    public Integer getLiveStartTime() {
        return this.liveStartTime;
    }
    
    public Video setLiveStartTime(final Integer liveStartTime) {
        this.liveStartTime = liveStartTime;
        return this;
    }
    
    public Integer getLocalViews() {
        return this.localViews;
    }
    
    public Video setLocalViews(final Integer localViews) {
        this.localViews = localViews;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public Video setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public String getPlatform() {
        return this.platform;
    }
    
    public Video setPlatform(final String platform) {
        this.platform = platform;
        return this;
    }
    
    public URI getPlayer() {
        return this.player;
    }
    
    public Video setPlayer(final URI player) {
        this.player = player;
        return this;
    }
    
    public boolean isProcessing() {
        return this.processing == PropertyExists.PROPERTY_EXISTS;
    }
    
    public boolean isRepeat() {
        return this.repeat == PropertyExists.PROPERTY_EXISTS;
    }
    
    public RepostsInfo getReposts() {
        return this.reposts;
    }
    
    public Video setReposts(final RepostsInfo reposts) {
        this.reposts = reposts;
        return this;
    }
    
    public VideoResponseType getResponseType() {
        return this.responseType;
    }
    
    public Video setResponseType(final VideoResponseType responseType) {
        this.responseType = responseType;
        return this;
    }
    
    public Integer getSpectators() {
        return this.spectators;
    }
    
    public Video setSpectators(final Integer spectators) {
        this.spectators = spectators;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public Video setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    public String getTrackCode() {
        return this.trackCode;
    }
    
    public Video setTrackCode(final String trackCode) {
        this.trackCode = trackCode;
        return this;
    }
    
    public VideoType getType() {
        return this.type;
    }
    
    public Video setType(final VideoType type) {
        this.type = type;
        return this;
    }
    
    public boolean isUpcoming() {
        return this.upcoming == PropertyExists.PROPERTY_EXISTS;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public Video setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    public Integer getViews() {
        return this.views;
    }
    
    public Video setViews(final Integer views) {
        this.views = views;
        return this;
    }
    
    public Integer getWidth() {
        return this.width;
    }
    
    public Video setWidth(final Integer width) {
        this.width = width;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.added, this.converting, this.canLike, this.canEdit, this.canAdd, this.canAddToFaves, this.description, this.canEditPrivacy, this.isPrivate, this.ownerId, this.liveNotify, this.title, this.type, this.liveStartTime, this.platform, this.duration, this.canSubscribe, this.responseType, this.isSubscribed, this.balance, this.firstFrame, this.repeat, this.canDelete, this.canComment, this.id, this.addingDate, this.live, this.views, this.height, this.likes, this.player, this.trackCode, this.image, this.comments, this.contentRestrictedMessage, this.canRepost, this.contentRestricted, this.spectators, this.userId, this.localViews, this.canAttachLink, this.accessKey, this.width, this.processing, this.reposts, this.upcoming, this.isFavorite);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Video video = (Video)o;
        return Objects.equals(this.date, video.date) && Objects.equals(this.isPrivate, video.isPrivate) && Objects.equals(this.isFavorite, video.isFavorite) && Objects.equals(this.addingDate, video.addingDate) && Objects.equals(this.canAddToFaves, video.canAddToFaves) && Objects.equals(this.added, video.added) && Objects.equals(this.converting, video.converting) && Objects.equals(this.ownerId, video.ownerId) && Objects.equals(this.liveNotify, video.liveNotify) && Objects.equals(this.contentRestrictedMessage, video.contentRestrictedMessage) && Objects.equals(this.description, video.description) && Objects.equals(this.responseType, video.responseType) && Objects.equals(this.canAttachLink, video.canAttachLink) && Objects.equals(this.title, video.title) && Objects.equals(this.type, video.type) && Objects.equals(this.platform, video.platform) && Objects.equals(this.duration, video.duration) && Objects.equals(this.canComment, video.canComment) && Objects.equals(this.localViews, video.localViews) && Objects.equals(this.balance, video.balance) && Objects.equals(this.canLike, video.canLike) && Objects.equals(this.canDelete, video.canDelete) && Objects.equals(this.repeat, video.repeat) && Objects.equals(this.id, video.id) && Objects.equals(this.live, video.live) && Objects.equals(this.views, video.views) && Objects.equals(this.height, video.height) && Objects.equals(this.likes, video.likes) && Objects.equals(this.player, video.player) && Objects.equals(this.liveStartTime, video.liveStartTime) && Objects.equals(this.image, video.image) && Objects.equals(this.comments, video.comments) && Objects.equals(this.contentRestricted, video.contentRestricted) && Objects.equals(this.canEdit, video.canEdit) && Objects.equals(this.spectators, video.spectators) && Objects.equals(this.canSubscribe, video.canSubscribe) && Objects.equals(this.canRepost, video.canRepost) && Objects.equals(this.canEditPrivacy, video.canEditPrivacy) && Objects.equals(this.userId, video.userId) && Objects.equals(this.accessKey, video.accessKey) && Objects.equals(this.width, video.width) && Objects.equals(this.processing, video.processing) && Objects.equals(this.isSubscribed, video.isSubscribed) && Objects.equals(this.trackCode, video.trackCode) && Objects.equals(this.canAdd, video.canAdd) && Objects.equals(this.reposts, video.reposts) && Objects.equals(this.upcoming, video.upcoming) && Objects.equals(this.firstFrame, video.firstFrame);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Video{");
        sb.append("date=").append(this.date);
        sb.append(", isPrivate=").append(this.isPrivate);
        sb.append(", isFavorite=").append(this.isFavorite);
        sb.append(", addingDate=").append(this.addingDate);
        sb.append(", canAddToFaves=").append(this.canAddToFaves);
        sb.append(", added=").append(this.added);
        sb.append(", converting=").append(this.converting);
        sb.append(", ownerId=").append(this.ownerId);
        sb.append(", liveNotify=").append(this.liveNotify);
        sb.append(", contentRestrictedMessage='").append(this.contentRestrictedMessage).append("'");
        sb.append(", description='").append(this.description).append("'");
        sb.append(", responseType='").append(this.responseType).append("'");
        sb.append(", canAttachLink=").append(this.canAttachLink);
        sb.append(", title='").append(this.title).append("'");
        sb.append(", type='").append(this.type).append("'");
        sb.append(", platform='").append(this.platform).append("'");
        sb.append(", duration=").append(this.duration);
        sb.append(", canComment=").append(this.canComment);
        sb.append(", localViews=").append(this.localViews);
        sb.append(", balance=").append(this.balance);
        sb.append(", canLike=").append(this.canLike);
        sb.append(", canDelete=").append(this.canDelete);
        sb.append(", repeat=").append(this.repeat);
        sb.append(", id=").append(this.id);
        sb.append(", live=").append(this.live);
        sb.append(", views=").append(this.views);
        sb.append(", height=").append(this.height);
        sb.append(", likes=").append(this.likes);
        sb.append(", player=").append(this.player);
        sb.append(", liveStartTime=").append(this.liveStartTime);
        sb.append(", image=").append(this.image);
        sb.append(", comments=").append(this.comments);
        sb.append(", contentRestricted=").append(this.contentRestricted);
        sb.append(", canEdit=").append(this.canEdit);
        sb.append(", spectators=").append(this.spectators);
        sb.append(", canSubscribe=").append(this.canSubscribe);
        sb.append(", canRepost=").append(this.canRepost);
        sb.append(", canEditPrivacy=").append(this.canEditPrivacy);
        sb.append(", userId=").append(this.userId);
        sb.append(", accessKey='").append(this.accessKey).append("'");
        sb.append(", width=").append(this.width);
        sb.append(", processing=").append(this.processing);
        sb.append(", isSubscribed=").append(this.isSubscribed);
        sb.append(", trackCode='").append(this.trackCode).append("'");
        sb.append(", canAdd=").append(this.canAdd);
        sb.append(", reposts=").append(this.reposts);
        sb.append(", upcoming=").append(this.upcoming);
        sb.append(", firstFrame=").append(this.firstFrame);
        sb.append('}');
        return sb.toString();
    }
}
