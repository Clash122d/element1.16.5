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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses.GetHistoryExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesGetHistoryQueryWithExtended extends AbstractQueryBuilder<MessagesGetHistoryQueryWithExtended, GetHistoryExtendedResponse>
{
    public MessagesGetHistoryQueryWithExtended(final VkApiClient client, final GroupActor actor) {
        super(client, "messages.getHistory", GetHistoryExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.extended(true);
    }
    
    public MessagesGetHistoryQueryWithExtended(final VkApiClient client, final UserActor actor) {
        super(client, "messages.getHistory", GetHistoryExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.extended(true);
    }
    
    @ApiParam("offset")
    public MessagesGetHistoryQueryWithExtended offset(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetHistoryQueryWithExtended, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public MessagesGetHistoryQueryWithExtended count(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetHistoryQueryWithExtended, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("user_id")
    public MessagesGetHistoryQueryWithExtended userId(final Long value) {
        return ((AbstractQueryBuilder<MessagesGetHistoryQueryWithExtended, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("peer_id")
    public MessagesGetHistoryQueryWithExtended peerId(final Long value) {
        return ((AbstractQueryBuilder<MessagesGetHistoryQueryWithExtended, R>)this).unsafeParam("peer_id", value);
    }
    
    @ApiParam("start_message_id")
    public MessagesGetHistoryQueryWithExtended startMessageId(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetHistoryQueryWithExtended, R>)this).unsafeParam("start_message_id", (int)value);
    }
    
    @ApiParam("rev")
    public MessagesGetHistoryQueryWithExtended rev(final GetHistoryRev value) {
        return ((AbstractQueryBuilder<MessagesGetHistoryQueryWithExtended, R>)this).unsafeParam("rev", (EnumParam)value);
    }
    
    @ApiParam("extended")
    protected MessagesGetHistoryQueryWithExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<MessagesGetHistoryQueryWithExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("group_id")
    public MessagesGetHistoryQueryWithExtended groupId(final Long value) {
        return ((AbstractQueryBuilder<MessagesGetHistoryQueryWithExtended, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("fields")
    public MessagesGetHistoryQueryWithExtended fields(final Fields... value) {
        return ((AbstractQueryBuilder<MessagesGetHistoryQueryWithExtended, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public MessagesGetHistoryQueryWithExtended fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<MessagesGetHistoryQueryWithExtended, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected MessagesGetHistoryQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
