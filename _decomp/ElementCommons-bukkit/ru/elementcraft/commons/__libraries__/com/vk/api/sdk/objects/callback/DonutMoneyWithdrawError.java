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

public class DonutMoneyWithdrawError implements Validable, CallbackEvent
{
    @SerializedName("reason")
    @Required
    private String reason;
    
    public String getReason() {
        return this.reason;
    }
    
    public DonutMoneyWithdrawError setReason(final String reason) {
        this.reason = reason;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.reason);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final DonutMoneyWithdrawError donutMoneyWithdrawError = (DonutMoneyWithdrawError)o;
        return Objects.equals(this.reason, donutMoneyWithdrawError.reason);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("DonutMoneyWithdrawError{");
        sb.append("reason='").append(this.reason).append("'");
        sb.append('}');
        return sb.toString();
    }
}
