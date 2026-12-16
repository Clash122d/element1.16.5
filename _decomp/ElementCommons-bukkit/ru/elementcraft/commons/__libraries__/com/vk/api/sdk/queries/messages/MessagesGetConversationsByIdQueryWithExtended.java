// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.UserGroupFields;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.util.List;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses.GetConversationsByIdExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesGetConversationsByIdQueryWithExtended extends AbstractQueryBuilder<MessagesGetConversationsByIdQueryWithExtended, GetConversationsByIdExtendedResponse>
{
    public MessagesGetConversationsByIdQueryWithExtended(final VkApiClient client, final GroupActor actor, final Long... peerIds) {
        super(client, "messages.getConversationsById", GetConversationsByIdExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.peerIds(peerIds);
        this.extended(true);
    }
    
    public MessagesGetConversationsByIdQueryWithExtended(final VkApiClient client, final GroupActor actor, final List<Long> peerIds) {
        super(client, "messages.getConversationsById", GetConversationsByIdExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.peerIds(peerIds);
        this.extended(true);
    }
    
    public MessagesGetConversationsByIdQueryWithExtended(final VkApiClient client, final UserActor actor, final Long... peerIds) {
        super(client, "messages.getConversationsById", GetConversationsByIdExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.peerIds(peerIds);
        this.extended(true);
    }
    
    public MessagesGetConversationsByIdQueryWithExtended(final VkApiClient client, final UserActor actor, final List<Long> peerIds) {
        super(client, "messages.getConversationsById", GetConversationsByIdExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.peerIds(peerIds);
        this.extended(true);
    }
    
    @ApiParam("extended")
    protected MessagesGetConversationsByIdQueryWithExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<MessagesGetConversationsByIdQueryWithExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("group_id")
    public MessagesGetConversationsByIdQueryWithExtended groupId(final Long value) {
        return ((AbstractQueryBuilder<MessagesGetConversationsByIdQueryWithExtended, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("peer_ids")
    public MessagesGetConversationsByIdQueryWithExtended peerIds(final Long... value) {
        return ((AbstractQueryBuilder<MessagesGetConversationsByIdQueryWithExtended, R>)this).unsafeParam("peer_ids", value);
    }
    
    @ApiParam("peer_ids")
    public MessagesGetConversationsByIdQueryWithExtended peerIds(final List<Long> value) {
        return ((AbstractQueryBuilder<MessagesGetConversationsByIdQueryWithExtended, R>)this).unsafeParam("peer_ids", value);
    }
    
    @ApiParam("fields")
    public MessagesGetConversationsByIdQueryWithExtended fields(final UserGroupFields... value) {
        return ((AbstractQueryBuilder<MessagesGetConversationsByIdQueryWithExtended, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public MessagesGetConversationsByIdQueryWithExtended fields(final List<UserGroupFields> value) {
        return ((AbstractQueryBuilder<MessagesGetConversationsByIdQueryWithExtended, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected MessagesGetConversationsByIdQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("peer_ids", "access_token");
    }
}
