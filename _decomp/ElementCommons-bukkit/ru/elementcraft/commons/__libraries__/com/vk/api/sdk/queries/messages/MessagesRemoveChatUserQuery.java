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

public class MessagesRemoveChatUserQuery extends AbstractQueryBuilder<MessagesRemoveChatUserQuery, OkResponse>
{
    public MessagesRemoveChatUserQuery(final VkApiClient client, final GroupActor actor, final Integer chatId) {
        super(client, "messages.removeChatUser", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.chatId(chatId);
    }
    
    public MessagesRemoveChatUserQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "messages.removeChatUser", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    public MessagesRemoveChatUserQuery(final VkApiClient client, final UserActor actor, final Integer chatId) {
        super(client, "messages.removeChatUser", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.chatId(chatId);
    }
    
    public MessagesRemoveChatUserQuery(final VkApiClient client, final UserActor actor) {
        super(client, "messages.removeChatUser", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("chat_id")
    public MessagesRemoveChatUserQuery chatId(final Integer value) {
        return ((AbstractQueryBuilder<MessagesRemoveChatUserQuery, R>)this).unsafeParam("chat_id", (int)value);
    }
    
    @ApiParam("user_id")
    public MessagesRemoveChatUserQuery userId(final Long value) {
        return ((AbstractQueryBuilder<MessagesRemoveChatUserQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("member_id")
    public MessagesRemoveChatUserQuery memberId(final Long value) {
        return ((AbstractQueryBuilder<MessagesRemoveChatUserQuery, R>)this).unsafeParam("member_id", value);
    }
    
    @Override
    protected MessagesRemoveChatUserQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("chat_id", "access_token");
    }
}
