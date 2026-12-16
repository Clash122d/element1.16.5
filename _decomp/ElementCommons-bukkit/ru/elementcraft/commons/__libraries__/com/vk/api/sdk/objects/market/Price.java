// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Price implements Validable
{
    @SerializedName("amount")
    @Required
    private String amount;
    @SerializedName("amount_to")
    private String amountTo;
    @SerializedName("currency")
    @Required
    private Currency currency;
    @SerializedName("discount_rate")
    private Integer discountRate;
    @SerializedName("old_amount")
    private String oldAmount;
    @SerializedName("old_amount_text")
    private String oldAmountText;
    @SerializedName("price_type")
    private PricePriceType priceType;
    @SerializedName("price_unit")
    private PricePriceUnit priceUnit;
    @SerializedName("text")
    @Required
    private String text;
    
    public String getAmount() {
        return this.amount;
    }
    
    public Price setAmount(final String amount) {
        this.amount = amount;
        return this;
    }
    
    public String getAmountTo() {
        return this.amountTo;
    }
    
    public Price setAmountTo(final String amountTo) {
        this.amountTo = amountTo;
        return this;
    }
    
    public Currency getCurrency() {
        return this.currency;
    }
    
    public Price setCurrency(final Currency currency) {
        this.currency = currency;
        return this;
    }
    
    public Integer getDiscountRate() {
        return this.discountRate;
    }
    
    public Price setDiscountRate(final Integer discountRate) {
        this.discountRate = discountRate;
        return this;
    }
    
    public String getOldAmount() {
        return this.oldAmount;
    }
    
    public Price setOldAmount(final String oldAmount) {
        this.oldAmount = oldAmount;
        return this;
    }
    
    public String getOldAmountText() {
        return this.oldAmountText;
    }
    
    public Price setOldAmountText(final String oldAmountText) {
        this.oldAmountText = oldAmountText;
        return this;
    }
    
    public PricePriceType getPriceType() {
        return this.priceType;
    }
    
    public Price setPriceType(final PricePriceType priceType) {
        this.priceType = priceType;
        return this;
    }
    
    public PricePriceUnit getPriceUnit() {
        return this.priceUnit;
    }
    
    public Price setPriceUnit(final PricePriceUnit priceUnit) {
        this.priceUnit = priceUnit;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public Price setText(final String text) {
        this.text = text;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.priceUnit, this.discountRate, this.amount, this.amountTo, this.oldAmount, this.oldAmountText, this.priceType, this.currency, this.text);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Price price = (Price)o;
        return Objects.equals(this.priceUnit, price.priceUnit) && Objects.equals(this.amount, price.amount) && Objects.equals(this.oldAmount, price.oldAmount) && Objects.equals(this.priceType, price.priceType) && Objects.equals(this.currency, price.currency) && Objects.equals(this.text, price.text) && Objects.equals(this.discountRate, price.discountRate) && Objects.equals(this.oldAmountText, price.oldAmountText) && Objects.equals(this.amountTo, price.amountTo);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Price{");
        sb.append("priceUnit=").append(this.priceUnit);
        sb.append(", amount='").append(this.amount).append("'");
        sb.append(", oldAmount='").append(this.oldAmount).append("'");
        sb.append(", priceType=").append(this.priceType);
        sb.append(", currency=").append(this.currency);
        sb.append(", text='").append(this.text).append("'");
        sb.append(", discountRate=").append(this.discountRate);
        sb.append(", oldAmountText='").append(this.oldAmountText).append("'");
        sb.append(", amountTo='").append(this.amountTo).append("'");
        sb.append('}');
        return sb.toString();
    }
}
