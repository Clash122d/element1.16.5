// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class AddPropertyVariantResponse implements Validable
{
    @SerializedName("variant_id")
    @Required
    private Integer variantId;
    
    public Integer getVariantId() {
        return this.variantId;
    }
    
    public AddPropertyVariantResponse setVariantId(final Integer variantId) {
        this.variantId = variantId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.variantId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final AddPropertyVariantResponse addPropertyVariantResponse = (AddPropertyVariantResponse)o;
        return Objects.equals(this.variantId, addPropertyVariantResponse.variantId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("AddPropertyVariantResponse{");
        sb.append("variantId=").append(this.variantId);
        sb.append('}');
        return sb.toString();
    }
}
