// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.Price;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Likes;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.MarketCategory;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.MarketItemAvailability;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class CommentsItemTypeMarket extends CommentsItemBase implements CommentsItem, Validable
{
    @SerializedName("access_key")
    private String accessKey;
    @SerializedName("availability")
    @Required
    private MarketItemAvailability availability;
    @SerializedName("button_title")
    private String buttonTitle;
    @SerializedName("category")
    @Required
    private MarketCategory category;
    @SerializedName("category_v2")
    private MarketCategory categoryV2;
    @SerializedName("comments")
    private CommentsBase comments;
    @SerializedName("description")
    @Required
    private String description;
    @SerializedName("external_id")
    private String externalId;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("is_adult")
    private Boolean isAdult;
    @SerializedName("is_favorite")
    private Boolean isFavorite;
    @SerializedName("is_main_variant")
    private Boolean isMainVariant;
    @SerializedName("is_owner")
    private Boolean isOwner;
    @SerializedName("likes")
    private Likes likes;
    @SerializedName("owner_id")
    @Required
    private Long ownerId;
    @SerializedName("post_owner_id")
    private Long postOwnerId;
    @SerializedName("price")
    @Required
    private Price price;
    @SerializedName("sku")
    private String sku;
    @SerializedName("stock_amount")
    private Integer stockAmount;
    @SerializedName("thumb_photo")
    private URI thumbPhoto;
    @SerializedName("title")
    @Required
    private String title;
    @SerializedName("url")
    private String url;
    @SerializedName("variants_grouping_id")
    private Integer variantsGroupingId;
    
    public String getAccessKey() {
        return this.accessKey;
    }
    
    public CommentsItemTypeMarket setAccessKey(final String accessKey) {
        this.accessKey = accessKey;
        return this;
    }
    
    public MarketItemAvailability getAvailability() {
        return this.availability;
    }
    
    public CommentsItemTypeMarket setAvailability(final MarketItemAvailability availability) {
        this.availability = availability;
        return this;
    }
    
    public String getButtonTitle() {
        return this.buttonTitle;
    }
    
    public CommentsItemTypeMarket setButtonTitle(final String buttonTitle) {
        this.buttonTitle = buttonTitle;
        return this;
    }
    
    public MarketCategory getCategory() {
        return this.category;
    }
    
    public CommentsItemTypeMarket setCategory(final MarketCategory category) {
        this.category = category;
        return this;
    }
    
    public MarketCategory getCategoryV2() {
        return this.categoryV2;
    }
    
    public CommentsItemTypeMarket setCategoryV2(final MarketCategory categoryV2) {
        this.categoryV2 = categoryV2;
        return this;
    }
    
    public CommentsBase getComments() {
        return this.comments;
    }
    
    public CommentsItemTypeMarket setComments(final CommentsBase comments) {
        this.comments = comments;
        return this;
    }
    
    public String getDescription() {
        return this.description;
    }
    
    public CommentsItemTypeMarket setDescription(final String description) {
        this.description = description;
        return this;
    }
    
    public String getExternalId() {
        return this.externalId;
    }
    
    public CommentsItemTypeMarket setExternalId(final String externalId) {
        this.externalId = externalId;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public CommentsItemTypeMarket setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Boolean getIsAdult() {
        return this.isAdult;
    }
    
    public CommentsItemTypeMarket setIsAdult(final Boolean isAdult) {
        this.isAdult = isAdult;
        return this;
    }
    
    public Boolean getIsFavorite() {
        return this.isFavorite;
    }
    
    public CommentsItemTypeMarket setIsFavorite(final Boolean isFavorite) {
        this.isFavorite = isFavorite;
        return this;
    }
    
    public Boolean getIsMainVariant() {
        return this.isMainVariant;
    }
    
    public CommentsItemTypeMarket setIsMainVariant(final Boolean isMainVariant) {
        this.isMainVariant = isMainVariant;
        return this;
    }
    
    public Boolean getIsOwner() {
        return this.isOwner;
    }
    
    public CommentsItemTypeMarket setIsOwner(final Boolean isOwner) {
        this.isOwner = isOwner;
        return this;
    }
    
    public Likes getLikes() {
        return this.likes;
    }
    
    public CommentsItemTypeMarket setLikes(final Likes likes) {
        this.likes = likes;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public CommentsItemTypeMarket setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public Long getPostOwnerId() {
        return this.postOwnerId;
    }
    
    public CommentsItemTypeMarket setPostOwnerId(final Long postOwnerId) {
        this.postOwnerId = postOwnerId;
        return this;
    }
    
    public Price getPrice() {
        return this.price;
    }
    
    public CommentsItemTypeMarket setPrice(final Price price) {
        this.price = price;
        return this;
    }
    
    public String getSku() {
        return this.sku;
    }
    
    public CommentsItemTypeMarket setSku(final String sku) {
        this.sku = sku;
        return this;
    }
    
    public Integer getStockAmount() {
        return this.stockAmount;
    }
    
    public CommentsItemTypeMarket setStockAmount(final Integer stockAmount) {
        this.stockAmount = stockAmount;
        return this;
    }
    
    public URI getThumbPhoto() {
        return this.thumbPhoto;
    }
    
    public CommentsItemTypeMarket setThumbPhoto(final URI thumbPhoto) {
        this.thumbPhoto = thumbPhoto;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public CommentsItemTypeMarket setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    public String getUrl() {
        return this.url;
    }
    
    public CommentsItemTypeMarket setUrl(final String url) {
        this.url = url;
        return this;
    }
    
    public Integer getVariantsGroupingId() {
        return this.variantsGroupingId;
    }
    
    public CommentsItemTypeMarket setVariantsGroupingId(final Integer variantsGroupingId) {
        this.variantsGroupingId = variantsGroupingId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.variantsGroupingId, this.comments, this.thumbPhoto, this.buttonTitle, this.postOwnerId, this.description, this.externalId, this.availability, this.ownerId, this.title, this.url, this.stockAmount, this.isMainVariant, this.isOwner, this.accessKey, this.price, this.id, this.category, this.sku, this.categoryV2, this.isAdult, this.isFavorite, this.likes);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CommentsItemTypeMarket commentsItemTypeMarket = (CommentsItemTypeMarket)o;
        return Objects.equals(this.comments, commentsItemTypeMarket.comments) && Objects.equals(this.isFavorite, commentsItemTypeMarket.isFavorite) && Objects.equals(this.stockAmount, commentsItemTypeMarket.stockAmount) && Objects.equals(this.postOwnerId, commentsItemTypeMarket.postOwnerId) && Objects.equals(this.isOwner, commentsItemTypeMarket.isOwner) && Objects.equals(this.ownerId, commentsItemTypeMarket.ownerId) && Objects.equals(this.description, commentsItemTypeMarket.description) && Objects.equals(this.externalId, commentsItemTypeMarket.externalId) && Objects.equals(this.isMainVariant, commentsItemTypeMarket.isMainVariant) && Objects.equals(this.availability, commentsItemTypeMarket.availability) && Objects.equals(this.title, commentsItemTypeMarket.title) && Objects.equals(this.url, commentsItemTypeMarket.url) && Objects.equals(this.isAdult, commentsItemTypeMarket.isAdult) && Objects.equals(this.thumbPhoto, commentsItemTypeMarket.thumbPhoto) && Objects.equals(this.variantsGroupingId, commentsItemTypeMarket.variantsGroupingId) && Objects.equals(this.categoryV2, commentsItemTypeMarket.categoryV2) && Objects.equals(this.price, commentsItemTypeMarket.price) && Objects.equals(this.accessKey, commentsItemTypeMarket.accessKey) && Objects.equals(this.buttonTitle, commentsItemTypeMarket.buttonTitle) && Objects.equals(this.id, commentsItemTypeMarket.id) && Objects.equals(this.category, commentsItemTypeMarket.category) && Objects.equals(this.sku, commentsItemTypeMarket.sku) && Objects.equals(this.likes, commentsItemTypeMarket.likes);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("CommentsItemTypeMarket{");
        sb.append("comments=").append(this.comments);
        sb.append(", isFavorite=").append(this.isFavorite);
        sb.append(", stockAmount=").append(this.stockAmount);
        sb.append(", postOwnerId=").append(this.postOwnerId);
        sb.append(", isOwner=").append(this.isOwner);
        sb.append(", ownerId=").append(this.ownerId);
        sb.append(", description='").append(this.description).append("'");
        sb.append(", externalId='").append(this.externalId).append("'");
        sb.append(", isMainVariant=").append(this.isMainVariant);
        sb.append(", availability=").append(this.availability);
        sb.append(", title='").append(this.title).append("'");
        sb.append(", url='").append(this.url).append("'");
        sb.append(", isAdult=").append(this.isAdult);
        sb.append(", thumbPhoto=").append(this.thumbPhoto);
        sb.append(", variantsGroupingId=").append(this.variantsGroupingId);
        sb.append(", categoryV2=").append(this.categoryV2);
        sb.append(", price=").append(this.price);
        sb.append(", accessKey='").append(this.accessKey).append("'");
        sb.append(", buttonTitle='").append(this.buttonTitle).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", category=").append(this.category);
        sb.append(", sku='").append(this.sku).append("'");
        sb.append(", likes=").append(this.likes);
        sb.append('}');
        return sb.toString();
    }
}
