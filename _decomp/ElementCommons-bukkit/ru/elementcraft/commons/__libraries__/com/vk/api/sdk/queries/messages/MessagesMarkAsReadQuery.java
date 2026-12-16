// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesMarkAsReadQuery extends AbstractQueryBuilder<MessagesMarkAsReadQuery, OkResponse>
{
    public MessagesMarkAsReadQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "messages.markAsRead", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public MessagesMarkAsReadQuery(final VkApiClient client, final UserActor actor) {
        super(client, "messages.markAsRead", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("peer_id")
    public MessagesMarkAsReadQuery peerId(final Long value) {
        return ((AbstractQueryBuilder<MessagesMarkAsReadQuery, R>)this).unsafeParam("peer_id", value);
    }
    
    @ApiParam("start_message_id")
    public MessagesMarkAsReadQuery startMessageId(final Integer value) {
        return ((AbstractQueryBuilder<MessagesMarkAsReadQuery, R>)this).unsafeParam("start_message_id", (int)value);
    }
    
    @ApiParam("group_id")
    public MessagesMarkAsReadQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<MessagesMarkAsReadQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("mark_conversation_as_read")
    public MessagesMarkAsReadQuery markConversationAsRead(final Boolean value) {
        return ((AbstractQueryBuilder<MessagesMarkAsReadQuery, R>)this).unsafeParam("mark_conversation_as_read", (boolean)value);
    }
    
    @ApiParam("up_to_cmid")
    public MessagesMarkAsReadQuery upToCmid(final Integer value) {
        return ((AbstractQueryBuilder<MessagesMarkAsReadQuery, R>)this).unsafeParam("up_to_cmid", (int)value);
    }
    
    @ApiParam("message_ids")
    public MessagesMarkAsReadQuery messageIds(final Integer... value) {
        return ((AbstractQueryBuilder<MessagesMarkAsReadQuery, R>)this).unsafeParam("message_ids", value);
    }
    
    @ApiParam("message_ids")
    public MessagesMarkAsReadQuery messageIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<MessagesMarkAsReadQuery, R>)this).unsafeParam("message_ids", value);
    }
    
    @Override
    protected MessagesMarkAsReadQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
