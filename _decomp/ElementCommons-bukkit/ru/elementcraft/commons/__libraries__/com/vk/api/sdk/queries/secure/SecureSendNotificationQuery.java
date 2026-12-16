// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.secure;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;
import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractSecureQueryBuilder;

public class SecureSendNotificationQuery extends AbstractSecureQueryBuilder<SecureSendNotificationQuery, List<Long>>
{
    public SecureSendNotificationQuery(final VkApiClient client, final ServiceActor actor, final String message) {
        super(client, "secure.sendNotification", Utils.buildParametrizedType(List.class, Long.class));
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.message(message);
    }
    
    public SecureSendNotificationQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "secure.sendNotification", Utils.buildParametrizedType(List.class, Long.class));
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    @ApiParam("user_id")
    public SecureSendNotificationQuery userId(final Long value) {
        return ((AbstractQueryBuilder<SecureSendNotificationQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("message")
    public SecureSendNotificationQuery message(final String value) {
        return ((AbstractQueryBuilder<SecureSendNotificationQuery, R>)this).unsafeParam("message", value);
    }
    
    @ApiParam("notification_id")
    public SecureSendNotificationQuery notificationId(final Integer value) {
        return ((AbstractQueryBuilder<SecureSendNotificationQuery, R>)this).unsafeParam("notification_id", (int)value);
    }
    
    @ApiParam("promo_id")
    public SecureSendNotificationQuery promoId(final Integer value) {
        return ((AbstractQueryBuilder<SecureSendNotificationQuery, R>)this).unsafeParam("promo_id", (int)value);
    }
    
    @ApiParam("user_ids")
    public SecureSendNotificationQuery userIds(final Long... value) {
        return ((AbstractQueryBuilder<SecureSendNotificationQuery, R>)this).unsafeParam("user_ids", value);
    }
    
    @ApiParam("user_ids")
    public SecureSendNotificationQuery userIds(final List<Long> value) {
        return ((AbstractQueryBuilder<SecureSendNotificationQuery, R>)this).unsafeParam("user_ids", value);
    }
    
    @Override
    protected SecureSendNotificationQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("message", "access_token");
    }
}
