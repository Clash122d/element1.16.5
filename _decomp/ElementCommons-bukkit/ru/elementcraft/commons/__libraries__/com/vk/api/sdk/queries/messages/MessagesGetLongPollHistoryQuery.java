// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses.GetLongPollHistoryResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesGetLongPollHistoryQuery extends AbstractQueryBuilder<MessagesGetLongPollHistoryQuery, GetLongPollHistoryResponse>
{
    public MessagesGetLongPollHistoryQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "messages.getLongPollHistory", GetLongPollHistoryResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public MessagesGetLongPollHistoryQuery(final VkApiClient client, final UserActor actor) {
        super(client, "messages.getLongPollHistory", GetLongPollHistoryResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("ts")
    public MessagesGetLongPollHistoryQuery ts(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetLongPollHistoryQuery, R>)this).unsafeParam("ts", (int)value);
    }
    
    @ApiParam("pts")
    public MessagesGetLongPollHistoryQuery pts(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetLongPollHistoryQuery, R>)this).unsafeParam("pts", (int)value);
    }
    
    @ApiParam("preview_length")
    public MessagesGetLongPollHistoryQuery previewLength(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetLongPollHistoryQuery, R>)this).unsafeParam("preview_length", (int)value);
    }
    
    @ApiParam("onlines")
    public MessagesGetLongPollHistoryQuery onlines(final Boolean value) {
        return ((AbstractQueryBuilder<MessagesGetLongPollHistoryQuery, R>)this).unsafeParam("onlines", (boolean)value);
    }
    
    @ApiParam("events_limit")
    public MessagesGetLongPollHistoryQuery eventsLimit(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetLongPollHistoryQuery, R>)this).unsafeParam("events_limit", (int)value);
    }
    
    @ApiParam("msgs_limit")
    public MessagesGetLongPollHistoryQuery msgsLimit(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetLongPollHistoryQuery, R>)this).unsafeParam("msgs_limit", (int)value);
    }
    
    @ApiParam("max_msg_id")
    public MessagesGetLongPollHistoryQuery maxMsgId(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetLongPollHistoryQuery, R>)this).unsafeParam("max_msg_id", (int)value);
    }
    
    @ApiParam("group_id")
    public MessagesGetLongPollHistoryQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<MessagesGetLongPollHistoryQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("lp_version")
    public MessagesGetLongPollHistoryQuery lpVersion(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetLongPollHistoryQuery, R>)this).unsafeParam("lp_version", (int)value);
    }
    
    @ApiParam("last_n")
    public MessagesGetLongPollHistoryQuery lastN(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetLongPollHistoryQuery, R>)this).unsafeParam("last_n", (int)value);
    }
    
    @ApiParam("credentials")
    public MessagesGetLongPollHistoryQuery credentials(final Boolean value) {
        return ((AbstractQueryBuilder<MessagesGetLongPollHistoryQuery, R>)this).unsafeParam("credentials", (boolean)value);
    }
    
    @ApiParam("extended")
    public MessagesGetLongPollHistoryQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<MessagesGetLongPollHistoryQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("fields")
    public MessagesGetLongPollHistoryQuery fields(final Fields... value) {
        return ((AbstractQueryBuilder<MessagesGetLongPollHistoryQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public MessagesGetLongPollHistoryQuery fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<MessagesGetLongPollHistoryQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected MessagesGetLongPollHistoryQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
