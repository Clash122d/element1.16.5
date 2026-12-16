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

public class DonutMoneyWithdraw implements Validable, CallbackEvent
{
    @SerializedName("amount")
    @Required
    private Number amount;
    @SerializedName("amount_without_fee")
    @Required
    private Number amountWithoutFee;
    
    public Number getAmount() {
        return this.amount;
    }
    
    public DonutMoneyWithdraw setAmount(final Number amount) {
        this.amount = amount;
        return this;
    }
    
    public Number getAmountWithoutFee() {
        return this.amountWithoutFee;
    }
    
    public DonutMoneyWithdraw setAmountWithoutFee(final Number amountWithoutFee) {
        this.amountWithoutFee = amountWithoutFee;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.amount, this.amountWithoutFee);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final DonutMoneyWithdraw donutMoneyWithdraw = (DonutMoneyWithdraw)o;
        return Objects.equals(this.amount, donutMoneyWithdraw.amount) && Objects.equals(this.amountWithoutFee, donutMoneyWithdraw.amountWithoutFee);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("DonutMoneyWithdraw{");
        sb.append("amount=").append(this.amount);
        sb.append(", amountWithoutFee=").append(this.amountWithoutFee);
        sb.append('}');
        return sb.toString();
    }
}
