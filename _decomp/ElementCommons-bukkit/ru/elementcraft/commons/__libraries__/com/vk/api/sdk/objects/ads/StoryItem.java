// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class StoryItem implements Validable
{
    @SerializedName("canLike")
    private Boolean canlike;
    @SerializedName("can_ask")
    private Boolean canAsk;
    @SerializedName("can_ask_anonymous")
    private Boolean canAskAnonymous;
    @SerializedName("can_comment")
    private Boolean canComment;
    @SerializedName("can_manage")
    private Boolean canManage;
    @SerializedName("can_remove")
    private Boolean canRemove;
    @SerializedName("can_share")
    private Boolean canShare;
    @SerializedName("date")
    private String date;
    @SerializedName("first_frame")
    private String firstFrame;
    @SerializedName("id")
    private Integer id;
    @SerializedName("isAds")
    private Boolean isads;
    @SerializedName("isLiked")
    private Boolean isliked;
    @SerializedName("isPartOfNarrative")
    private Boolean ispartofnarrative;
    @SerializedName("isProfileQuestion")
    private Boolean isprofilequestion;
    @SerializedName("link")
    private StoryItemLink link;
    @SerializedName("owner_id")
    private Long ownerId;
    @SerializedName("photo_url")
    private String photoUrl;
    @SerializedName("preview_url")
    private String previewUrl;
    @SerializedName("raw_id")
    private String rawId;
    @SerializedName("small_preview")
    private String smallPreview;
    @SerializedName("stats")
    private StoryItemStats stats;
    @SerializedName("time")
    private Integer time;
    @SerializedName("track_code")
    private String trackCode;
    @SerializedName("type")
    private String type;
    @SerializedName("unread")
    private Boolean unread;
    @SerializedName("video_url")
    private String videoUrl;
    
    public Boolean getCanlike() {
        return this.canlike;
    }
    
    public StoryItem setCanlike(final Boolean canlike) {
        this.canlike = canlike;
        return this;
    }
    
    public Boolean getCanAsk() {
        return this.canAsk;
    }
    
    public StoryItem setCanAsk(final Boolean canAsk) {
        this.canAsk = canAsk;
        return this;
    }
    
    public Boolean getCanAskAnonymous() {
        return this.canAskAnonymous;
    }
    
    public StoryItem setCanAskAnonymous(final Boolean canAskAnonymous) {
        this.canAskAnonymous = canAskAnonymous;
        return this;
    }
    
    public Boolean getCanComment() {
        return this.canComment;
    }
    
    public StoryItem setCanComment(final Boolean canComment) {
        this.canComment = canComment;
        return this;
    }
    
    public Boolean getCanManage() {
        return this.canManage;
    }
    
    public StoryItem setCanManage(final Boolean canManage) {
        this.canManage = canManage;
        return this;
    }
    
    public Boolean getCanRemove() {
        return this.canRemove;
    }
    
    public StoryItem setCanRemove(final Boolean canRemove) {
        this.canRemove = canRemove;
        return this;
    }
    
    public Boolean getCanShare() {
        return this.canShare;
    }
    
    public StoryItem setCanShare(final Boolean canShare) {
        this.canShare = canShare;
        return this;
    }
    
    public String getDate() {
        return this.date;
    }
    
    public StoryItem setDate(final String date) {
        this.date = date;
        return this;
    }
    
    public String getFirstFrame() {
        return this.firstFrame;
    }
    
    public StoryItem setFirstFrame(final String firstFrame) {
        this.firstFrame = firstFrame;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public StoryItem setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Boolean getIsads() {
        return this.isads;
    }
    
    public StoryItem setIsads(final Boolean isads) {
        this.isads = isads;
        return this;
    }
    
    public Boolean getIsliked() {
        return this.isliked;
    }
    
    public StoryItem setIsliked(final Boolean isliked) {
        this.isliked = isliked;
        return this;
    }
    
    public Boolean getIspartofnarrative() {
        return this.ispartofnarrative;
    }
    
    public StoryItem setIspartofnarrative(final Boolean ispartofnarrative) {
        this.ispartofnarrative = ispartofnarrative;
        return this;
    }
    
    public Boolean getIsprofilequestion() {
        return this.isprofilequestion;
    }
    
    public StoryItem setIsprofilequestion(final Boolean isprofilequestion) {
        this.isprofilequestion = isprofilequestion;
        return this;
    }
    
    public StoryItemLink getLink() {
        return this.link;
    }
    
    public StoryItem setLink(final StoryItemLink link) {
        this.link = link;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public StoryItem setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public String getPhotoUrl() {
        return this.photoUrl;
    }
    
    public StoryItem setPhotoUrl(final String photoUrl) {
        this.photoUrl = photoUrl;
        return this;
    }
    
    public String getPreviewUrl() {
        return this.previewUrl;
    }
    
    public StoryItem setPreviewUrl(final String previewUrl) {
        this.previewUrl = previewUrl;
        return this;
    }
    
    public String getRawId() {
        return this.rawId;
    }
    
    public StoryItem setRawId(final String rawId) {
        this.rawId = rawId;
        return this;
    }
    
    public String getSmallPreview() {
        return this.smallPreview;
    }
    
    public StoryItem setSmallPreview(final String smallPreview) {
        this.smallPreview = smallPreview;
        return this;
    }
    
    public StoryItemStats getStats() {
        return this.stats;
    }
    
    public StoryItem setStats(final StoryItemStats stats) {
        this.stats = stats;
        return this;
    }
    
    public Integer getTime() {
        return this.time;
    }
    
    public StoryItem setTime(final Integer time) {
        this.time = time;
        return this;
    }
    
    public String getTrackCode() {
        return this.trackCode;
    }
    
    public StoryItem setTrackCode(final String trackCode) {
        this.trackCode = trackCode;
        return this;
    }
    
    public String getType() {
        return this.type;
    }
    
    public StoryItem setType(final String type) {
        this.type = type;
        return this;
    }
    
    public Boolean getUnread() {
        return this.unread;
    }
    
    public StoryItem setUnread(final Boolean unread) {
        this.unread = unread;
        return this;
    }
    
    public String getVideoUrl() {
        return this.videoUrl;
    }
    
    public StoryItem setVideoUrl(final String videoUrl) {
        this.videoUrl = videoUrl;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.previewUrl, this.unread, this.link, this.ownerId, this.type, this.isliked, this.photoUrl, this.canRemove, this.videoUrl, this.firstFrame, this.stats, this.rawId, this.canComment, this.id, this.trackCode, this.smallPreview, this.canAskAnonymous, this.canShare, this.canlike, this.ispartofnarrative, this.canAsk, this.canManage, this.isprofilequestion, this.isads, this.time);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StoryItem storyItem = (StoryItem)o;
        return Objects.equals(this.date, storyItem.date) && Objects.equals(this.canRemove, storyItem.canRemove) && Objects.equals(this.canAsk, storyItem.canAsk) && Objects.equals(this.rawId, storyItem.rawId) && Objects.equals(this.unread, storyItem.unread) && Objects.equals(this.canlike, storyItem.canlike) && Objects.equals(this.ownerId, storyItem.ownerId) && Objects.equals(this.link, storyItem.link) && Objects.equals(this.smallPreview, storyItem.smallPreview) && Objects.equals(this.type, storyItem.type) && Objects.equals(this.canAskAnonymous, storyItem.canAskAnonymous) && Objects.equals(this.canComment, storyItem.canComment) && Objects.equals(this.videoUrl, storyItem.videoUrl) && Objects.equals(this.stats, storyItem.stats) && Objects.equals(this.isads, storyItem.isads) && Objects.equals(this.id, storyItem.id) && Objects.equals(this.photoUrl, storyItem.photoUrl) && Objects.equals(this.ispartofnarrative, storyItem.ispartofnarrative) && Objects.equals(this.isprofilequestion, storyItem.isprofilequestion) && Objects.equals(this.canManage, storyItem.canManage) && Objects.equals(this.canShare, storyItem.canShare) && Objects.equals(this.isliked, storyItem.isliked) && Objects.equals(this.previewUrl, storyItem.previewUrl) && Objects.equals(this.trackCode, storyItem.trackCode) && Objects.equals(this.time, storyItem.time) && Objects.equals(this.firstFrame, storyItem.firstFrame);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("StoryItem{");
        sb.append("date='").append(this.date).append("'");
        sb.append(", canRemove=").append(this.canRemove);
        sb.append(", canAsk=").append(this.canAsk);
        sb.append(", rawId='").append(this.rawId).append("'");
        sb.append(", unread=").append(this.unread);
        sb.append(", canlike=").append(this.canlike);
        sb.append(", ownerId=").append(this.ownerId);
        sb.append(", link=").append(this.link);
        sb.append(", smallPreview='").append(this.smallPreview).append("'");
        sb.append(", type='").append(this.type).append("'");
        sb.append(", canAskAnonymous=").append(this.canAskAnonymous);
        sb.append(", canComment=").append(this.canComment);
        sb.append(", videoUrl='").append(this.videoUrl).append("'");
        sb.append(", stats=").append(this.stats);
        sb.append(", isads=").append(this.isads);
        sb.append(", id=").append(this.id);
        sb.append(", photoUrl='").append(this.photoUrl).append("'");
        sb.append(", ispartofnarrative=").append(this.ispartofnarrative);
        sb.append(", isprofilequestion=").append(this.isprofilequestion);
        sb.append(", canManage=").append(this.canManage);
        sb.append(", canShare=").append(this.canShare);
        sb.append(", isliked=").append(this.isliked);
        sb.append(", previewUrl='").append(this.previewUrl).append("'");
        sb.append(", trackCode='").append(this.trackCode).append("'");
        sb.append(", time=").append(this.time);
        sb.append(", firstFrame='").append(this.firstFrame).append("'");
        sb.append('}');
        return sb.toString();
    }
}
