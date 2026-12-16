// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.secure;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;
import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractSecureQueryBuilder;

public class SecureAddAppEventQuery extends AbstractSecureQueryBuilder<SecureAddAppEventQuery, OkResponse>
{
    public SecureAddAppEventQuery(final VkApiClient client, final ServiceActor actor, final Integer activityId) {
        super(client, "secure.addAppEvent", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.activityId(activityId);
    }
    
    public SecureAddAppEventQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "secure.addAppEvent", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    @ApiParam("user_id")
    public SecureAddAppEventQuery userId(final Long value) {
        return ((AbstractQueryBuilder<SecureAddAppEventQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("activity_id")
    public SecureAddAppEventQuery activityId(final Integer value) {
        return ((AbstractQueryBuilder<SecureAddAppEventQuery, R>)this).unsafeParam("activity_id", (int)value);
    }
    
    @ApiParam("value")
    public SecureAddAppEventQuery value(final Integer value) {
        return ((AbstractQueryBuilder<SecureAddAppEventQuery, R>)this).unsafeParam("value", (int)value);
    }
    
    @Override
    protected SecureAddAppEventQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("activity_id", "access_token");
    }
}
