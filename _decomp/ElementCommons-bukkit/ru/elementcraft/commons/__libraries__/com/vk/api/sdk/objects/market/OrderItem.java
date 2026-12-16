// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.Photo;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class OrderItem implements Validable
{
    @SerializedName("can_add_review")
    private Boolean canAddReview;
    @SerializedName("item")
    @Required
    private MarketItem item;
    @SerializedName("item_id")
    @Required
    private Integer itemId;
    @SerializedName("owner_id")
    @Required
    private Long ownerId;
    @SerializedName("photo")
    private Photo photo;
    @SerializedName("price")
    @Required
    private Price price;
    @SerializedName("quantity")
    @Required
    private Integer quantity;
    @SerializedName("title")
    private String title;
    @SerializedName("variants")
    private List<String> variants;
    
    public Boolean getCanAddReview() {
        return this.canAddReview;
    }
    
    public OrderItem setCanAddReview(final Boolean canAddReview) {
        this.canAddReview = canAddReview;
        return this;
    }
    
    public MarketItem getItem() {
        return this.item;
    }
    
    public OrderItem setItem(final MarketItem item) {
        this.item = item;
        return this;
    }
    
    public Integer getItemId() {
        return this.itemId;
    }
    
    public OrderItem setItemId(final Integer itemId) {
        this.itemId = itemId;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public OrderItem setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public Photo getPhoto() {
        return this.photo;
    }
    
    public OrderItem setPhoto(final Photo photo) {
        this.photo = photo;
        return this;
    }
    
    public Price getPrice() {
        return this.price;
    }
    
    public OrderItem setPrice(final Price price) {
        this.price = price;
        return this;
    }
    
    public Integer getQuantity() {
        return this.quantity;
    }
    
    public OrderItem setQuantity(final Integer quantity) {
        this.quantity = quantity;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public OrderItem setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    public List<String> getVariants() {
        return this.variants;
    }
    
    public OrderItem setVariants(final List<String> variants) {
        this.variants = variants;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.itemId, this.item, this.quantity, this.price, this.photo, this.canAddReview, this.variants, this.ownerId, this.title);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final OrderItem orderItem = (OrderItem)o;
        return Objects.equals(this.item, orderItem.item) && Objects.equals(this.quantity, orderItem.quantity) && Objects.equals(this.canAddReview, orderItem.canAddReview) && Objects.equals(this.itemId, orderItem.itemId) && Objects.equals(this.ownerId, orderItem.ownerId) && Objects.equals(this.price, orderItem.price) && Objects.equals(this.photo, orderItem.photo) && Objects.equals(this.variants, orderItem.variants) && Objects.equals(this.title, orderItem.title);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("OrderItem{");
        sb.append("item=").append(this.item);
        sb.append(", quantity=").append(this.quantity);
        sb.append(", canAddReview=").append(this.canAddReview);
        sb.append(", itemId=").append(this.itemId);
        sb.append(", ownerId=").append(this.ownerId);
        sb.append(", price=").append(this.price);
        sb.append(", photo=").append(this.photo);
        sb.append(", variants='").append(this.variants).append("'");
        sb.append(", title='").append(this.title).append("'");
        sb.append('}');
        return sb.toString();
    }
}
