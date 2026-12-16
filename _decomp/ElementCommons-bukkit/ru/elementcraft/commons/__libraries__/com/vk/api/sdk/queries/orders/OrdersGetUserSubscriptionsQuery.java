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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.orders.responses.GetUserSubscriptionsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class OrdersGetUserSubscriptionsQuery extends AbstractQueryBuilder<OrdersGetUserSubscriptionsQuery, GetUserSubscriptionsResponse>
{
    public OrdersGetUserSubscriptionsQuery(final VkApiClient client, final ServiceActor actor, final Long userId) {
        super(client, "orders.getUserSubscriptions", GetUserSubscriptionsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.userId(userId);
    }
    
    public OrdersGetUserSubscriptionsQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "orders.getUserSubscriptions", GetUserSubscriptionsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    @ApiParam("user_id")
    public OrdersGetUserSubscriptionsQuery userId(final Long value) {
        return ((AbstractQueryBuilder<OrdersGetUserSubscriptionsQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @Override
    protected OrdersGetUserSubscriptionsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("user_id", "access_token");
    }
}
