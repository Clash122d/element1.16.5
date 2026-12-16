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

public class VkpayTransaction implements Validable, CallbackEvent
{
    @SerializedName("amount")
    @Required
    private Integer amount;
    @SerializedName("date")
    @Required
    private Integer date;
    @SerializedName("description")
    @Required
    private String description;
    @SerializedName("from_id")
    @Required
    private Long fromId;
    @SerializedName("payload")
    private String payload;
    
    public Integer getAmount() {
        return this.amount;
    }
    
    public VkpayTransaction setAmount(final Integer amount) {
        this.amount = amount;
        return this;
    }
    
    public Integer getDate() {
        return this.date;
    }
    
    public VkpayTransaction setDate(final Integer date) {
        this.date = date;
        return this;
    }
    
    public String getDescription() {
        return this.description;
    }
    
    public VkpayTransaction setDescription(final String description) {
        this.description = description;
        return this;
    }
    
    public Long getFromId() {
        return this.fromId;
    }
    
    public VkpayTransaction setFromId(final Long fromId) {
        this.fromId = fromId;
        return this;
    }
    
    public String getPayload() {
        return this.payload;
    }
    
    public VkpayTransaction setPayload(final String payload) {
        this.payload = payload;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.amount, this.payload, this.description, this.fromId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final VkpayTransaction vkpayTransaction = (VkpayTransaction)o;
        return Objects.equals(this.date, vkpayTransaction.date) && Objects.equals(this.amount, vkpayTransaction.amount) && Objects.equals(this.fromId, vkpayTransaction.fromId) && Objects.equals(this.payload, vkpayTransaction.payload) && Objects.equals(this.description, vkpayTransaction.description);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("VkpayTransaction{");
        sb.append("date=").append(this.date);
        sb.append(", amount=").append(this.amount);
        sb.append(", fromId=").append(this.fromId);
        sb.append(", payload='").append(this.payload).append("'");
        sb.append(", description='").append(this.description).append("'");
        sb.append('}');
        return sb.toString();
    }
}
