// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class AddResponse implements Validable
{
    @SerializedName("market_item_id")
    @Required
    private Integer marketItemId;
    
    public Integer getMarketItemId() {
        return this.marketItemId;
    }
    
    public AddResponse setMarketItemId(final Integer marketItemId) {
        this.marketItemId = marketItemId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.marketItemId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final AddResponse addResponse = (AddResponse)o;
        return Objects.equals(this.marketItemId, addResponse.marketItemId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("AddResponse{");
        sb.append("marketItemId=").append(this.marketItemId);
        sb.append('}');
        return sb.toString();
    }
}
