// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.donut.DonutIsDonQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.donut.DonutGetSubscriptionsQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.donut.DonutGetSubscriptionQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.donut.DonutGetFriendsQueryWithFields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Donut extends AbstractAction
{
    public Donut(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("donut.getFriends")
    public DonutGetFriendsQueryWithFields getFriendsWithFields(final UserActor actor, final Long ownerId, final String... fields) {
        return new DonutGetFriendsQueryWithFields(this.getClient(), actor, ownerId, fields);
    }
    
    @ApiMethod("donut.getSubscription")
    public DonutGetSubscriptionQuery getSubscription(final UserActor actor, final Long ownerId) {
        return new DonutGetSubscriptionQuery(this.getClient(), actor, ownerId);
    }
    
    @ApiMethod("donut.getSubscription")
    public DonutGetSubscriptionQuery getSubscription(final UserActor actor) {
        return new DonutGetSubscriptionQuery(this.getClient(), actor);
    }
    
    @ApiMethod("donut.getSubscriptions")
    public DonutGetSubscriptionsQuery getSubscriptions(final UserActor actor) {
        return new DonutGetSubscriptionsQuery(this.getClient(), actor);
    }
    
    @ApiMethod("donut.isDon")
    public DonutIsDonQuery isDon(final UserActor actor, final Long ownerId) {
        return new DonutIsDonQuery(this.getClient(), actor, ownerId);
    }
    
    @ApiMethod("donut.isDon")
    public DonutIsDonQuery isDon(final UserActor actor) {
        return new DonutIsDonQuery(this.getClient(), actor);
    }
}
