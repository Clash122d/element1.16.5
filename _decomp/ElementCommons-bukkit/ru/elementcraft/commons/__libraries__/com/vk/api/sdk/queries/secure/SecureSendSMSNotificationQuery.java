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

public class SecureSendSMSNotificationQuery extends AbstractSecureQueryBuilder<SecureSendSMSNotificationQuery, OkResponse>
{
    public SecureSendSMSNotificationQuery(final VkApiClient client, final ServiceActor actor, final Long userId, final String message) {
        super(client, "secure.sendSMSNotification", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.userId(userId);
        this.message(message);
    }
    
    public SecureSendSMSNotificationQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "secure.sendSMSNotification", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    @ApiParam("user_id")
    public SecureSendSMSNotificationQuery userId(final Long value) {
        return ((AbstractQueryBuilder<SecureSendSMSNotificationQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("message")
    public SecureSendSMSNotificationQuery message(final String value) {
        return ((AbstractQueryBuilder<SecureSendSMSNotificationQuery, R>)this).unsafeParam("message", value);
    }
    
    @Override
    protected SecureSendSMSNotificationQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("message", "user_id", "access_token");
    }
}
