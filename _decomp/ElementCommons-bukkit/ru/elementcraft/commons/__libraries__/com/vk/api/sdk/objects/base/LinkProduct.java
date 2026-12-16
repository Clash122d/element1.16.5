// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.Price;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class LinkProduct implements Validable
{
    @SerializedName("category")
    private LinkProductCategory category;
    @SerializedName("city")
    private String city;
    @SerializedName("distance")
    private Integer distance;
    @SerializedName("geo")
    private GeoCoordinates geo;
    @SerializedName("merchant")
    private String merchant;
    @SerializedName("orders_count")
    private Integer ordersCount;
    @SerializedName("price")
    @Required
    private Price price;
    @SerializedName("status")
    private LinkProductStatus status;
    @SerializedName("type")
    private LinkProductType type;
    
    public LinkProductCategory getCategory() {
        return this.category;
    }
    
    public LinkProduct setCategory(final LinkProductCategory category) {
        this.category = category;
        return this;
    }
    
    public String getCity() {
        return this.city;
    }
    
    public LinkProduct setCity(final String city) {
        this.city = city;
        return this;
    }
    
    public Integer getDistance() {
        return this.distance;
    }
    
    public LinkProduct setDistance(final Integer distance) {
        this.distance = distance;
        return this;
    }
    
    public GeoCoordinates getGeo() {
        return this.geo;
    }
    
    public LinkProduct setGeo(final GeoCoordinates geo) {
        this.geo = geo;
        return this;
    }
    
    public String getMerchant() {
        return this.merchant;
    }
    
    public LinkProduct setMerchant(final String merchant) {
        this.merchant = merchant;
        return this;
    }
    
    public Integer getOrdersCount() {
        return this.ordersCount;
    }
    
    public LinkProduct setOrdersCount(final Integer ordersCount) {
        this.ordersCount = ordersCount;
        return this;
    }
    
    public Price getPrice() {
        return this.price;
    }
    
    public LinkProduct setPrice(final Price price) {
        this.price = price;
        return this;
    }
    
    public LinkProductStatus getStatus() {
        return this.status;
    }
    
    public LinkProduct setStatus(final LinkProductStatus status) {
        this.status = status;
        return this;
    }
    
    public LinkProductType getType() {
        return this.type;
    }
    
    public LinkProduct setType(final LinkProductType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.geo, this.ordersCount, this.distance, this.city, this.price, this.merchant, this.category, this.type, this.status);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final LinkProduct linkProduct = (LinkProduct)o;
        return Objects.equals(this.geo, linkProduct.geo) && Objects.equals(this.ordersCount, linkProduct.ordersCount) && Objects.equals(this.distance, linkProduct.distance) && Objects.equals(this.city, linkProduct.city) && Objects.equals(this.price, linkProduct.price) && Objects.equals(this.merchant, linkProduct.merchant) && Objects.equals(this.category, linkProduct.category) && Objects.equals(this.type, linkProduct.type) && Objects.equals(this.status, linkProduct.status);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("LinkProduct{");
        sb.append("geo=").append(this.geo);
        sb.append(", ordersCount=").append(this.ordersCount);
        sb.append(", distance=").append(this.distance);
        sb.append(", city='").append(this.city).append("'");
        sb.append(", price=").append(this.price);
        sb.append(", merchant='").append(this.merchant).append("'");
        sb.append(", category=").append(this.category);
        sb.append(", type='").append(this.type).append("'");
        sb.append(", status=").append(this.status);
        sb.append('}');
        return sb.toString();
    }
}
