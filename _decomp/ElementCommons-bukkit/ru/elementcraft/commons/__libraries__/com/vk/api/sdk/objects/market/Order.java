// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Link;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Order implements Validable
{
    @SerializedName("address")
    private String address;
    @SerializedName("can_add_review")
    private Boolean canAddReview;
    @SerializedName("cancel_info")
    private Link cancelInfo;
    @SerializedName("comment")
    private String comment;
    @SerializedName("comment_for_user")
    private String commentForUser;
    @SerializedName("date")
    @Required
    private Integer date;
    @SerializedName("date_viewed")
    private Integer dateViewed;
    @SerializedName("discount")
    private Price discount;
    @SerializedName("display_order_id")
    private String displayOrderId;
    @SerializedName("group_id")
    @Required
    private Long groupId;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("is_viewed_by_admin")
    private Boolean isViewedByAdmin;
    @SerializedName("items_count")
    @Required
    private Integer itemsCount;
    @SerializedName("merchant_comment")
    private String merchantComment;
    @SerializedName("preview_order_items")
    private List<OrderItem> previewOrderItems;
    @SerializedName("status")
    @Required
    private Integer status;
    @SerializedName("total_price")
    @Required
    private Price totalPrice;
    @SerializedName("track_link")
    private String trackLink;
    @SerializedName("track_number")
    private String trackNumber;
    @SerializedName("user_id")
    @Required
    private Long userId;
    @SerializedName("weight")
    private Integer weight;
    
    public String getAddress() {
        return this.address;
    }
    
    public Order setAddress(final String address) {
        this.address = address;
        return this;
    }
    
    public Boolean getCanAddReview() {
        return this.canAddReview;
    }
    
    public Order setCanAddReview(final Boolean canAddReview) {
        this.canAddReview = canAddReview;
        return this;
    }
    
    public Link getCancelInfo() {
        return this.cancelInfo;
    }
    
    public Order setCancelInfo(final Link cancelInfo) {
        this.cancelInfo = cancelInfo;
        return this;
    }
    
    public String getComment() {
        return this.comment;
    }
    
    public Order setComment(final String comment) {
        this.comment = comment;
        return this;
    }
    
    public String getCommentForUser() {
        return this.commentForUser;
    }
    
    public Order setCommentForUser(final String commentForUser) {
        this.commentForUser = commentForUser;
        return this;
    }
    
    public Integer getDate() {
        return this.date;
    }
    
    public Order setDate(final Integer date) {
        this.date = date;
        return this;
    }
    
    public Integer getDateViewed() {
        return this.dateViewed;
    }
    
    public Order setDateViewed(final Integer dateViewed) {
        this.dateViewed = dateViewed;
        return this;
    }
    
    public Price getDiscount() {
        return this.discount;
    }
    
    public Order setDiscount(final Price discount) {
        this.discount = discount;
        return this;
    }
    
    public String getDisplayOrderId() {
        return this.displayOrderId;
    }
    
    public Order setDisplayOrderId(final String displayOrderId) {
        this.displayOrderId = displayOrderId;
        return this;
    }
    
    public Long getGroupId() {
        return this.groupId;
    }
    
    public Order setGroupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public Order setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Boolean getIsViewedByAdmin() {
        return this.isViewedByAdmin;
    }
    
    public Order setIsViewedByAdmin(final Boolean isViewedByAdmin) {
        this.isViewedByAdmin = isViewedByAdmin;
        return this;
    }
    
    public Integer getItemsCount() {
        return this.itemsCount;
    }
    
    public Order setItemsCount(final Integer itemsCount) {
        this.itemsCount = itemsCount;
        return this;
    }
    
    public String getMerchantComment() {
        return this.merchantComment;
    }
    
    public Order setMerchantComment(final String merchantComment) {
        this.merchantComment = merchantComment;
        return this;
    }
    
    public List<OrderItem> getPreviewOrderItems() {
        return this.previewOrderItems;
    }
    
    public Order setPreviewOrderItems(final List<OrderItem> previewOrderItems) {
        this.previewOrderItems = previewOrderItems;
        return this;
    }
    
    public Integer getStatus() {
        return this.status;
    }
    
    public Order setStatus(final Integer status) {
        this.status = status;
        return this;
    }
    
    public Price getTotalPrice() {
        return this.totalPrice;
    }
    
    public Order setTotalPrice(final Price totalPrice) {
        this.totalPrice = totalPrice;
        return this;
    }
    
    public String getTrackLink() {
        return this.trackLink;
    }
    
    public Order setTrackLink(final String trackLink) {
        this.trackLink = trackLink;
        return this;
    }
    
    public String getTrackNumber() {
        return this.trackNumber;
    }
    
    public Order setTrackNumber(final String trackNumber) {
        this.trackNumber = trackNumber;
        return this;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public Order setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    public Integer getWeight() {
        return this.weight;
    }
    
    public Order setWeight(final Integer weight) {
        this.weight = weight;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.address, this.trackNumber, this.totalPrice, this.cancelInfo, this.dateViewed, this.isViewedByAdmin, this.groupId, this.discount, this.weight, this.canAddReview, this.userId, this.itemsCount, this.merchantComment, this.trackLink, this.comment, this.commentForUser, this.id, this.previewOrderItems, this.displayOrderId, this.status);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Order order = (Order)o;
        return Objects.equals(this.date, order.date) && Objects.equals(this.address, order.address) && Objects.equals(this.canAddReview, order.canAddReview) && Objects.equals(this.totalPrice, order.totalPrice) && Objects.equals(this.discount, order.discount) && Objects.equals(this.weight, order.weight) && Objects.equals(this.commentForUser, order.commentForUser) && Objects.equals(this.dateViewed, order.dateViewed) && Objects.equals(this.isViewedByAdmin, order.isViewedByAdmin) && Objects.equals(this.trackLink, order.trackLink) && Objects.equals(this.itemsCount, order.itemsCount) && Objects.equals(this.groupId, order.groupId) && Objects.equals(this.userId, order.userId) && Objects.equals(this.comment, order.comment) && Objects.equals(this.trackNumber, order.trackNumber) && Objects.equals(this.id, order.id) && Objects.equals(this.displayOrderId, order.displayOrderId) && Objects.equals(this.merchantComment, order.merchantComment) && Objects.equals(this.cancelInfo, order.cancelInfo) && Objects.equals(this.previewOrderItems, order.previewOrderItems) && Objects.equals(this.status, order.status);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Order{");
        sb.append("date=").append(this.date);
        sb.append(", address='").append(this.address).append("'");
        sb.append(", canAddReview=").append(this.canAddReview);
        sb.append(", totalPrice=").append(this.totalPrice);
        sb.append(", discount=").append(this.discount);
        sb.append(", weight=").append(this.weight);
        sb.append(", commentForUser='").append(this.commentForUser).append("'");
        sb.append(", dateViewed=").append(this.dateViewed);
        sb.append(", isViewedByAdmin=").append(this.isViewedByAdmin);
        sb.append(", trackLink='").append(this.trackLink).append("'");
        sb.append(", itemsCount=").append(this.itemsCount);
        sb.append(", groupId=").append(this.groupId);
        sb.append(", userId=").append(this.userId);
        sb.append(", comment='").append(this.comment).append("'");
        sb.append(", trackNumber='").append(this.trackNumber).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", displayOrderId='").append(this.displayOrderId).append("'");
        sb.append(", merchantComment='").append(this.merchantComment).append("'");
        sb.append(", cancelInfo=").append(this.cancelInfo);
        sb.append(", previewOrderItems=").append(this.previewOrderItems);
        sb.append(", status=").append(this.status);
        sb.append('}');
        return sb.toString();
    }
}
