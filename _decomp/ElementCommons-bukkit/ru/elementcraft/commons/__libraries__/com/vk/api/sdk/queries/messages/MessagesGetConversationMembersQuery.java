// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses.GetConversationMembersResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesGetConversationMembersQuery extends AbstractQueryBuilder<MessagesGetConversationMembersQuery, GetConversationMembersResponse>
{
    public MessagesGetConversationMembersQuery(final VkApiClient client, final GroupActor actor, final Long peerId) {
        super(client, "messages.getConversationMembers", GetConversationMembersResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.peerId(peerId);
    }
    
    public MessagesGetConversationMembersQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "messages.getConversationMembers", GetConversationMembersResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public MessagesGetConversationMembersQuery(final VkApiClient client, final UserActor actor, final Long peerId) {
        super(client, "messages.getConversationMembers", GetConversationMembersResponse.class);
        this.accessToken(actor.getAccessToken());
        this.peerId(peerId);
    }
    
    public MessagesGetConversationMembersQuery(final VkApiClient client, final UserActor actor) {
        super(client, "messages.getConversationMembers", GetConversationMembersResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("peer_id")
    public MessagesGetConversationMembersQuery peerId(final Long value) {
        return ((AbstractQueryBuilder<MessagesGetConversationMembersQuery, R>)this).unsafeParam("peer_id", value);
    }
    
    @ApiParam("offset")
    public MessagesGetConversationMembersQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetConversationMembersQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public MessagesGetConversationMembersQuery count(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetConversationMembersQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("extended")
    public MessagesGetConversationMembersQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<MessagesGetConversationMembersQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("group_id")
    public MessagesGetConversationMembersQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<MessagesGetConversationMembersQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("fields")
    public MessagesGetConversationMembersQuery fields(final Fields... value) {
        return ((AbstractQueryBuilder<MessagesGetConversationMembersQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public MessagesGetConversationMembersQuery fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<MessagesGetConversationMembersQuery, R>)this).unsafeParam("fields", value);
    }
    
    @ApiParam("member_ids")
    public MessagesGetConversationMembersQuery memberIds(final Integer... value) {
        return ((AbstractQueryBuilder<MessagesGetConversationMembersQuery, R>)this).unsafeParam("member_ids", value);
    }
    
    @ApiParam("member_ids")
    public MessagesGetConversationMembersQuery memberIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<MessagesGetConversationMembersQuery, R>)this).unsafeParam("member_ids", value);
    }
    
    @Override
    protected MessagesGetConversationMembersQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("peer_id", "access_token");
    }
}
