// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.orders.OrdersGetUserSubscriptionsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.orders.OrdersGetUserSubscriptionByIdQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.orders.OrdersGetByIdQuery;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.orders.OrdersGetAmountQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.orders.OrdersGetQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.orders.OrdersChangeStateQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.orders.ChangeStateAction;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.orders.OrdersCancelSubscriptionQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Orders extends AbstractAction
{
    public Orders(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("orders.cancelSubscription")
    public OrdersCancelSubscriptionQuery cancelSubscription(final ServiceActor actor, final Long userId, final Integer subscriptionId) {
        return new OrdersCancelSubscriptionQuery(this.getClient(), actor, userId, subscriptionId);
    }
    
    @ApiMethod("orders.cancelSubscription")
    public OrdersCancelSubscriptionQuery cancelSubscription(final ServiceActor actor) {
        return new OrdersCancelSubscriptionQuery(this.getClient(), actor);
    }
    
    @ApiMethod("orders.changeState")
    public OrdersChangeStateQuery changeState(final ServiceActor actor, final Integer orderId, final ChangeStateAction action) {
        return new OrdersChangeStateQuery(this.getClient(), actor, orderId, action);
    }
    
    @ApiMethod("orders.changeState")
    public OrdersChangeStateQuery changeState(final ServiceActor actor) {
        return new OrdersChangeStateQuery(this.getClient(), actor);
    }
    
    @ApiMethod("orders.get")
    public OrdersGetQuery get(final ServiceActor actor) {
        return new OrdersGetQuery(this.getClient(), actor);
    }
    
    @ApiMethod("orders.getAmount")
    public OrdersGetAmountQuery getAmount(final UserActor actor, final Long userId, final String... votes) {
        return new OrdersGetAmountQuery(this.getClient(), actor, userId, votes);
    }
    
    @ApiMethod("orders.getAmount")
    public OrdersGetAmountQuery getAmount(final UserActor actor, final Long userId, final List<String> votes) {
        return new OrdersGetAmountQuery(this.getClient(), actor, userId, votes);
    }
    
    @ApiMethod("orders.getAmount")
    public OrdersGetAmountQuery getAmount(final UserActor actor) {
        return new OrdersGetAmountQuery(this.getClient(), actor);
    }
    
    @ApiMethod("orders.getById")
    public OrdersGetByIdQuery getById(final ServiceActor actor) {
        return new OrdersGetByIdQuery(this.getClient(), actor);
    }
    
    @ApiMethod("orders.getUserSubscriptionById")
    public OrdersGetUserSubscriptionByIdQuery getUserSubscriptionById(final ServiceActor actor, final Long userId, final Integer subscriptionId) {
        return new OrdersGetUserSubscriptionByIdQuery(this.getClient(), actor, userId, subscriptionId);
    }
    
    @ApiMethod("orders.getUserSubscriptionById")
    public OrdersGetUserSubscriptionByIdQuery getUserSubscriptionById(final ServiceActor actor) {
        return new OrdersGetUserSubscriptionByIdQuery(this.getClient(), actor);
    }
    
    @ApiMethod("orders.getUserSubscriptions")
    public OrdersGetUserSubscriptionsQuery getUserSubscriptions(final ServiceActor actor, final Long userId) {
        return new OrdersGetUserSubscriptionsQuery(this.getClient(), actor, userId);
    }
    
    @ApiMethod("orders.getUserSubscriptions")
    public OrdersGetUserSubscriptionsQuery getUserSubscriptions(final ServiceActor actor) {
        return new OrdersGetUserSubscriptionsQuery(this.getClient(), actor);
    }
}
