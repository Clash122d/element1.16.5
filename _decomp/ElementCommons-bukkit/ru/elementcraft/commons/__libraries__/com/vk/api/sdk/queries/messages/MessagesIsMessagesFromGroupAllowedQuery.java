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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses.IsMessagesFromGroupAllowedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesIsMessagesFromGroupAllowedQuery extends AbstractQueryBuilder<MessagesIsMessagesFromGroupAllowedQuery, IsMessagesFromGroupAllowedResponse>
{
    public MessagesIsMessagesFromGroupAllowedQuery(final VkApiClient client, final GroupActor actor, final Long groupId, final Long userId) {
        super(client, "messages.isMessagesFromGroupAllowed", IsMessagesFromGroupAllowedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.groupId(groupId);
        this.userId(userId);
    }
    
    public MessagesIsMessagesFromGroupAllowedQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "messages.isMessagesFromGroupAllowed", IsMessagesFromGroupAllowedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public MessagesIsMessagesFromGroupAllowedQuery(final VkApiClient client, final UserActor actor, final Long groupId, final Long userId) {
        super(client, "messages.isMessagesFromGroupAllowed", IsMessagesFromGroupAllowedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.userId(userId);
    }
    
    public MessagesIsMessagesFromGroupAllowedQuery(final VkApiClient client, final UserActor actor) {
        super(client, "messages.isMessagesFromGroupAllowed", IsMessagesFromGroupAllowedResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public MessagesIsMessagesFromGroupAllowedQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<MessagesIsMessagesFromGroupAllowedQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("user_id")
    public MessagesIsMessagesFromGroupAllowedQuery userId(final Long value) {
        return ((AbstractQueryBuilder<MessagesIsMessagesFromGroupAllowedQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @Override
    protected MessagesIsMessagesFromGroupAllowedQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "user_id", "access_token");
    }
}
