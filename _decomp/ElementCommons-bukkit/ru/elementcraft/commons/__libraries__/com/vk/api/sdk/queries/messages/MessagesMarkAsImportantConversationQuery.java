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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesMarkAsImportantConversationQuery extends AbstractQueryBuilder<MessagesMarkAsImportantConversationQuery, OkResponse>
{
    public MessagesMarkAsImportantConversationQuery(final VkApiClient client, final GroupActor actor, final Long peerId) {
        super(client, "messages.markAsImportantConversation", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.peerId(peerId);
    }
    
    public MessagesMarkAsImportantConversationQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "messages.markAsImportantConversation", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public MessagesMarkAsImportantConversationQuery(final VkApiClient client, final UserActor actor, final Long peerId) {
        super(client, "messages.markAsImportantConversation", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.peerId(peerId);
    }
    
    public MessagesMarkAsImportantConversationQuery(final VkApiClient client, final UserActor actor) {
        super(client, "messages.markAsImportantConversation", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("peer_id")
    public MessagesMarkAsImportantConversationQuery peerId(final Long value) {
        return ((AbstractQueryBuilder<MessagesMarkAsImportantConversationQuery, R>)this).unsafeParam("peer_id", value);
    }
    
    @ApiParam("important")
    public MessagesMarkAsImportantConversationQuery important(final Boolean value) {
        return ((AbstractQueryBuilder<MessagesMarkAsImportantConversationQuery, R>)this).unsafeParam("important", (boolean)value);
    }
    
    @ApiParam("group_id")
    public MessagesMarkAsImportantConversationQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<MessagesMarkAsImportantConversationQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @Override
    protected MessagesMarkAsImportantConversationQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("peer_id", "access_token");
    }
}
