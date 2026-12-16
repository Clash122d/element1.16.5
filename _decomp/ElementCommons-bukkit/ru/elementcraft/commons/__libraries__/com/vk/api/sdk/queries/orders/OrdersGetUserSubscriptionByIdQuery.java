// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.orders;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.orders.responses.GetUserSubscriptionByIdResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class OrdersGetUserSubscriptionByIdQuery extends AbstractQueryBuilder<OrdersGetUserSubscriptionByIdQuery, GetUserSubscriptionByIdResponse>
{
    public OrdersGetUserSubscriptionByIdQuery(final VkApiClient client, final ServiceActor actor, final Long userId, final Integer subscriptionId) {
        super(client, "orders.getUserSubscriptionById", GetUserSubscriptionByIdResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.userId(userId);
        this.subscriptionId(subscriptionId);
    }
    
    public OrdersGetUserSubscriptionByIdQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "orders.getUserSubscriptionById", GetUserSubscriptionByIdResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    @ApiParam("user_id")
    public OrdersGetUserSubscriptionByIdQuery userId(final Long value) {
        return ((AbstractQueryBuilder<OrdersGetUserSubscriptionByIdQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("subscription_id")
    public OrdersGetUserSubscriptionByIdQuery subscriptionId(final Integer value) {
        return ((AbstractQueryBuilder<OrdersGetUserSubscriptionByIdQuery, R>)this).unsafeParam("subscription_id", (int)value);
    }
    
    @Override
    protected OrdersGetUserSubscriptionByIdQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("subscription_id", "user_id", "access_token");
    }
}
