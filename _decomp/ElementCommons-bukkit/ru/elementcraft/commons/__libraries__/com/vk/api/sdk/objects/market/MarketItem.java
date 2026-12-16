// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class MarketItem implements Validable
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
    @SerializedName("date")
    private Integer date;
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
    @SerializedName("owner_id")
    @Required
    private Long ownerId;
    @SerializedName("post_id")
    private Integer postId;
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
    
    public MarketItem setAccessKey(final String accessKey) {
        this.accessKey = accessKey;
        return this;
    }
    
    public MarketItemAvailability getAvailability() {
        return this.availability;
    }
    
    public MarketItem setAvailability(final MarketItemAvailability availability) {
        this.availability = availability;
        return this;
    }
    
    public String getButtonTitle() {
        return this.buttonTitle;
    }
    
    public MarketItem setButtonTitle(final String buttonTitle) {
        this.buttonTitle = buttonTitle;
        return this;
    }
    
    public MarketCategory getCategory() {
        return this.category;
    }
    
    public MarketItem setCategory(final MarketCategory category) {
        this.category = category;
        return this;
    }
    
    public MarketCategory getCategoryV2() {
        return this.categoryV2;
    }
    
    public MarketItem setCategoryV2(final MarketCategory categoryV2) {
        this.categoryV2 = categoryV2;
        return this;
    }
    
    public Integer getDate() {
        return this.date;
    }
    
    public MarketItem setDate(final Integer date) {
        this.date = date;
        return this;
    }
    
    public String getDescription() {
        return this.description;
    }
    
    public MarketItem setDescription(final String description) {
        this.description = description;
        return this;
    }
    
    public String getExternalId() {
        return this.externalId;
    }
    
    public MarketItem setExternalId(final String externalId) {
        this.externalId = externalId;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public MarketItem setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Boolean getIsAdult() {
        return this.isAdult;
    }
    
    public MarketItem setIsAdult(final Boolean isAdult) {
        this.isAdult = isAdult;
        return this;
    }
    
    public Boolean getIsFavorite() {
        return this.isFavorite;
    }
    
    public MarketItem setIsFavorite(final Boolean isFavorite) {
        this.isFavorite = isFavorite;
        return this;
    }
    
    public Boolean getIsMainVariant() {
        return this.isMainVariant;
    }
    
    public MarketItem setIsMainVariant(final Boolean isMainVariant) {
        this.isMainVariant = isMainVariant;
        return this;
    }
    
    public Boolean getIsOwner() {
        return this.isOwner;
    }
    
    public MarketItem setIsOwner(final Boolean isOwner) {
        this.isOwner = isOwner;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public MarketItem setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public Integer getPostId() {
        return this.postId;
    }
    
    public MarketItem setPostId(final Integer postId) {
        this.postId = postId;
        return this;
    }
    
    public Long getPostOwnerId() {
        return this.postOwnerId;
    }
    
    public MarketItem setPostOwnerId(final Long postOwnerId) {
        this.postOwnerId = postOwnerId;
        return this;
    }
    
    public Price getPrice() {
        return this.price;
    }
    
    public MarketItem setPrice(final Price price) {
        this.price = price;
        return this;
    }
    
    public String getSku() {
        return this.sku;
    }
    
    public MarketItem setSku(final String sku) {
        this.sku = sku;
        return this;
    }
    
    public Integer getStockAmount() {
        return this.stockAmount;
    }
    
    public MarketItem setStockAmount(final Integer stockAmount) {
        this.stockAmount = stockAmount;
        return this;
    }
    
    public URI getThumbPhoto() {
        return this.thumbPhoto;
    }
    
    public MarketItem setThumbPhoto(final URI thumbPhoto) {
        this.thumbPhoto = thumbPhoto;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public MarketItem setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    public String getUrl() {
        return this.url;
    }
    
    public MarketItem setUrl(final String url) {
        this.url = url;
        return this;
    }
    
    public Integer getVariantsGroupingId() {
        return this.variantsGroupingId;
    }
    
    public MarketItem setVariantsGroupingId(final Integer variantsGroupingId) {
        this.variantsGroupingId = variantsGroupingId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.variantsGroupingId, this.thumbPhoto, this.buttonTitle, this.postOwnerId, this.description, this.externalId, this.availability, this.postId, this.ownerId, this.title, this.url, this.stockAmount, this.isMainVariant, this.isOwner, this.accessKey, this.price, this.id, this.category, this.sku, this.categoryV2, this.isAdult, this.isFavorite);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MarketItem marketItem = (MarketItem)o;
        return Objects.equals(this.date, marketItem.date) && Objects.equals(this.isFavorite, marketItem.isFavorite) && Objects.equals(this.stockAmount, marketItem.stockAmount) && Objects.equals(this.postOwnerId, marketItem.postOwnerId) && Objects.equals(this.isOwner, marketItem.isOwner) && Objects.equals(this.ownerId, marketItem.ownerId) && Objects.equals(this.description, marketItem.description) && Objects.equals(this.externalId, marketItem.externalId) && Objects.equals(this.isMainVariant, marketItem.isMainVariant) && Objects.equals(this.availability, marketItem.availability) && Objects.equals(this.title, marketItem.title) && Objects.equals(this.url, marketItem.url) && Objects.equals(this.isAdult, marketItem.isAdult) && Objects.equals(this.thumbPhoto, marketItem.thumbPhoto) && Objects.equals(this.postId, marketItem.postId) && Objects.equals(this.variantsGroupingId, marketItem.variantsGroupingId) && Objects.equals(this.categoryV2, marketItem.categoryV2) && Objects.equals(this.price, marketItem.price) && Objects.equals(this.accessKey, marketItem.accessKey) && Objects.equals(this.buttonTitle, marketItem.buttonTitle) && Objects.equals(this.id, marketItem.id) && Objects.equals(this.category, marketItem.category) && Objects.equals(this.sku, marketItem.sku);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("MarketItem{");
        sb.append("date=").append(this.date);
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
        sb.append(", postId=").append(this.postId);
        sb.append(", variantsGroupingId=").append(this.variantsGroupingId);
        sb.append(", categoryV2=").append(this.categoryV2);
        sb.append(", price=").append(this.price);
        sb.append(", accessKey='").append(this.accessKey).append("'");
        sb.append(", buttonTitle='").append(this.buttonTitle).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", category=").append(this.category);
        sb.append(", sku='").append(this.sku).append("'");
        sb.append('}');
        return sb.toString();
    }
}
