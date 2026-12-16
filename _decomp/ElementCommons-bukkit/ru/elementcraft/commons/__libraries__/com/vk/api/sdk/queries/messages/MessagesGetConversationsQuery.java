// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.UserGroupFields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.GetConversationsFilter;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses.GetConversationsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesGetConversationsQuery extends AbstractQueryBuilder<MessagesGetConversationsQuery, GetConversationsResponse>
{
    public MessagesGetConversationsQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "messages.getConversations", GetConversationsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public MessagesGetConversationsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "messages.getConversations", GetConversationsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("offset")
    public MessagesGetConversationsQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetConversationsQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public MessagesGetConversationsQuery count(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetConversationsQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("filter")
    public MessagesGetConversationsQuery filter(final GetConversationsFilter value) {
        return ((AbstractQueryBuilder<MessagesGetConversationsQuery, R>)this).unsafeParam("filter", (EnumParam)value);
    }
    
    @ApiParam("extended")
    public MessagesGetConversationsQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<MessagesGetConversationsQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("start_message_id")
    public MessagesGetConversationsQuery startMessageId(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetConversationsQuery, R>)this).unsafeParam("start_message_id", (int)value);
    }
    
    @ApiParam("group_id")
    public MessagesGetConversationsQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<MessagesGetConversationsQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("fields")
    public MessagesGetConversationsQuery fields(final UserGroupFields... value) {
        return ((AbstractQueryBuilder<MessagesGetConversationsQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public MessagesGetConversationsQuery fields(final List<UserGroupFields> value) {
        return ((AbstractQueryBuilder<MessagesGetConversationsQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected MessagesGetConversationsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
