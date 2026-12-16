// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesAddChatUserQuery extends AbstractQueryBuilder<MessagesAddChatUserQuery, OkResponse>
{
    public MessagesAddChatUserQuery(final VkApiClient client, final UserActor actor, final Integer chatId) {
        super(client, "messages.addChatUser", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.chatId(chatId);
    }
    
    public MessagesAddChatUserQuery(final VkApiClient client, final UserActor actor) {
        super(client, "messages.addChatUser", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("chat_id")
    public MessagesAddChatUserQuery chatId(final Integer value) {
        return ((AbstractQueryBuilder<MessagesAddChatUserQuery, R>)this).unsafeParam("chat_id", (int)value);
    }
    
    @ApiParam("user_id")
    public MessagesAddChatUserQuery userId(final Long value) {
        return ((AbstractQueryBuilder<MessagesAddChatUserQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("visible_messages_count")
    public MessagesAddChatUserQuery visibleMessagesCount(final Integer value) {
        return ((AbstractQueryBuilder<MessagesAddChatUserQuery, R>)this).unsafeParam("visible_messages_count", (int)value);
    }
    
    @Override
    protected MessagesAddChatUserQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("chat_id", "access_token");
    }
}
