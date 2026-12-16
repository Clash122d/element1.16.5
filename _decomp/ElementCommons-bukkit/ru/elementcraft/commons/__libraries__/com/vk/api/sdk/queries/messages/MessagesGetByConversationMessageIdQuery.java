// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.util.List;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses.GetByConversationMessageIdResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesGetByConversationMessageIdQuery extends AbstractQueryBuilder<MessagesGetByConversationMessageIdQuery, GetByConversationMessageIdResponse>
{
    public MessagesGetByConversationMessageIdQuery(final VkApiClient client, final GroupActor actor, final Long peerId, final Integer... conversationMessageIds) {
        super(client, "messages.getByConversationMessageId", GetByConversationMessageIdResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.peerId(peerId);
        this.conversationMessageIds(conversationMessageIds);
    }
    
    public MessagesGetByConversationMessageIdQuery(final VkApiClient client, final GroupActor actor, final Long peerId, final List<Integer> conversationMessageIds) {
        super(client, "messages.getByConversationMessageId", GetByConversationMessageIdResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.peerId(peerId);
        this.conversationMessageIds(conversationMessageIds);
    }
    
    public MessagesGetByConversationMessageIdQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "messages.getByConversationMessageId", GetByConversationMessageIdResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public MessagesGetByConversationMessageIdQuery(final VkApiClient client, final UserActor actor, final Long peerId, final Integer... conversationMessageIds) {
        super(client, "messages.getByConversationMessageId", GetByConversationMessageIdResponse.class);
        this.accessToken(actor.getAccessToken());
        this.peerId(peerId);
        this.conversationMessageIds(conversationMessageIds);
    }
    
    public MessagesGetByConversationMessageIdQuery(final VkApiClient client, final UserActor actor, final Long peerId, final List<Integer> conversationMessageIds) {
        super(client, "messages.getByConversationMessageId", GetByConversationMessageIdResponse.class);
        this.accessToken(actor.getAccessToken());
        this.peerId(peerId);
        this.conversationMessageIds(conversationMessageIds);
    }
    
    public MessagesGetByConversationMessageIdQuery(final VkApiClient client, final UserActor actor) {
        super(client, "messages.getByConversationMessageId", GetByConversationMessageIdResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("peer_id")
    public MessagesGetByConversationMessageIdQuery peerId(final Long value) {
        return ((AbstractQueryBuilder<MessagesGetByConversationMessageIdQuery, R>)this).unsafeParam("peer_id", value);
    }
    
    @ApiParam("extended")
    public MessagesGetByConversationMessageIdQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<MessagesGetByConversationMessageIdQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("group_id")
    public MessagesGetByConversationMessageIdQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<MessagesGetByConversationMessageIdQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("conversation_message_ids")
    public MessagesGetByConversationMessageIdQuery conversationMessageIds(final Integer... value) {
        return ((AbstractQueryBuilder<MessagesGetByConversationMessageIdQuery, R>)this).unsafeParam("conversation_message_ids", value);
    }
    
    @ApiParam("conversation_message_ids")
    public MessagesGetByConversationMessageIdQuery conversationMessageIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<MessagesGetByConversationMessageIdQuery, R>)this).unsafeParam("conversation_message_ids", value);
    }
    
    @ApiParam("fields")
    public MessagesGetByConversationMessageIdQuery fields(final Fields... value) {
        return ((AbstractQueryBuilder<MessagesGetByConversationMessageIdQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public MessagesGetByConversationMessageIdQuery fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<MessagesGetByConversationMessageIdQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected MessagesGetByConversationMessageIdQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("peer_id", "conversation_message_ids", "access_token");
    }
}
