// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.RepostsInfo;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.LikesInfo;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import java.net.URI;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Wallpost implements Validable
{
    @SerializedName("access_key")
    private String accessKey;
    @SerializedName("attachments")
    private List<WallpostAttachment> attachments;
    @SerializedName("copyright")
    private PostCopyright copyright;
    @SerializedName("date")
    private Integer date;
    @SerializedName("deleted_details")
    private String deletedDetails;
    @SerializedName("deleted_reason")
    private String deletedReason;
    @SerializedName("donut_miniapp_url")
    private URI donutMiniappUrl;
    @SerializedName("edited")
    private Integer edited;
    @SerializedName("from_id")
    private Long fromId;
    @SerializedName("geo")
    private Geo geo;
    @SerializedName("id")
    private Integer id;
    @SerializedName("inner_type")
    @Required
    private WallpostInnerType innerType;
    @SerializedName("is_archived")
    private Boolean isArchived;
    @SerializedName("is_deleted")
    private Boolean isDeleted;
    @SerializedName("is_favorite")
    private Boolean isFavorite;
    @SerializedName("likes")
    private LikesInfo likes;
    @SerializedName("owner_id")
    private Long ownerId;
    @SerializedName("parents_stack")
    private List<Integer> parentsStack;
    @SerializedName("post_id")
    private Integer postId;
    @SerializedName("post_source")
    private PostSource postSource;
    @SerializedName("post_type")
    private PostType postType;
    @SerializedName("reposts")
    private RepostsInfo reposts;
    @SerializedName("signer_id")
    private Long signerId;
    @SerializedName("text")
    private String text;
    @SerializedName("views")
    private Views views;
    
    public String getAccessKey() {
        return this.accessKey;
    }
    
    public Wallpost setAccessKey(final String accessKey) {
        this.accessKey = accessKey;
        return this;
    }
    
    public List<WallpostAttachment> getAttachments() {
        return this.attachments;
    }
    
    public Wallpost setAttachments(final List<WallpostAttachment> attachments) {
        this.attachments = attachments;
        return this;
    }
    
    public PostCopyright getCopyright() {
        return this.copyright;
    }
    
    public Wallpost setCopyright(final PostCopyright copyright) {
        this.copyright = copyright;
        return this;
    }
    
    public Integer getDate() {
        return this.date;
    }
    
    public Wallpost setDate(final Integer date) {
        this.date = date;
        return this;
    }
    
    public String getDeletedDetails() {
        return this.deletedDetails;
    }
    
    public Wallpost setDeletedDetails(final String deletedDetails) {
        this.deletedDetails = deletedDetails;
        return this;
    }
    
    public String getDeletedReason() {
        return this.deletedReason;
    }
    
    public Wallpost setDeletedReason(final String deletedReason) {
        this.deletedReason = deletedReason;
        return this;
    }
    
    public URI getDonutMiniappUrl() {
        return this.donutMiniappUrl;
    }
    
    public Wallpost setDonutMiniappUrl(final URI donutMiniappUrl) {
        this.donutMiniappUrl = donutMiniappUrl;
        return this;
    }
    
    public Integer getEdited() {
        return this.edited;
    }
    
    public Wallpost setEdited(final Integer edited) {
        this.edited = edited;
        return this;
    }
    
    public Long getFromId() {
        return this.fromId;
    }
    
    public Wallpost setFromId(final Long fromId) {
        this.fromId = fromId;
        return this;
    }
    
    public Geo getGeo() {
        return this.geo;
    }
    
    public Wallpost setGeo(final Geo geo) {
        this.geo = geo;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public Wallpost setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public WallpostInnerType getInnerType() {
        return this.innerType;
    }
    
    public Wallpost setInnerType(final WallpostInnerType innerType) {
        this.innerType = innerType;
        return this;
    }
    
    public Boolean getIsArchived() {
        return this.isArchived;
    }
    
    public Wallpost setIsArchived(final Boolean isArchived) {
        this.isArchived = isArchived;
        return this;
    }
    
    public Boolean getIsDeleted() {
        return this.isDeleted;
    }
    
    public Wallpost setIsDeleted(final Boolean isDeleted) {
        this.isDeleted = isDeleted;
        return this;
    }
    
    public Boolean getIsFavorite() {
        return this.isFavorite;
    }
    
    public Wallpost setIsFavorite(final Boolean isFavorite) {
        this.isFavorite = isFavorite;
        return this;
    }
    
    public LikesInfo getLikes() {
        return this.likes;
    }
    
    public Wallpost setLikes(final LikesInfo likes) {
        this.likes = likes;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public Wallpost setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public List<Integer> getParentsStack() {
        return this.parentsStack;
    }
    
    public Wallpost setParentsStack(final List<Integer> parentsStack) {
        this.parentsStack = parentsStack;
        return this;
    }
    
    public Integer getPostId() {
        return this.postId;
    }
    
    public Wallpost setPostId(final Integer postId) {
        this.postId = postId;
        return this;
    }
    
    public PostSource getPostSource() {
        return this.postSource;
    }
    
    public Wallpost setPostSource(final PostSource postSource) {
        this.postSource = postSource;
        return this;
    }
    
    public PostType getPostType() {
        return this.postType;
    }
    
    public Wallpost setPostType(final PostType postType) {
        this.postType = postType;
        return this;
    }
    
    public RepostsInfo getReposts() {
        return this.reposts;
    }
    
    public Wallpost setReposts(final RepostsInfo reposts) {
        this.reposts = reposts;
        return this;
    }
    
    public Long getSignerId() {
        return this.signerId;
    }
    
    public Wallpost setSignerId(final Long signerId) {
        this.signerId = signerId;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public Wallpost setText(final String text) {
        this.text = text;
        return this;
    }
    
    public Views getViews() {
        return this.views;
    }
    
    public Wallpost setViews(final Views views) {
        this.views = views;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.copyright, this.attachments, this.isArchived, this.ownerId, this.geo, this.deletedReason, this.parentsStack, this.isDeleted, this.id, this.text, this.donutMiniappUrl, this.views, this.likes, this.postType, this.edited, this.deletedDetails, this.postSource, this.postId, this.fromId, this.signerId, this.accessKey, this.innerType, this.reposts, this.isFavorite);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Wallpost wallpost = (Wallpost)o;
        return Objects.equals(this.date, wallpost.date) && Objects.equals(this.copyright, wallpost.copyright) && Objects.equals(this.donutMiniappUrl, wallpost.donutMiniappUrl) && Objects.equals(this.attachments, wallpost.attachments) && Objects.equals(this.fromId, wallpost.fromId) && Objects.equals(this.isFavorite, wallpost.isFavorite) && Objects.equals(this.ownerId, wallpost.ownerId) && Objects.equals(this.deletedDetails, wallpost.deletedDetails) && Objects.equals(this.geo, wallpost.geo) && Objects.equals(this.isDeleted, wallpost.isDeleted) && Objects.equals(this.innerType, wallpost.innerType) && Objects.equals(this.deletedReason, wallpost.deletedReason) && Objects.equals(this.postType, wallpost.postType) && Objects.equals(this.id, wallpost.id) && Objects.equals(this.text, wallpost.text) && Objects.equals(this.views, wallpost.views) && Objects.equals(this.likes, wallpost.likes) && Objects.equals(this.signerId, wallpost.signerId) && Objects.equals(this.edited, wallpost.edited) && Objects.equals(this.parentsStack, wallpost.parentsStack) && Objects.equals(this.isArchived, wallpost.isArchived) && Objects.equals(this.postId, wallpost.postId) && Objects.equals(this.postSource, wallpost.postSource) && Objects.equals(this.accessKey, wallpost.accessKey) && Objects.equals(this.reposts, wallpost.reposts);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Wallpost{");
        sb.append("date=").append(this.date);
        sb.append(", copyright=").append(this.copyright);
        sb.append(", donutMiniappUrl=").append(this.donutMiniappUrl);
        sb.append(", attachments=").append(this.attachments);
        sb.append(", fromId=").append(this.fromId);
        sb.append(", isFavorite=").append(this.isFavorite);
        sb.append(", ownerId=").append(this.ownerId);
        sb.append(", deletedDetails='").append(this.deletedDetails).append("'");
        sb.append(", geo=").append(this.geo);
        sb.append(", isDeleted=").append(this.isDeleted);
        sb.append(", innerType='").append(this.innerType).append("'");
        sb.append(", deletedReason='").append(this.deletedReason).append("'");
        sb.append(", postType=").append(this.postType);
        sb.append(", id=").append(this.id);
        sb.append(", text='").append(this.text).append("'");
        sb.append(", views=").append(this.views);
        sb.append(", likes=").append(this.likes);
        sb.append(", signerId=").append(this.signerId);
        sb.append(", edited=").append(this.edited);
        sb.append(", parentsStack=").append(this.parentsStack);
        sb.append(", isArchived=").append(this.isArchived);
        sb.append(", postId=").append(this.postId);
        sb.append(", postSource=").append(this.postSource);
        sb.append(", accessKey='").append(this.accessKey).append("'");
        sb.append(", reposts=").append(this.reposts);
        sb.append('}');
        return sb.toString();
    }
}
