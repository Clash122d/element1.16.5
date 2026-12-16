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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesMarkAsAnsweredConversationQuery extends AbstractQueryBuilder<MessagesMarkAsAnsweredConversationQuery, OkResponse>
{
    public MessagesMarkAsAnsweredConversationQuery(final VkApiClient client, final GroupActor actor, final Long peerId) {
        super(client, "messages.markAsAnsweredConversation", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.peerId(peerId);
    }
    
    public MessagesMarkAsAnsweredConversationQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "messages.markAsAnsweredConversation", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public MessagesMarkAsAnsweredConversationQuery(final VkApiClient client, final UserActor actor, final Long peerId) {
        super(client, "messages.markAsAnsweredConversation", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.peerId(peerId);
    }
    
    public MessagesMarkAsAnsweredConversationQuery(final VkApiClient client, final UserActor actor) {
        super(client, "messages.markAsAnsweredConversation", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("peer_id")
    public MessagesMarkAsAnsweredConversationQuery peerId(final Long value) {
        return ((AbstractQueryBuilder<MessagesMarkAsAnsweredConversationQuery, R>)this).unsafeParam("peer_id", value);
    }
    
    @ApiParam("answered")
    public MessagesMarkAsAnsweredConversationQuery answered(final Boolean value) {
        return ((AbstractQueryBuilder<MessagesMarkAsAnsweredConversationQuery, R>)this).unsafeParam("answered", (boolean)value);
    }
    
    @ApiParam("group_id")
    public MessagesMarkAsAnsweredConversationQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<MessagesMarkAsAnsweredConversationQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @Override
    protected MessagesMarkAsAnsweredConversationQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("peer_id", "access_token");
    }
}
