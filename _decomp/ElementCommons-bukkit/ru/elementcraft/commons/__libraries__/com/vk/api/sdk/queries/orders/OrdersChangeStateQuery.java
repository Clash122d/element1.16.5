// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.orders;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.orders.ChangeStateAction;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class OrdersChangeStateQuery extends AbstractQueryBuilder<OrdersChangeStateQuery, String>
{
    public OrdersChangeStateQuery(final VkApiClient client, final ServiceActor actor, final Integer orderId, final ChangeStateAction action) {
        super(client, "orders.changeState", String.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.orderId(orderId);
        this.action(action);
    }
    
    public OrdersChangeStateQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "orders.changeState", String.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    @ApiParam("order_id")
    public OrdersChangeStateQuery orderId(final Integer value) {
        return ((AbstractQueryBuilder<OrdersChangeStateQuery, R>)this).unsafeParam("order_id", (int)value);
    }
    
    @ApiParam("action")
    public OrdersChangeStateQuery action(final ChangeStateAction value) {
        return ((AbstractQueryBuilder<OrdersChangeStateQuery, R>)this).unsafeParam("action", (EnumParam)value);
    }
    
    @ApiParam("app_order_id")
    public OrdersChangeStateQuery appOrderId(final Integer value) {
        return ((AbstractQueryBuilder<OrdersChangeStateQuery, R>)this).unsafeParam("app_order_id", (int)value);
    }
    
    @ApiParam("test_mode")
    public OrdersChangeStateQuery testMode(final Boolean value) {
        return ((AbstractQueryBuilder<OrdersChangeStateQuery, R>)this).unsafeParam("test_mode", (boolean)value);
    }
    
    @Override
    protected OrdersChangeStateQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("action", "order_id", "access_token");
    }
}
