// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.orders;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class AmountItem implements Validable
{
    @SerializedName("amount")
    private Number amount;
    @SerializedName("description")
    private String description;
    @SerializedName("votes")
    private String votes;
    
    public Number getAmount() {
        return this.amount;
    }
    
    public AmountItem setAmount(final Number amount) {
        this.amount = amount;
        return this;
    }
    
    public String getDescription() {
        return this.description;
    }
    
    public AmountItem setDescription(final String description) {
        this.description = description;
        return this;
    }
    
    public String getVotes() {
        return this.votes;
    }
    
    public AmountItem setVotes(final String votes) {
        this.votes = votes;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.amount, this.description, this.votes);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final AmountItem amountItem = (AmountItem)o;
        return Objects.equals(this.amount, amountItem.amount) && Objects.equals(this.description, amountItem.description) && Objects.equals(this.votes, amountItem.votes);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("AmountItem{");
        sb.append("amount=").append(this.amount);
        sb.append(", description='").append(this.description).append("'");
        sb.append(", votes='").append(this.votes).append("'");
        sb.append('}');
        return sb.toString();
    }
}
