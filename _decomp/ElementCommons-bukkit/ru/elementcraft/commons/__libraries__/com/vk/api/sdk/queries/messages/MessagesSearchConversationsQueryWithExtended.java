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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses.SearchConversationsExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesSearchConversationsQueryWithExtended extends AbstractQueryBuilder<MessagesSearchConversationsQueryWithExtended, SearchConversationsExtendedResponse>
{
    public MessagesSearchConversationsQueryWithExtended(final VkApiClient client, final GroupActor actor) {
        super(client, "messages.searchConversations", SearchConversationsExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.extended(true);
    }
    
    public MessagesSearchConversationsQueryWithExtended(final VkApiClient client, final UserActor actor) {
        super(client, "messages.searchConversations", SearchConversationsExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.extended(true);
    }
    
    @ApiParam("q")
    public MessagesSearchConversationsQueryWithExtended q(final String value) {
        return ((AbstractQueryBuilder<MessagesSearchConversationsQueryWithExtended, R>)this).unsafeParam("q", value);
    }
    
    @ApiParam("count")
    public MessagesSearchConversationsQueryWithExtended count(final Integer value) {
        return ((AbstractQueryBuilder<MessagesSearchConversationsQueryWithExtended, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("extended")
    protected MessagesSearchConversationsQueryWithExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<MessagesSearchConversationsQueryWithExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("group_id")
    public MessagesSearchConversationsQueryWithExtended groupId(final Long value) {
        return ((AbstractQueryBuilder<MessagesSearchConversationsQueryWithExtended, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("fields")
    public MessagesSearchConversationsQueryWithExtended fields(final Fields... value) {
        return ((AbstractQueryBuilder<MessagesSearchConversationsQueryWithExtended, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public MessagesSearchConversationsQueryWithExtended fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<MessagesSearchConversationsQueryWithExtended, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected MessagesSearchConversationsQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
