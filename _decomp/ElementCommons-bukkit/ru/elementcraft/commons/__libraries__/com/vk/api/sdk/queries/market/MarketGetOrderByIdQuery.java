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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.responses.GetOrderByIdResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MarketGetOrderByIdQuery extends AbstractQueryBuilder<MarketGetOrderByIdQuery, GetOrderByIdResponse>
{
    public MarketGetOrderByIdQuery(final VkApiClient client, final GroupActor actor, final Integer orderId) {
        super(client, "market.getOrderById", GetOrderByIdResponse.class);
        this.accessToken(actor.getAccessToken());
        this.orderId(orderId);
    }
    
    public MarketGetOrderByIdQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "market.getOrderById", GetOrderByIdResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    public MarketGetOrderByIdQuery(final VkApiClient client, final UserActor actor, final Integer orderId) {
        super(client, "market.getOrderById", GetOrderByIdResponse.class);
        this.accessToken(actor.getAccessToken());
        this.orderId(orderId);
    }
    
    public MarketGetOrderByIdQuery(final VkApiClient client, final UserActor actor) {
        super(client, "market.getOrderById", GetOrderByIdResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("user_id")
    public MarketGetOrderByIdQuery userId(final Long value) {
        return ((AbstractQueryBuilder<MarketGetOrderByIdQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("order_id")
    public MarketGetOrderByIdQuery orderId(final Integer value) {
        return ((AbstractQueryBuilder<MarketGetOrderByIdQuery, R>)this).unsafeParam("order_id", (int)value);
    }
    
    @ApiParam("extended")
    public MarketGetOrderByIdQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<MarketGetOrderByIdQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @Override
    protected MarketGetOrderByIdQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("order_id", "access_token");
    }
}
