// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.notifications;

import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.notifications.SendMessageSendingMode;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.notifications.responses.SendMessageResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class NotificationsSendMessageQuery extends AbstractQueryBuilder<NotificationsSendMessageQuery, List<SendMessageResponse>>
{
    public NotificationsSendMessageQuery(final VkApiClient client, final ServiceActor actor, final String message, final Long... userIds) {
        super(client, "notifications.sendMessage", Utils.buildParametrizedType(List.class, SendMessageResponse.class));
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.message(message);
        this.userIds(userIds);
    }
    
    public NotificationsSendMessageQuery(final VkApiClient client, final ServiceActor actor, final String message, final List<Long> userIds) {
        super(client, "notifications.sendMessage", Utils.buildParametrizedType(List.class, SendMessageResponse.class));
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.message(message);
        this.userIds(userIds);
    }
    
    public NotificationsSendMessageQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "notifications.sendMessage", Utils.buildParametrizedType(List.class, SendMessageResponse.class));
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    @ApiParam("message")
    public NotificationsSendMessageQuery message(final String value) {
        return ((AbstractQueryBuilder<NotificationsSendMessageQuery, R>)this).unsafeParam("message", value);
    }
    
    @ApiParam("fragment")
    public NotificationsSendMessageQuery fragment(final String value) {
        return ((AbstractQueryBuilder<NotificationsSendMessageQuery, R>)this).unsafeParam("fragment", value);
    }
    
    @ApiParam("group_id")
    public NotificationsSendMessageQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<NotificationsSendMessageQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("random_id")
    public NotificationsSendMessageQuery randomId(final Integer value) {
        return ((AbstractQueryBuilder<NotificationsSendMessageQuery, R>)this).unsafeParam("random_id", (int)value);
    }
    
    @ApiParam("sending_mode")
    public NotificationsSendMessageQuery sendingMode(final SendMessageSendingMode value) {
        return ((AbstractQueryBuilder<NotificationsSendMessageQuery, R>)this).unsafeParam("sending_mode", (EnumParam)value);
    }
    
    @ApiParam("user_ids")
    public NotificationsSendMessageQuery userIds(final Long... value) {
        return ((AbstractQueryBuilder<NotificationsSendMessageQuery, R>)this).unsafeParam("user_ids", value);
    }
    
    @ApiParam("user_ids")
    public NotificationsSendMessageQuery userIds(final List<Long> value) {
        return ((AbstractQueryBuilder<NotificationsSendMessageQuery, R>)this).unsafeParam("user_ids", value);
    }
    
    @Override
    protected NotificationsSendMessageQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("user_ids", "message", "access_token");
    }
}
