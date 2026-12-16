// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.apps;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps.responses.IsNotificationsAllowedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AppsIsNotificationsAllowedQuery extends AbstractQueryBuilder<AppsIsNotificationsAllowedQuery, IsNotificationsAllowedResponse>
{
    public AppsIsNotificationsAllowedQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "apps.isNotificationsAllowed", IsNotificationsAllowedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public AppsIsNotificationsAllowedQuery(final VkApiClient client, final UserActor actor) {
        super(client, "apps.isNotificationsAllowed", IsNotificationsAllowedResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("user_id")
    public AppsIsNotificationsAllowedQuery userId(final Long value) {
        return ((AbstractQueryBuilder<AppsIsNotificationsAllowedQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @Override
    protected AppsIsNotificationsAllowedQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
