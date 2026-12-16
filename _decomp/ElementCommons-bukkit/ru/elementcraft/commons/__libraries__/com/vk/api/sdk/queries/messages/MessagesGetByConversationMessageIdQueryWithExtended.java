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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses.GetByConversationMessageIdExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesGetByConversationMessageIdQueryWithExtended extends AbstractQueryBuilder<MessagesGetByConversationMessageIdQueryWithExtended, GetByConversationMessageIdExtendedResponse>
{
    public MessagesGetByConversationMessageIdQueryWithExtended(final VkApiClient client, final GroupActor actor, final Long peerId, final Integer... conversationMessageIds) {
        super(client, "messages.getByConversationMessageId", GetByConversationMessageIdExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.peerId(peerId);
        this.conversationMessageIds(conversationMessageIds);
        this.extended(true);
    }
    
    public MessagesGetByConversationMessageIdQueryWithExtended(final VkApiClient client, final GroupActor actor, final Long peerId, final List<Integer> conversationMessageIds) {
        super(client, "messages.getByConversationMessageId", GetByConversationMessageIdExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.peerId(peerId);
        this.conversationMessageIds(conversationMessageIds);
        this.extended(true);
    }
    
    public MessagesGetByConversationMessageIdQueryWithExtended(final VkApiClient client, final UserActor actor, final Long peerId, final Integer... conversationMessageIds) {
        super(client, "messages.getByConversationMessageId", GetByConversationMessageIdExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.peerId(peerId);
        this.conversationMessageIds(conversationMessageIds);
        this.extended(true);
    }
    
    public MessagesGetByConversationMessageIdQueryWithExtended(final VkApiClient client, final UserActor actor, final Long peerId, final List<Integer> conversationMessageIds) {
        super(client, "messages.getByConversationMessageId", GetByConversationMessageIdExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.peerId(peerId);
        this.conversationMessageIds(conversationMessageIds);
        this.extended(true);
    }
    
    @ApiParam("peer_id")
    public MessagesGetByConversationMessageIdQueryWithExtended peerId(final Long value) {
        return ((AbstractQueryBuilder<MessagesGetByConversationMessageIdQueryWithExtended, R>)this).unsafeParam("peer_id", value);
    }
    
    @ApiParam("extended")
    protected MessagesGetByConversationMessageIdQueryWithExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<MessagesGetByConversationMessageIdQueryWithExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("group_id")
    public MessagesGetByConversationMessageIdQueryWithExtended groupId(final Long value) {
        return ((AbstractQueryBuilder<MessagesGetByConversationMessageIdQueryWithExtended, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("conversation_message_ids")
    public MessagesGetByConversationMessageIdQueryWithExtended conversationMessageIds(final Integer... value) {
        return ((AbstractQueryBuilder<MessagesGetByConversationMessageIdQueryWithExtended, R>)this).unsafeParam("conversation_message_ids", value);
    }
    
    @ApiParam("conversation_message_ids")
    public MessagesGetByConversationMessageIdQueryWithExtended conversationMessageIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<MessagesGetByConversationMessageIdQueryWithExtended, R>)this).unsafeParam("conversation_message_ids", value);
    }
    
    @ApiParam("fields")
    public MessagesGetByConversationMessageIdQueryWithExtended fields(final Fields... value) {
        return ((AbstractQueryBuilder<MessagesGetByConversationMessageIdQueryWithExtended, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public MessagesGetByConversationMessageIdQueryWithExtended fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<MessagesGetByConversationMessageIdQueryWithExtended, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected MessagesGetByConversationMessageIdQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("peer_id", "conversation_message_ids", "access_token");
    }
}
