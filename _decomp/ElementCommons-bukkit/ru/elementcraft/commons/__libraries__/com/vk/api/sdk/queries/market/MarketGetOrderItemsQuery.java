// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.responses.GetOrderItemsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MarketGetOrderItemsQuery extends AbstractQueryBuilder<MarketGetOrderItemsQuery, GetOrderItemsResponse>
{
    public MarketGetOrderItemsQuery(final VkApiClient client, final GroupActor actor, final Integer orderId) {
        super(client, "market.getOrderItems", GetOrderItemsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.orderId(orderId);
    }
    
    public MarketGetOrderItemsQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "market.getOrderItems", GetOrderItemsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    public MarketGetOrderItemsQuery(final VkApiClient client, final UserActor actor, final Integer orderId) {
        super(client, "market.getOrderItems", GetOrderItemsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.orderId(orderId);
    }
    
    public MarketGetOrderItemsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "market.getOrderItems", GetOrderItemsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("user_id")
    public MarketGetOrderItemsQuery userId(final Long value) {
        return ((AbstractQueryBuilder<MarketGetOrderItemsQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("order_id")
    public MarketGetOrderItemsQuery orderId(final Integer value) {
        return ((AbstractQueryBuilder<MarketGetOrderItemsQuery, R>)this).unsafeParam("order_id", (int)value);
    }
    
    @ApiParam("offset")
    public MarketGetOrderItemsQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<MarketGetOrderItemsQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public MarketGetOrderItemsQuery count(final Integer value) {
        return ((AbstractQueryBuilder<MarketGetOrderItemsQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @Override
    protected MarketGetOrderItemsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("order_id", "access_token");
    }
}
