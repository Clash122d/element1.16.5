// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.donut;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class DonatorSubscriptionInfo implements Validable
{
    @SerializedName("amount")
    @Required
    private Integer amount;
    @SerializedName("next_payment_date")
    @Required
    private Integer nextPaymentDate;
    @SerializedName("owner_id")
    @Required
    private Long ownerId;
    @SerializedName("status")
    @Required
    private DonatorSubscriptionInfoStatus status;
    
    public Integer getAmount() {
        return this.amount;
    }
    
    public DonatorSubscriptionInfo setAmount(final Integer amount) {
        this.amount = amount;
        return this;
    }
    
    public Integer getNextPaymentDate() {
        return this.nextPaymentDate;
    }
    
    public DonatorSubscriptionInfo setNextPaymentDate(final Integer nextPaymentDate) {
        this.nextPaymentDate = nextPaymentDate;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public DonatorSubscriptionInfo setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public DonatorSubscriptionInfoStatus getStatus() {
        return this.status;
    }
    
    public DonatorSubscriptionInfo setStatus(final DonatorSubscriptionInfoStatus status) {
        this.status = status;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.amount, this.nextPaymentDate, this.ownerId, this.status);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final DonatorSubscriptionInfo donatorSubscriptionInfo = (DonatorSubscriptionInfo)o;
        return Objects.equals(this.amount, donatorSubscriptionInfo.amount) && Objects.equals(this.ownerId, donatorSubscriptionInfo.ownerId) && Objects.equals(this.nextPaymentDate, donatorSubscriptionInfo.nextPaymentDate) && Objects.equals(this.status, donatorSubscriptionInfo.status);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("DonatorSubscriptionInfo{");
        sb.append("amount=").append(this.amount);
        sb.append(", ownerId=").append(this.ownerId);
        sb.append(", nextPaymentDate=").append(this.nextPaymentDate);
        sb.append(", status='").append(this.status).append("'");
        sb.append('}');
        return sb.toString();
    }
}
