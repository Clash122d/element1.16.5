// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses.DeleteConversationResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesDeleteConversationQuery extends AbstractQueryBuilder<MessagesDeleteConversationQuery, DeleteConversationResponse>
{
    public MessagesDeleteConversationQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "messages.deleteConversation", DeleteConversationResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public MessagesDeleteConversationQuery(final VkApiClient client, final UserActor actor) {
        super(client, "messages.deleteConversation", DeleteConversationResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("user_id")
    public MessagesDeleteConversationQuery userId(final Long value) {
        return ((AbstractQueryBuilder<MessagesDeleteConversationQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("peer_id")
    public MessagesDeleteConversationQuery peerId(final Long value) {
        return ((AbstractQueryBuilder<MessagesDeleteConversationQuery, R>)this).unsafeParam("peer_id", value);
    }
    
    @ApiParam("group_id")
    public MessagesDeleteConversationQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<MessagesDeleteConversationQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @Override
    protected MessagesDeleteConversationQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
