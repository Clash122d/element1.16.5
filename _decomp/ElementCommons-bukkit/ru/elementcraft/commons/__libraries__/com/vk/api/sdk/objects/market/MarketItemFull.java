// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.RepostsInfo;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.Photo;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Likes;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Link;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class MarketItemFull extends MarketItem implements Validable
{
    @SerializedName("ad_id")
    private Integer adId;
    @SerializedName("albums_ids")
    private List<Integer> albumsIds;
    @SerializedName("can_comment")
    private BoolInt canComment;
    @SerializedName("can_delete")
    private Boolean canDelete;
    @SerializedName("can_edit")
    private Boolean canEdit;
    @SerializedName("can_recover")
    private Boolean canRecover;
    @SerializedName("can_repost")
    private BoolInt canRepost;
    @SerializedName("can_show_convert_to_service")
    private Boolean canShowConvertToService;
    @SerializedName("cancel_info")
    private Link cancelInfo;
    @SerializedName("likes")
    private Likes likes;
    @SerializedName("orders_count")
    private Integer ordersCount;
    @SerializedName("owner_info")
    private ItemOwnerInfo ownerInfo;
    @SerializedName("photos")
    private List<Photo> photos;
    @SerializedName("promotion")
    private ItemPromotionInfo promotion;
    @SerializedName("rating")
    private Number rating;
    @SerializedName("reposts")
    private RepostsInfo reposts;
    @SerializedName("user_agreement_info")
    private String userAgreementInfo;
    @SerializedName("views_count")
    private Integer viewsCount;
    @SerializedName("vk_pay_discount")
    private Integer vkPayDiscount;
    @SerializedName("wishlist_item_id")
    private Integer wishlistItemId;
    
    public Integer getAdId() {
        return this.adId;
    }
    
    public MarketItemFull setAdId(final Integer adId) {
        this.adId = adId;
        return this;
    }
    
    public List<Integer> getAlbumsIds() {
        return this.albumsIds;
    }
    
    public MarketItemFull setAlbumsIds(final List<Integer> albumsIds) {
        this.albumsIds = albumsIds;
        return this;
    }
    
    public boolean canComment() {
        return this.canComment == BoolInt.YES;
    }
    
    public BoolInt getCanComment() {
        return this.canComment;
    }
    
    public Boolean getCanDelete() {
        return this.canDelete;
    }
    
    public MarketItemFull setCanDelete(final Boolean canDelete) {
        this.canDelete = canDelete;
        return this;
    }
    
    public Boolean getCanEdit() {
        return this.canEdit;
    }
    
    public MarketItemFull setCanEdit(final Boolean canEdit) {
        this.canEdit = canEdit;
        return this;
    }
    
    public Boolean getCanRecover() {
        return this.canRecover;
    }
    
    public MarketItemFull setCanRecover(final Boolean canRecover) {
        this.canRecover = canRecover;
        return this;
    }
    
    public boolean canRepost() {
        return this.canRepost == BoolInt.YES;
    }
    
    public BoolInt getCanRepost() {
        return this.canRepost;
    }
    
    public Boolean getCanShowConvertToService() {
        return this.canShowConvertToService;
    }
    
    public MarketItemFull setCanShowConvertToService(final Boolean canShowConvertToService) {
        this.canShowConvertToService = canShowConvertToService;
        return this;
    }
    
    public Link getCancelInfo() {
        return this.cancelInfo;
    }
    
    public MarketItemFull setCancelInfo(final Link cancelInfo) {
        this.cancelInfo = cancelInfo;
        return this;
    }
    
    public Likes getLikes() {
        return this.likes;
    }
    
    public MarketItemFull setLikes(final Likes likes) {
        this.likes = likes;
        return this;
    }
    
    public Integer getOrdersCount() {
        return this.ordersCount;
    }
    
    public MarketItemFull setOrdersCount(final Integer ordersCount) {
        this.ordersCount = ordersCount;
        return this;
    }
    
    public ItemOwnerInfo getOwnerInfo() {
        return this.ownerInfo;
    }
    
    public MarketItemFull setOwnerInfo(final ItemOwnerInfo ownerInfo) {
        this.ownerInfo = ownerInfo;
        return this;
    }
    
    public List<Photo> getPhotos() {
        return this.photos;
    }
    
    public MarketItemFull setPhotos(final List<Photo> photos) {
        this.photos = photos;
        return this;
    }
    
    public ItemPromotionInfo getPromotion() {
        return this.promotion;
    }
    
    public MarketItemFull setPromotion(final ItemPromotionInfo promotion) {
        this.promotion = promotion;
        return this;
    }
    
    public Number getRating() {
        return this.rating;
    }
    
    public MarketItemFull setRating(final Number rating) {
        this.rating = rating;
        return this;
    }
    
    public RepostsInfo getReposts() {
        return this.reposts;
    }
    
    public MarketItemFull setReposts(final RepostsInfo reposts) {
        this.reposts = reposts;
        return this;
    }
    
    public String getUserAgreementInfo() {
        return this.userAgreementInfo;
    }
    
    public MarketItemFull setUserAgreementInfo(final String userAgreementInfo) {
        this.userAgreementInfo = userAgreementInfo;
        return this;
    }
    
    public Integer getViewsCount() {
        return this.viewsCount;
    }
    
    public MarketItemFull setViewsCount(final Integer viewsCount) {
        this.viewsCount = viewsCount;
        return this;
    }
    
    public Integer getVkPayDiscount() {
        return this.vkPayDiscount;
    }
    
    public MarketItemFull setVkPayDiscount(final Integer vkPayDiscount) {
        this.vkPayDiscount = vkPayDiscount;
        return this;
    }
    
    public Integer getWishlistItemId() {
        return this.wishlistItemId;
    }
    
    public MarketItemFull setWishlistItemId(final Integer wishlistItemId) {
        this.wishlistItemId = wishlistItemId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.canRecover, this.canRepost, this.wishlistItemId, this.cancelInfo, this.canEdit, this.rating, this.viewsCount, this.ownerInfo, this.photos, this.userAgreementInfo, this.canShowConvertToService, this.ordersCount, this.adId, this.vkPayDiscount, this.albumsIds, this.canDelete, this.canComment, this.reposts, this.likes, this.promotion);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MarketItemFull marketItemFull = (MarketItemFull)o;
        return Objects.equals(this.ownerInfo, marketItemFull.ownerInfo) && Objects.equals(this.rating, marketItemFull.rating) && Objects.equals(this.canEdit, marketItemFull.canEdit) && Objects.equals(this.photos, marketItemFull.photos) && Objects.equals(this.canRepost, marketItemFull.canRepost) && Objects.equals(this.ordersCount, marketItemFull.ordersCount) && Objects.equals(this.adId, marketItemFull.adId) && Objects.equals(this.canComment, marketItemFull.canComment) && Objects.equals(this.userAgreementInfo, marketItemFull.userAgreementInfo) && Objects.equals(this.canDelete, marketItemFull.canDelete) && Objects.equals(this.canRecover, marketItemFull.canRecover) && Objects.equals(this.wishlistItemId, marketItemFull.wishlistItemId) && Objects.equals(this.canShowConvertToService, marketItemFull.canShowConvertToService) && Objects.equals(this.viewsCount, marketItemFull.viewsCount) && Objects.equals(this.vkPayDiscount, marketItemFull.vkPayDiscount) && Objects.equals(this.albumsIds, marketItemFull.albumsIds) && Objects.equals(this.cancelInfo, marketItemFull.cancelInfo) && Objects.equals(this.reposts, marketItemFull.reposts) && Objects.equals(this.likes, marketItemFull.likes) && Objects.equals(this.promotion, marketItemFull.promotion);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("MarketItemFull{");
        sb.append("ownerInfo=").append(this.ownerInfo);
        sb.append(", rating=").append(this.rating);
        sb.append(", canEdit=").append(this.canEdit);
        sb.append(", photos=").append(this.photos);
        sb.append(", canRepost=").append(this.canRepost);
        sb.append(", ordersCount=").append(this.ordersCount);
        sb.append(", adId=").append(this.adId);
        sb.append(", canComment=").append(this.canComment);
        sb.append(", userAgreementInfo='").append(this.userAgreementInfo).append("'");
        sb.append(", canDelete=").append(this.canDelete);
        sb.append(", canRecover=").append(this.canRecover);
        sb.append(", wishlistItemId=").append(this.wishlistItemId);
        sb.append(", canShowConvertToService=").append(this.canShowConvertToService);
        sb.append(", viewsCount=").append(this.viewsCount);
        sb.append(", vkPayDiscount=").append(this.vkPayDiscount);
        sb.append(", albumsIds=").append(this.albumsIds);
        sb.append(", cancelInfo=").append(this.cancelInfo);
        sb.append(", reposts=").append(this.reposts);
        sb.append(", likes=").append(this.likes);
        sb.append(", promotion=").append(this.promotion);
        sb.append('}');
        return sb.toString();
    }
}
