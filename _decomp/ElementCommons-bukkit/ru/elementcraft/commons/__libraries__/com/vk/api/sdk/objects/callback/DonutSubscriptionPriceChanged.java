// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.events.CallbackEvent;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class DonutSubscriptionPriceChanged implements Validable, CallbackEvent
{
    @SerializedName("amount_diff")
    private Number amountDiff;
    @SerializedName("amount_diff_without_fee")
    private Number amountDiffWithoutFee;
    @SerializedName("amount_new")
    @Required
    private Integer amountNew;
    @SerializedName("amount_old")
    @Required
    private Integer amountOld;
    @SerializedName("user_id")
    private Long userId;
    
    public Number getAmountDiff() {
        return this.amountDiff;
    }
    
    public DonutSubscriptionPriceChanged setAmountDiff(final Number amountDiff) {
        this.amountDiff = amountDiff;
        return this;
    }
    
    public Number getAmountDiffWithoutFee() {
        return this.amountDiffWithoutFee;
    }
    
    public DonutSubscriptionPriceChanged setAmountDiffWithoutFee(final Number amountDiffWithoutFee) {
        this.amountDiffWithoutFee = amountDiffWithoutFee;
        return this;
    }
    
    public Integer getAmountNew() {
        return this.amountNew;
    }
    
    public DonutSubscriptionPriceChanged setAmountNew(final Integer amountNew) {
        this.amountNew = amountNew;
        return this;
    }
    
    public Integer getAmountOld() {
        return this.amountOld;
    }
    
    public DonutSubscriptionPriceChanged setAmountOld(final Integer amountOld) {
        this.amountOld = amountOld;
        return this;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public DonutSubscriptionPriceChanged setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.amountOld, this.amountNew, this.amountDiff, this.amountDiffWithoutFee, this.userId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final DonutSubscriptionPriceChanged donutSubscriptionPriceChanged = (DonutSubscriptionPriceChanged)o;
        return Objects.equals(this.amountDiffWithoutFee, donutSubscriptionPriceChanged.amountDiffWithoutFee) && Objects.equals(this.userId, donutSubscriptionPriceChanged.userId) && Objects.equals(this.amountDiff, donutSubscriptionPriceChanged.amountDiff) && Objects.equals(this.amountOld, donutSubscriptionPriceChanged.amountOld) && Objects.equals(this.amountNew, donutSubscriptionPriceChanged.amountNew);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("DonutSubscriptionPriceChanged{");
        sb.append("amountDiffWithoutFee=").append(this.amountDiffWithoutFee);
        sb.append(", userId=").append(this.userId);
        sb.append(", amountDiff=").append(this.amountDiff);
        sb.append(", amountOld=").append(this.amountOld);
        sb.append(", amountNew=").append(this.amountNew);
        sb.append('}');
        return sb.toString();
    }
}
