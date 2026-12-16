// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.GetHistoryRev;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses.GetHistoryResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesGetHistoryQuery extends AbstractQueryBuilder<MessagesGetHistoryQuery, GetHistoryResponse>
{
    public MessagesGetHistoryQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "messages.getHistory", GetHistoryResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public MessagesGetHistoryQuery(final VkApiClient client, final UserActor actor) {
        super(client, "messages.getHistory", GetHistoryResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("offset")
    public MessagesGetHistoryQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetHistoryQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public MessagesGetHistoryQuery count(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetHistoryQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("user_id")
    public MessagesGetHistoryQuery userId(final Long value) {
        return ((AbstractQueryBuilder<MessagesGetHistoryQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("peer_id")
    public MessagesGetHistoryQuery peerId(final Long value) {
        return ((AbstractQueryBuilder<MessagesGetHistoryQuery, R>)this).unsafeParam("peer_id", value);
    }
    
    @ApiParam("start_message_id")
    public MessagesGetHistoryQuery startMessageId(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetHistoryQuery, R>)this).unsafeParam("start_message_id", (int)value);
    }
    
    @ApiParam("rev")
    public MessagesGetHistoryQuery rev(final GetHistoryRev value) {
        return ((AbstractQueryBuilder<MessagesGetHistoryQuery, R>)this).unsafeParam("rev", (EnumParam)value);
    }
    
    @ApiParam("extended")
    public MessagesGetHistoryQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<MessagesGetHistoryQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("group_id")
    public MessagesGetHistoryQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<MessagesGetHistoryQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("fields")
    public MessagesGetHistoryQuery fields(final Fields... value) {
        return ((AbstractQueryBuilder<MessagesGetHistoryQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public MessagesGetHistoryQuery fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<MessagesGetHistoryQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected MessagesGetHistoryQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
