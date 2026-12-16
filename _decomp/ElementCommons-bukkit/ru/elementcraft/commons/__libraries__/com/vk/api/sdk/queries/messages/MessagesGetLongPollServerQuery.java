// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses.GetLongPollServerResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesGetLongPollServerQuery extends AbstractQueryBuilder<MessagesGetLongPollServerQuery, GetLongPollServerResponse>
{
    public MessagesGetLongPollServerQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "messages.getLongPollServer", GetLongPollServerResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public MessagesGetLongPollServerQuery(final VkApiClient client, final UserActor actor) {
        super(client, "messages.getLongPollServer", GetLongPollServerResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("need_pts")
    public MessagesGetLongPollServerQuery needPts(final Boolean value) {
        return ((AbstractQueryBuilder<MessagesGetLongPollServerQuery, R>)this).unsafeParam("need_pts", (boolean)value);
    }
    
    @ApiParam("group_id")
    public MessagesGetLongPollServerQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<MessagesGetLongPollServerQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("lp_version")
    public MessagesGetLongPollServerQuery lpVersion(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetLongPollServerQuery, R>)this).unsafeParam("lp_version", (int)value);
    }
    
    @Override
    protected MessagesGetLongPollServerQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
