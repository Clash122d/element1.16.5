// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses.SearchResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesSearchQuery extends AbstractQueryBuilder<MessagesSearchQuery, SearchResponse>
{
    public MessagesSearchQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "messages.search", SearchResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public MessagesSearchQuery(final VkApiClient client, final UserActor actor) {
        super(client, "messages.search", SearchResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("q")
    public MessagesSearchQuery q(final String value) {
        return ((AbstractQueryBuilder<MessagesSearchQuery, R>)this).unsafeParam("q", value);
    }
    
    @ApiParam("peer_id")
    public MessagesSearchQuery peerId(final Long value) {
        return ((AbstractQueryBuilder<MessagesSearchQuery, R>)this).unsafeParam("peer_id", value);
    }
    
    @ApiParam("date")
    public MessagesSearchQuery date(final Integer value) {
        return ((AbstractQueryBuilder<MessagesSearchQuery, R>)this).unsafeParam("date", (int)value);
    }
    
    @ApiParam("preview_length")
    public MessagesSearchQuery previewLength(final Integer value) {
        return ((AbstractQueryBuilder<MessagesSearchQuery, R>)this).unsafeParam("preview_length", (int)value);
    }
    
    @ApiParam("offset")
    public MessagesSearchQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<MessagesSearchQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public MessagesSearchQuery count(final Integer value) {
        return ((AbstractQueryBuilder<MessagesSearchQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("extended")
    public MessagesSearchQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<MessagesSearchQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("group_id")
    public MessagesSearchQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<MessagesSearchQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("fields")
    public MessagesSearchQuery fields(final String... value) {
        return ((AbstractQueryBuilder<MessagesSearchQuery, R>)this).unsafeParam("fields", value);
    }
    
    @ApiParam("fields")
    public MessagesSearchQuery fields(final List<String> value) {
        return ((AbstractQueryBuilder<MessagesSearchQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected MessagesSearchQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
