// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class AddPropertyResponse implements Validable
{
    @SerializedName("property_id")
    @Required
    private Integer propertyId;
    
    public Integer getPropertyId() {
        return this.propertyId;
    }
    
    public AddPropertyResponse setPropertyId(final Integer propertyId) {
        this.propertyId = propertyId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.propertyId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final AddPropertyResponse addPropertyResponse = (AddPropertyResponse)o;
        return Objects.equals(this.propertyId, addPropertyResponse.propertyId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("AddPropertyResponse{");
        sb.append("propertyId=").append(this.propertyId);
        sb.append('}');
        return sb.toString();
    }
}
