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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses.CreateChatWithPeerIdsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesCreateChatQueryWithWithpeerids extends AbstractQueryBuilder<MessagesCreateChatQueryWithWithpeerids, CreateChatWithPeerIdsResponse>
{
    public MessagesCreateChatQueryWithWithpeerids(final VkApiClient client, final GroupActor actor) {
        super(client, "messages.createChat", CreateChatWithPeerIdsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public MessagesCreateChatQueryWithWithpeerids(final VkApiClient client, final UserActor actor) {
        super(client, "messages.createChat", CreateChatWithPeerIdsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("title")
    public MessagesCreateChatQueryWithWithpeerids title(final String value) {
        return ((AbstractQueryBuilder<MessagesCreateChatQueryWithWithpeerids, R>)this).unsafeParam("title", value);
    }
    
    @ApiParam("group_id")
    public MessagesCreateChatQueryWithWithpeerids groupId(final Long value) {
        return ((AbstractQueryBuilder<MessagesCreateChatQueryWithWithpeerids, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("user_ids")
    public MessagesCreateChatQueryWithWithpeerids userIds(final Long... value) {
        return ((AbstractQueryBuilder<MessagesCreateChatQueryWithWithpeerids, R>)this).unsafeParam("user_ids", value);
    }
    
    @ApiParam("user_ids")
    public MessagesCreateChatQueryWithWithpeerids userIds(final List<Long> value) {
        return ((AbstractQueryBuilder<MessagesCreateChatQueryWithWithpeerids, R>)this).unsafeParam("user_ids", value);
    }
    
    @Override
    protected MessagesCreateChatQueryWithWithpeerids getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
