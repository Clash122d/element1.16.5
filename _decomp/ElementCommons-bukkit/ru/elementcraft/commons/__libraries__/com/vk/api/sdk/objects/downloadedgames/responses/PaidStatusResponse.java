// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.downloadedgames.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class PaidStatusResponse implements Validable
{
    @SerializedName("is_paid")
    @Required
    private Boolean isPaid;
    
    public Boolean getIsPaid() {
        return this.isPaid;
    }
    
    public PaidStatusResponse setIsPaid(final Boolean isPaid) {
        this.isPaid = isPaid;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.isPaid);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PaidStatusResponse paidStatusResponse = (PaidStatusResponse)o;
        return Objects.equals(this.isPaid, paidStatusResponse.isPaid);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("PaidStatusResponse{");
        sb.append("isPaid=").append(this.isPaid);
        sb.append('}');
        return sb.toString();
    }
}
