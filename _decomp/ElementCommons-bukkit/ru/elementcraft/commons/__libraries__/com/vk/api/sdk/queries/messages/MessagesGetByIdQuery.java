// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses.GetByIdResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesGetByIdQuery extends AbstractQueryBuilder<MessagesGetByIdQuery, GetByIdResponse>
{
    public MessagesGetByIdQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "messages.getById", GetByIdResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public MessagesGetByIdQuery(final VkApiClient client, final UserActor actor) {
        super(client, "messages.getById", GetByIdResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("preview_length")
    public MessagesGetByIdQuery previewLength(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetByIdQuery, R>)this).unsafeParam("preview_length", (int)value);
    }
    
    @ApiParam("extended")
    public MessagesGetByIdQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<MessagesGetByIdQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("group_id")
    public MessagesGetByIdQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<MessagesGetByIdQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("peer_id")
    public MessagesGetByIdQuery peerId(final Long value) {
        return ((AbstractQueryBuilder<MessagesGetByIdQuery, R>)this).unsafeParam("peer_id", value);
    }
    
    @ApiParam("message_ids")
    public MessagesGetByIdQuery messageIds(final Integer... value) {
        return ((AbstractQueryBuilder<MessagesGetByIdQuery, R>)this).unsafeParam("message_ids", value);
    }
    
    @ApiParam("message_ids")
    public MessagesGetByIdQuery messageIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<MessagesGetByIdQuery, R>)this).unsafeParam("message_ids", value);
    }
    
    @ApiParam("fields")
    public MessagesGetByIdQuery fields(final Fields... value) {
        return ((AbstractQueryBuilder<MessagesGetByIdQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public MessagesGetByIdQuery fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<MessagesGetByIdQuery, R>)this).unsafeParam("fields", value);
    }
    
    @ApiParam("cmids")
    public MessagesGetByIdQuery cmids(final Integer... value) {
        return ((AbstractQueryBuilder<MessagesGetByIdQuery, R>)this).unsafeParam("cmids", value);
    }
    
    @ApiParam("cmids")
    public MessagesGetByIdQuery cmids(final List<Integer> value) {
        return ((AbstractQueryBuilder<MessagesGetByIdQuery, R>)this).unsafeParam("cmids", value);
    }
    
    @Override
    protected MessagesGetByIdQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
