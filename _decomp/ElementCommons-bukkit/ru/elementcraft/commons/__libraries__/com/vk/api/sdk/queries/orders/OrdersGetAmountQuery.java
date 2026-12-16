// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.orders;

import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.orders.responses.GetAmountResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class OrdersGetAmountQuery extends AbstractQueryBuilder<OrdersGetAmountQuery, List<GetAmountResponse>>
{
    public OrdersGetAmountQuery(final VkApiClient client, final UserActor actor, final Long userId, final String... votes) {
        super(client, "orders.getAmount", Utils.buildParametrizedType(List.class, GetAmountResponse.class));
        this.accessToken(actor.getAccessToken());
        this.userId(userId);
        this.votes(votes);
    }
    
    public OrdersGetAmountQuery(final VkApiClient client, final UserActor actor, final Long userId, final List<String> votes) {
        super(client, "orders.getAmount", Utils.buildParametrizedType(List.class, GetAmountResponse.class));
        this.accessToken(actor.getAccessToken());
        this.userId(userId);
        this.votes(votes);
    }
    
    public OrdersGetAmountQuery(final VkApiClient client, final UserActor actor) {
        super(client, "orders.getAmount", Utils.buildParametrizedType(List.class, GetAmountResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("user_id")
    public OrdersGetAmountQuery userId(final Long value) {
        return ((AbstractQueryBuilder<OrdersGetAmountQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("votes")
    public OrdersGetAmountQuery votes(final String... value) {
        return ((AbstractQueryBuilder<OrdersGetAmountQuery, R>)this).unsafeParam("votes", value);
    }
    
    @ApiParam("votes")
    public OrdersGetAmountQuery votes(final List<String> value) {
        return ((AbstractQueryBuilder<OrdersGetAmountQuery, R>)this).unsafeParam("votes", value);
    }
    
    @Override
    protected OrdersGetAmountQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("votes", "user_id", "access_token");
    }
}
