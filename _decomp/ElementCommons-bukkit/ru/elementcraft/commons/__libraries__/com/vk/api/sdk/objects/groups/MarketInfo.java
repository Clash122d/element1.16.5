// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.Price;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.Currency;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class MarketInfo implements Validable
{
    @SerializedName("contact_id")
    private Integer contactId;
    @SerializedName("currency")
    private Currency currency;
    @SerializedName("currency_text")
    private String currencyText;
    @SerializedName("enabled")
    private BoolInt enabled;
    @SerializedName("is_show_header_items_link")
    private BoolInt isShowHeaderItemsLink;
    @SerializedName("main_album_id")
    private Integer mainAlbumId;
    @SerializedName("min_order_price")
    private Price minOrderPrice;
    @SerializedName("price_max")
    private String priceMax;
    @SerializedName("price_min")
    private String priceMin;
    @SerializedName("type")
    private String type;
    
    public Integer getContactId() {
        return this.contactId;
    }
    
    public MarketInfo setContactId(final Integer contactId) {
        this.contactId = contactId;
        return this;
    }
    
    public Currency getCurrency() {
        return this.currency;
    }
    
    public MarketInfo setCurrency(final Currency currency) {
        this.currency = currency;
        return this;
    }
    
    public String getCurrencyText() {
        return this.currencyText;
    }
    
    public MarketInfo setCurrencyText(final String currencyText) {
        this.currencyText = currencyText;
        return this;
    }
    
    public boolean isEnabled() {
        return this.enabled == BoolInt.YES;
    }
    
    public BoolInt getEnabled() {
        return this.enabled;
    }
    
    public boolean isShowHeaderItemsLink() {
        return this.isShowHeaderItemsLink == BoolInt.YES;
    }
    
    public BoolInt getIsShowHeaderItemsLink() {
        return this.isShowHeaderItemsLink;
    }
    
    public Integer getMainAlbumId() {
        return this.mainAlbumId;
    }
    
    public MarketInfo setMainAlbumId(final Integer mainAlbumId) {
        this.mainAlbumId = mainAlbumId;
        return this;
    }
    
    public Price getMinOrderPrice() {
        return this.minOrderPrice;
    }
    
    public MarketInfo setMinOrderPrice(final Price minOrderPrice) {
        this.minOrderPrice = minOrderPrice;
        return this;
    }
    
    public String getPriceMax() {
        return this.priceMax;
    }
    
    public MarketInfo setPriceMax(final String priceMax) {
        this.priceMax = priceMax;
        return this;
    }
    
    public String getPriceMin() {
        return this.priceMin;
    }
    
    public MarketInfo setPriceMin(final String priceMin) {
        this.priceMin = priceMin;
        return this;
    }
    
    public String getType() {
        return this.type;
    }
    
    public MarketInfo setType(final String type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.priceMin, this.mainAlbumId, this.priceMax, this.minOrderPrice, this.currencyText, this.contactId, this.isShowHeaderItemsLink, this.currency, this.type, this.enabled);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MarketInfo marketInfo = (MarketInfo)o;
        return Objects.equals(this.isShowHeaderItemsLink, marketInfo.isShowHeaderItemsLink) && Objects.equals(this.minOrderPrice, marketInfo.minOrderPrice) && Objects.equals(this.currencyText, marketInfo.currencyText) && Objects.equals(this.currency, marketInfo.currency) && Objects.equals(this.contactId, marketInfo.contactId) && Objects.equals(this.priceMin, marketInfo.priceMin) && Objects.equals(this.type, marketInfo.type) && Objects.equals(this.mainAlbumId, marketInfo.mainAlbumId) && Objects.equals(this.enabled, marketInfo.enabled) && Objects.equals(this.priceMax, marketInfo.priceMax);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("MarketInfo{");
        sb.append("isShowHeaderItemsLink=").append(this.isShowHeaderItemsLink);
        sb.append(", minOrderPrice=").append(this.minOrderPrice);
        sb.append(", currencyText='").append(this.currencyText).append("'");
        sb.append(", currency=").append(this.currency);
        sb.append(", contactId=").append(this.contactId);
        sb.append(", priceMin='").append(this.priceMin).append("'");
        sb.append(", type='").append(this.type).append("'");
        sb.append(", mainAlbumId=").append(this.mainAlbumId);
        sb.append(", enabled=").append(this.enabled);
        sb.append(", priceMax='").append(this.priceMax).append("'");
        sb.append('}');
        return sb.toString();
    }
}
