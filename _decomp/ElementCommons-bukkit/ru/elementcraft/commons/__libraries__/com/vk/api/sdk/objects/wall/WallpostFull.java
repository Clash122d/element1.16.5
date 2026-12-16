// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed.ItemWallpostFeedback;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.CommentsInfo;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class WallpostFull extends Wallpost implements Validable
{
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
    @SerializedName("created_by")
    private Long createdBy;
    @SerializedName("donut")
    private WallpostDonut donut;
    @SerializedName("feedback")
    private ItemWallpostFeedback feedback;
    @SerializedName("hash")
    private String hash;
    @SerializedName("is_pinned")
    private BoolInt isPinned;
    @SerializedName("marked_as_ads")
    private BoolInt markedAsAds;
    @SerializedName("short_text_rate")
    private Number shortTextRate;
    @SerializedName("to_id")
    private Long toId;
    @SerializedName("topic_id")
    private WallpostFullTopicId topicId;
    @SerializedName("type")
    private PostType type;
    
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
    
    public WallpostFull setCarouselOffset(final Integer carouselOffset) {
        this.carouselOffset = carouselOffset;
        return this;
    }
    
    public CommentsInfo getComments() {
        return this.comments;
    }
    
    public WallpostFull setComments(final CommentsInfo comments) {
        this.comments = comments;
        return this;
    }
    
    public List<WallpostFull> getCopyHistory() {
        return this.copyHistory;
    }
    
    public WallpostFull setCopyHistory(final List<WallpostFull> copyHistory) {
        this.copyHistory = copyHistory;
        return this;
    }
    
    public Long getCreatedBy() {
        return this.createdBy;
    }
    
    public WallpostFull setCreatedBy(final Long createdBy) {
        this.createdBy = createdBy;
        return this;
    }
    
    public WallpostDonut getDonut() {
        return this.donut;
    }
    
    public WallpostFull setDonut(final WallpostDonut donut) {
        this.donut = donut;
        return this;
    }
    
    public ItemWallpostFeedback getFeedback() {
        return this.feedback;
    }
    
    public WallpostFull setFeedback(final ItemWallpostFeedback feedback) {
        this.feedback = feedback;
        return this;
    }
    
    public String getHash() {
        return this.hash;
    }
    
    public WallpostFull setHash(final String hash) {
        this.hash = hash;
        return this;
    }
    
    public boolean isPinned() {
        return this.isPinned == BoolInt.YES;
    }
    
    public BoolInt getIsPinned() {
        return this.isPinned;
    }
    
    public boolean isMarkedAsAds() {
        return this.markedAsAds == BoolInt.YES;
    }
    
    public BoolInt getMarkedAsAds() {
        return this.markedAsAds;
    }
    
    public Number getShortTextRate() {
        return this.shortTextRate;
    }
    
    public WallpostFull setShortTextRate(final Number shortTextRate) {
        this.shortTextRate = shortTextRate;
        return this;
    }
    
    public Long getToId() {
        return this.toId;
    }
    
    public WallpostFull setToId(final Long toId) {
        this.toId = toId;
        return this;
    }
    
    public WallpostFullTopicId getTopicId() {
        return this.topicId;
    }
    
    public WallpostFull setTopicId(final WallpostFullTopicId topicId) {
        this.topicId = topicId;
        return this;
    }
    
    public PostType getType() {
        return this.type;
    }
    
    public WallpostFull setType(final PostType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.toId, this.carouselOffset, this.comments, this.isPinned, this.canEdit, this.shortTextRate, this.type, this.feedback, this.topicId, this.createdBy, this.donut, this.canDelete, this.canPin, this.markedAsAds, this.hash, this.copyHistory);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final WallpostFull wallpostFull = (WallpostFull)o;
        return Objects.equals(this.comments, wallpostFull.comments) && Objects.equals(this.canEdit, wallpostFull.canEdit) && Objects.equals(this.toId, wallpostFull.toId) && Objects.equals(this.type, wallpostFull.type) && Objects.equals(this.createdBy, wallpostFull.createdBy) && Objects.equals(this.canPin, wallpostFull.canPin) && Objects.equals(this.copyHistory, wallpostFull.copyHistory) && Objects.equals(this.isPinned, wallpostFull.isPinned) && Objects.equals(this.feedback, wallpostFull.feedback) && Objects.equals(this.shortTextRate, wallpostFull.shortTextRate) && Objects.equals(this.canDelete, wallpostFull.canDelete) && Objects.equals(this.donut, wallpostFull.donut) && Objects.equals(this.markedAsAds, wallpostFull.markedAsAds) && Objects.equals(this.topicId, wallpostFull.topicId) && Objects.equals(this.carouselOffset, wallpostFull.carouselOffset) && Objects.equals(this.hash, wallpostFull.hash);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("WallpostFull{");
        sb.append("comments=").append(this.comments);
        sb.append(", canEdit=").append(this.canEdit);
        sb.append(", toId=").append(this.toId);
        sb.append(", type=").append(this.type);
        sb.append(", createdBy=").append(this.createdBy);
        sb.append(", canPin=").append(this.canPin);
        sb.append(", copyHistory=").append(this.copyHistory);
        sb.append(", isPinned=").append(this.isPinned);
        sb.append(", feedback=").append(this.feedback);
        sb.append(", shortTextRate=").append(this.shortTextRate);
        sb.append(", canDelete=").append(this.canDelete);
        sb.append(", donut=").append(this.donut);
        sb.append(", markedAsAds=").append(this.markedAsAds);
        sb.append(", topicId=").append(this.topicId);
        sb.append(", carouselOffset=").append(this.carouselOffset);
        sb.append(", hash='").append(this.hash).append("'");
        sb.append('}');
        return sb.toString();
    }
}
