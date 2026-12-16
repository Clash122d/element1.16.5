// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.orders;

import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.orders.responses.GetByIdResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class OrdersGetByIdQuery extends AbstractQueryBuilder<OrdersGetByIdQuery, List<GetByIdResponse>>
{
    public OrdersGetByIdQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "orders.getById", Utils.buildParametrizedType(List.class, GetByIdResponse.class));
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    @ApiParam("order_id")
    public OrdersGetByIdQuery orderId(final Integer value) {
        return ((AbstractQueryBuilder<OrdersGetByIdQuery, R>)this).unsafeParam("order_id", (int)value);
    }
    
    @ApiParam("test_mode")
    public OrdersGetByIdQuery testMode(final Boolean value) {
        return ((AbstractQueryBuilder<OrdersGetByIdQuery, R>)this).unsafeParam("test_mode", (boolean)value);
    }
    
    @ApiParam("order_ids")
    public OrdersGetByIdQuery orderIds(final Integer... value) {
        return ((AbstractQueryBuilder<OrdersGetByIdQuery, R>)this).unsafeParam("order_ids", value);
    }
    
    @ApiParam("order_ids")
    public OrdersGetByIdQuery orderIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<OrdersGetByIdQuery, R>)this).unsafeParam("order_ids", value);
    }
    
    @Override
    protected OrdersGetByIdQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
