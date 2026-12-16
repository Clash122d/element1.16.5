// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.PostCopyright;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.WallpostAttachment;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Post implements Validable
{
    @SerializedName("ads_easy_promote")
    private PostEasyPromote adsEasyPromote;
    @SerializedName("attachments")
    private List<WallpostAttachment> attachments;
    @SerializedName("can_delete")
    private Integer canDelete;
    @SerializedName("can_edit")
    private Integer canEdit;
    @SerializedName("can_pin")
    private Integer canPin;
    @SerializedName("carousel_offset")
    private Integer carouselOffset;
    @SerializedName("comments")
    private PostComments comments;
    @SerializedName("copyright")
    private PostCopyright copyright;
    @SerializedName("created_by")
    private Integer createdBy;
    @SerializedName("date")
    private Integer date;
    @SerializedName("donut")
    private PostDonut donut;
    @SerializedName("edited")
    private Integer edited;
    @SerializedName("from_id")
    private Integer fromId;
    @SerializedName("hash")
    private String hash;
    @SerializedName("id")
    private Integer id;
    @SerializedName("is_favorite")
    private Boolean isFavorite;
    @SerializedName("is_pinned")
    private Integer isPinned;
    @SerializedName("is_promoted_post_stealth")
    private Boolean isPromotedPostStealth;
    @SerializedName("likes")
    private PostLikes likes;
    @SerializedName("marked_as_ads")
    private Integer markedAsAds;
    @SerializedName("owner")
    private PostOwner owner;
    @SerializedName("owner_id")
    private Long ownerId;
    @SerializedName("post_type")
    private String postType;
    @SerializedName("reposts")
    private PostReposts reposts;
    @SerializedName("short_text_rate")
    private Number shortTextRate;
    @SerializedName("text")
    private String text;
    @SerializedName("type")
    private String type;
    @SerializedName("views")
    private PostViews views;
    
    public PostEasyPromote getAdsEasyPromote() {
        return this.adsEasyPromote;
    }
    
    public Post setAdsEasyPromote(final PostEasyPromote adsEasyPromote) {
        this.adsEasyPromote = adsEasyPromote;
        return this;
    }
    
    public List<WallpostAttachment> getAttachments() {
        return this.attachments;
    }
    
    public Post setAttachments(final List<WallpostAttachment> attachments) {
        this.attachments = attachments;
        return this;
    }
    
    public Integer getCanDelete() {
        return this.canDelete;
    }
    
    public Post setCanDelete(final Integer canDelete) {
        this.canDelete = canDelete;
        return this;
    }
    
    public Integer getCanEdit() {
        return this.canEdit;
    }
    
    public Post setCanEdit(final Integer canEdit) {
        this.canEdit = canEdit;
        return this;
    }
    
    public Integer getCanPin() {
        return this.canPin;
    }
    
    public Post setCanPin(final Integer canPin) {
        this.canPin = canPin;
        return this;
    }
    
    public Integer getCarouselOffset() {
        return this.carouselOffset;
    }
    
    public Post setCarouselOffset(final Integer carouselOffset) {
        this.carouselOffset = carouselOffset;
        return this;
    }
    
    public PostComments getComments() {
        return this.comments;
    }
    
    public Post setComments(final PostComments comments) {
        this.comments = comments;
        return this;
    }
    
    public PostCopyright getCopyright() {
        return this.copyright;
    }
    
    public Post setCopyright(final PostCopyright copyright) {
        this.copyright = copyright;
        return this;
    }
    
    public Integer getCreatedBy() {
        return this.createdBy;
    }
    
    public Post setCreatedBy(final Integer createdBy) {
        this.createdBy = createdBy;
        return this;
    }
    
    public Integer getDate() {
        return this.date;
    }
    
    public Post setDate(final Integer date) {
        this.date = date;
        return this;
    }
    
    public PostDonut getDonut() {
        return this.donut;
    }
    
    public Post setDonut(final PostDonut donut) {
        this.donut = donut;
        return this;
    }
    
    public Integer getEdited() {
        return this.edited;
    }
    
    public Post setEdited(final Integer edited) {
        this.edited = edited;
        return this;
    }
    
    public Integer getFromId() {
        return this.fromId;
    }
    
    public Post setFromId(final Integer fromId) {
        this.fromId = fromId;
        return this;
    }
    
    public String getHash() {
        return this.hash;
    }
    
    public Post setHash(final String hash) {
        this.hash = hash;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public Post setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Boolean getIsFavorite() {
        return this.isFavorite;
    }
    
    public Post setIsFavorite(final Boolean isFavorite) {
        this.isFavorite = isFavorite;
        return this;
    }
    
    public Integer getIsPinned() {
        return this.isPinned;
    }
    
    public Post setIsPinned(final Integer isPinned) {
        this.isPinned = isPinned;
        return this;
    }
    
    public Boolean getIsPromotedPostStealth() {
        return this.isPromotedPostStealth;
    }
    
    public Post setIsPromotedPostStealth(final Boolean isPromotedPostStealth) {
        this.isPromotedPostStealth = isPromotedPostStealth;
        return this;
    }
    
    public PostLikes getLikes() {
        return this.likes;
    }
    
    public Post setLikes(final PostLikes likes) {
        this.likes = likes;
        return this;
    }
    
    public Integer getMarkedAsAds() {
        return this.markedAsAds;
    }
    
    public Post setMarkedAsAds(final Integer markedAsAds) {
        this.markedAsAds = markedAsAds;
        return this;
    }
    
    public PostOwner getOwner() {
        return this.owner;
    }
    
    public Post setOwner(final PostOwner owner) {
        this.owner = owner;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public Post setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public String getPostType() {
        return this.postType;
    }
    
    public Post setPostType(final String postType) {
        this.postType = postType;
        return this;
    }
    
    public PostReposts getReposts() {
        return this.reposts;
    }
    
    public Post setReposts(final PostReposts reposts) {
        this.reposts = reposts;
        return this;
    }
    
    public Number getShortTextRate() {
        return this.shortTextRate;
    }
    
    public Post setShortTextRate(final Number shortTextRate) {
        this.shortTextRate = shortTextRate;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public Post setText(final String text) {
        this.text = text;
        return this;
    }
    
    public String getType() {
        return this.type;
    }
    
    public Post setType(final String type) {
        this.type = type;
        return this;
    }
    
    public PostViews getViews() {
        return this.views;
    }
    
    public Post setViews(final PostViews views) {
        this.views = views;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.carouselOffset, this.copyright, this.attachments, this.canEdit, this.ownerId, this.type, this.donut, this.canDelete, this.id, this.text, this.markedAsAds, this.canPin, this.views, this.likes, this.owner, this.comments, this.isPinned, this.postType, this.edited, this.shortTextRate, this.fromId, this.createdBy, this.adsEasyPromote, this.isPromotedPostStealth, this.hash, this.reposts, this.isFavorite);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Post post = (Post)o;
        return Objects.equals(this.date, post.date) && Objects.equals(this.copyright, post.copyright) && Objects.equals(this.adsEasyPromote, post.adsEasyPromote) && Objects.equals(this.attachments, post.attachments) && Objects.equals(this.fromId, post.fromId) && Objects.equals(this.isFavorite, post.isFavorite) && Objects.equals(this.ownerId, post.ownerId) && Objects.equals(this.type, post.type) && Objects.equals(this.isPinned, post.isPinned) && Objects.equals(this.canDelete, post.canDelete) && Objects.equals(this.donut, post.donut) && Objects.equals(this.markedAsAds, post.markedAsAds) && Objects.equals(this.postType, post.postType) && Objects.equals(this.id, post.id) && Objects.equals(this.text, post.text) && Objects.equals(this.views, post.views) && Objects.equals(this.likes, post.likes) && Objects.equals(this.owner, post.owner) && Objects.equals(this.comments, post.comments) && Objects.equals(this.edited, post.edited) && Objects.equals(this.canEdit, post.canEdit) && Objects.equals(this.isPromotedPostStealth, post.isPromotedPostStealth) && Objects.equals(this.createdBy, post.createdBy) && Objects.equals(this.canPin, post.canPin) && Objects.equals(this.shortTextRate, post.shortTextRate) && Objects.equals(this.carouselOffset, post.carouselOffset) && Objects.equals(this.hash, post.hash) && Objects.equals(this.reposts, post.reposts);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Post{");
        sb.append("date=").append(this.date);
        sb.append(", copyright=").append(this.copyright);
        sb.append(", adsEasyPromote=").append(this.adsEasyPromote);
        sb.append(", attachments=").append(this.attachments);
        sb.append(", fromId=").append(this.fromId);
        sb.append(", isFavorite=").append(this.isFavorite);
        sb.append(", ownerId=").append(this.ownerId);
        sb.append(", type='").append(this.type).append("'");
        sb.append(", isPinned=").append(this.isPinned);
        sb.append(", canDelete=").append(this.canDelete);
        sb.append(", donut=").append(this.donut);
        sb.append(", markedAsAds=").append(this.markedAsAds);
        sb.append(", postType='").append(this.postType).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", text='").append(this.text).append("'");
        sb.append(", views=").append(this.views);
        sb.append(", likes=").append(this.likes);
        sb.append(", owner=").append(this.owner);
        sb.append(", comments=").append(this.comments);
        sb.append(", edited=").append(this.edited);
        sb.append(", canEdit=").append(this.canEdit);
        sb.append(", isPromotedPostStealth=").append(this.isPromotedPostStealth);
        sb.append(", createdBy=").append(this.createdBy);
        sb.append(", canPin=").append(this.canPin);
        sb.append(", shortTextRate=").append(this.shortTextRate);
        sb.append(", carouselOffset=").append(this.carouselOffset);
        sb.append(", hash='").append(this.hash).append("'");
        sb.append(", reposts=").append(this.reposts);
        sb.append('}');
        return sb.toString();
    }
}
