// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.Order;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetOrderByIdResponse implements Validable
{
    @SerializedName("order")
    private Order order;
    
    public Order getOrder() {
        return this.order;
    }
    
    public GetOrderByIdResponse setOrder(final Order order) {
        this.order = order;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.order);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetOrderByIdResponse getOrderByIdResponse = (GetOrderByIdResponse)o;
        return Objects.equals(this.order, getOrderByIdResponse.order);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetOrderByIdResponse{");
        sb.append("order=").append(this.order);
        sb.append('}');
        return sb.toString();
    }
}
