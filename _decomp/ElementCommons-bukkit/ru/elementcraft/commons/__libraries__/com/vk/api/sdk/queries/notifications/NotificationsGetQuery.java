// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.notifications;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.notifications.responses.GetResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class NotificationsGetQuery extends AbstractQueryBuilder<NotificationsGetQuery, GetResponse>
{
    public NotificationsGetQuery(final VkApiClient client, final UserActor actor) {
        super(client, "notifications.get", GetResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("count")
    public NotificationsGetQuery count(final Integer value) {
        return ((AbstractQueryBuilder<NotificationsGetQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("start_from")
    public NotificationsGetQuery startFrom(final String value) {
        return ((AbstractQueryBuilder<NotificationsGetQuery, R>)this).unsafeParam("start_from", value);
    }
    
    @ApiParam("start_time")
    public NotificationsGetQuery startTime(final Integer value) {
        return ((AbstractQueryBuilder<NotificationsGetQuery, R>)this).unsafeParam("start_time", (int)value);
    }
    
    @ApiParam("end_time")
    public NotificationsGetQuery endTime(final Integer value) {
        return ((AbstractQueryBuilder<NotificationsGetQuery, R>)this).unsafeParam("end_time", (int)value);
    }
    
    @ApiParam("filters")
    public NotificationsGetQuery filters(final String... value) {
        return ((AbstractQueryBuilder<NotificationsGetQuery, R>)this).unsafeParam("filters", value);
    }
    
    @ApiParam("filters")
    public NotificationsGetQuery filters(final List<String> value) {
        return ((AbstractQueryBuilder<NotificationsGetQuery, R>)this).unsafeParam("filters", value);
    }
    
    @Override
    protected NotificationsGetQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
