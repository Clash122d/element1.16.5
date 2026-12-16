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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses.SearchExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesSearchQueryWithExtended extends AbstractQueryBuilder<MessagesSearchQueryWithExtended, SearchExtendedResponse>
{
    public MessagesSearchQueryWithExtended(final VkApiClient client, final GroupActor actor) {
        super(client, "messages.search", SearchExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.extended(true);
    }
    
    public MessagesSearchQueryWithExtended(final VkApiClient client, final UserActor actor) {
        super(client, "messages.search", SearchExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.extended(true);
    }
    
    @ApiParam("q")
    public MessagesSearchQueryWithExtended q(final String value) {
        return ((AbstractQueryBuilder<MessagesSearchQueryWithExtended, R>)this).unsafeParam("q", value);
    }
    
    @ApiParam("peer_id")
    public MessagesSearchQueryWithExtended peerId(final Long value) {
        return ((AbstractQueryBuilder<MessagesSearchQueryWithExtended, R>)this).unsafeParam("peer_id", value);
    }
    
    @ApiParam("date")
    public MessagesSearchQueryWithExtended date(final Integer value) {
        return ((AbstractQueryBuilder<MessagesSearchQueryWithExtended, R>)this).unsafeParam("date", (int)value);
    }
    
    @ApiParam("preview_length")
    public MessagesSearchQueryWithExtended previewLength(final Integer value) {
        return ((AbstractQueryBuilder<MessagesSearchQueryWithExtended, R>)this).unsafeParam("preview_length", (int)value);
    }
    
    @ApiParam("offset")
    public MessagesSearchQueryWithExtended offset(final Integer value) {
        return ((AbstractQueryBuilder<MessagesSearchQueryWithExtended, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public MessagesSearchQueryWithExtended count(final Integer value) {
        return ((AbstractQueryBuilder<MessagesSearchQueryWithExtended, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("extended")
    protected MessagesSearchQueryWithExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<MessagesSearchQueryWithExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("group_id")
    public MessagesSearchQueryWithExtended groupId(final Long value) {
        return ((AbstractQueryBuilder<MessagesSearchQueryWithExtended, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("fields")
    public MessagesSearchQueryWithExtended fields(final String... value) {
        return ((AbstractQueryBuilder<MessagesSearchQueryWithExtended, R>)this).unsafeParam("fields", value);
    }
    
    @ApiParam("fields")
    public MessagesSearchQueryWithExtended fields(final List<String> value) {
        return ((AbstractQueryBuilder<MessagesSearchQueryWithExtended, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected MessagesSearchQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
