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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses.GetByIdExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesGetByIdQueryWithExtended extends AbstractQueryBuilder<MessagesGetByIdQueryWithExtended, GetByIdExtendedResponse>
{
    public MessagesGetByIdQueryWithExtended(final VkApiClient client, final GroupActor actor) {
        super(client, "messages.getById", GetByIdExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.extended(true);
    }
    
    public MessagesGetByIdQueryWithExtended(final VkApiClient client, final UserActor actor) {
        super(client, "messages.getById", GetByIdExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.extended(true);
    }
    
    @ApiParam("preview_length")
    public MessagesGetByIdQueryWithExtended previewLength(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetByIdQueryWithExtended, R>)this).unsafeParam("preview_length", (int)value);
    }
    
    @ApiParam("extended")
    protected MessagesGetByIdQueryWithExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<MessagesGetByIdQueryWithExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("group_id")
    public MessagesGetByIdQueryWithExtended groupId(final Long value) {
        return ((AbstractQueryBuilder<MessagesGetByIdQueryWithExtended, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("peer_id")
    public MessagesGetByIdQueryWithExtended peerId(final Long value) {
        return ((AbstractQueryBuilder<MessagesGetByIdQueryWithExtended, R>)this).unsafeParam("peer_id", value);
    }
    
    @ApiParam("message_ids")
    public MessagesGetByIdQueryWithExtended messageIds(final Integer... value) {
        return ((AbstractQueryBuilder<MessagesGetByIdQueryWithExtended, R>)this).unsafeParam("message_ids", value);
    }
    
    @ApiParam("message_ids")
    public MessagesGetByIdQueryWithExtended messageIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<MessagesGetByIdQueryWithExtended, R>)this).unsafeParam("message_ids", value);
    }
    
    @ApiParam("fields")
    public MessagesGetByIdQueryWithExtended fields(final Fields... value) {
        return ((AbstractQueryBuilder<MessagesGetByIdQueryWithExtended, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public MessagesGetByIdQueryWithExtended fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<MessagesGetByIdQueryWithExtended, R>)this).unsafeParam("fields", value);
    }
    
    @ApiParam("cmids")
    public MessagesGetByIdQueryWithExtended cmids(final Integer... value) {
        return ((AbstractQueryBuilder<MessagesGetByIdQueryWithExtended, R>)this).unsafeParam("cmids", value);
    }
    
    @ApiParam("cmids")
    public MessagesGetByIdQueryWithExtended cmids(final List<Integer> value) {
        return ((AbstractQueryBuilder<MessagesGetByIdQueryWithExtended, R>)this).unsafeParam("cmids", value);
    }
    
    @Override
    protected MessagesGetByIdQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
