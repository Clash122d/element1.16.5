// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.notifications.NotificationsSendMessageQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.notifications.NotificationsMarkAsViewedQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.notifications.NotificationsGetQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Notifications extends AbstractAction
{
    public Notifications(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("notifications.get")
    public NotificationsGetQuery get(final UserActor actor) {
        return new NotificationsGetQuery(this.getClient(), actor);
    }
    
    @ApiMethod("notifications.markAsViewed")
    public NotificationsMarkAsViewedQuery markAsViewed(final UserActor actor) {
        return new NotificationsMarkAsViewedQuery(this.getClient(), actor);
    }
    
    @ApiMethod("notifications.sendMessage")
    public NotificationsSendMessageQuery sendMessage(final ServiceActor actor, final String message, final Long... userIds) {
        return new NotificationsSendMessageQuery(this.getClient(), actor, message, userIds);
    }
    
    @ApiMethod("notifications.sendMessage")
    public NotificationsSendMessageQuery sendMessage(final ServiceActor actor, final String message, final List<Long> userIds) {
        return new NotificationsSendMessageQuery(this.getClient(), actor, message, userIds);
    }
    
    @ApiMethod("notifications.sendMessage")
    public NotificationsSendMessageQuery sendMessage(final ServiceActor actor) {
        return new NotificationsSendMessageQuery(this.getClient(), actor);
    }
}
