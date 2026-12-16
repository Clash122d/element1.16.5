// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.NameCase;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.GetIntentUsersIntent;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses.GetIntentUsersResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesGetIntentUsersQuery extends AbstractQueryBuilder<MessagesGetIntentUsersQuery, GetIntentUsersResponse>
{
    public MessagesGetIntentUsersQuery(final VkApiClient client, final GroupActor actor, final GetIntentUsersIntent intent) {
        super(client, "messages.getIntentUsers", GetIntentUsersResponse.class);
        this.accessToken(actor.getAccessToken());
        this.intent(intent);
    }
    
    public MessagesGetIntentUsersQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "messages.getIntentUsers", GetIntentUsersResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("intent")
    public MessagesGetIntentUsersQuery intent(final GetIntentUsersIntent value) {
        return ((AbstractQueryBuilder<MessagesGetIntentUsersQuery, R>)this).unsafeParam("intent", (EnumParam)value);
    }
    
    @ApiParam("subscribe_id")
    public MessagesGetIntentUsersQuery subscribeId(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetIntentUsersQuery, R>)this).unsafeParam("subscribe_id", (int)value);
    }
    
    @ApiParam("offset")
    public MessagesGetIntentUsersQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetIntentUsersQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public MessagesGetIntentUsersQuery count(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetIntentUsersQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("extended")
    public MessagesGetIntentUsersQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<MessagesGetIntentUsersQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("name_case")
    public MessagesGetIntentUsersQuery nameCase(final NameCase value) {
        return ((AbstractQueryBuilder<MessagesGetIntentUsersQuery, R>)this).unsafeParam("name_case", (EnumParam)value);
    }
    
    @ApiParam("fields")
    public MessagesGetIntentUsersQuery fields(final String... value) {
        return ((AbstractQueryBuilder<MessagesGetIntentUsersQuery, R>)this).unsafeParam("fields", value);
    }
    
    @ApiParam("fields")
    public MessagesGetIntentUsersQuery fields(final List<String> value) {
        return ((AbstractQueryBuilder<MessagesGetIntentUsersQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected MessagesGetIntentUsersQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("intent", "access_token");
    }
}
