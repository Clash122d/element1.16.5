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

public class DonutSubscriptionCreate implements Validable, CallbackEvent
{
    @SerializedName("amount")
    @Required
    private Integer amount;
    @SerializedName("amount_without_fee")
    @Required
    private Number amountWithoutFee;
    @SerializedName("user_id")
    private Long userId;
    
    public Integer getAmount() {
        return this.amount;
    }
    
    public DonutSubscriptionCreate setAmount(final Integer amount) {
        this.amount = amount;
        return this;
    }
    
    public Number getAmountWithoutFee() {
        return this.amountWithoutFee;
    }
    
    public DonutSubscriptionCreate setAmountWithoutFee(final Number amountWithoutFee) {
        this.amountWithoutFee = amountWithoutFee;
        return this;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public DonutSubscriptionCreate setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.amount, this.userId, this.amountWithoutFee);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final DonutSubscriptionCreate donutSubscriptionCreate = (DonutSubscriptionCreate)o;
        return Objects.equals(this.amount, donutSubscriptionCreate.amount) && Objects.equals(this.userId, donutSubscriptionCreate.userId) && Objects.equals(this.amountWithoutFee, donutSubscriptionCreate.amountWithoutFee);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("DonutSubscriptionCreate{");
        sb.append("amount=").append(this.amount);
        sb.append(", userId=").append(this.userId);
        sb.append(", amountWithoutFee=").append(this.amountWithoutFee);
        sb.append('}');
        return sb.toString();
    }
}
