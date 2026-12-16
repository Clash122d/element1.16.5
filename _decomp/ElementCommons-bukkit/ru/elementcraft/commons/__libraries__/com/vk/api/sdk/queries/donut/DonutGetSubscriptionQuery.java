// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.donut;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.donut.responses.GetSubscriptionResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class DonutGetSubscriptionQuery extends AbstractQueryBuilder<DonutGetSubscriptionQuery, GetSubscriptionResponse>
{
    public DonutGetSubscriptionQuery(final VkApiClient client, final UserActor actor, final Long ownerId) {
        super(client, "donut.getSubscription", GetSubscriptionResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
    }
    
    public DonutGetSubscriptionQuery(final VkApiClient client, final UserActor actor) {
        super(client, "donut.getSubscription", GetSubscriptionResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public DonutGetSubscriptionQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<DonutGetSubscriptionQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @Override
    protected DonutGetSubscriptionQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("owner_id", "access_token");
    }
}
