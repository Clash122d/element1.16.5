// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.orders;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Amount implements Validable
{
    @SerializedName("amounts")
    private List<AmountItem> amounts;
    @SerializedName("currency")
    private String currency;
    
    public List<AmountItem> getAmounts() {
        return this.amounts;
    }
    
    public Amount setAmounts(final List<AmountItem> amounts) {
        this.amounts = amounts;
        return this;
    }
    
    public String getCurrency() {
        return this.currency;
    }
    
    public Amount setCurrency(final String currency) {
        this.currency = currency;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.amounts, this.currency);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Amount amount = (Amount)o;
        return Objects.equals(this.amounts, amount.amounts) && Objects.equals(this.currency, amount.currency);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Amount{");
        sb.append("amounts=").append(this.amounts);
        sb.append(", currency='").append(this.currency).append("'");
        sb.append('}');
        return sb.toString();
    }
}
