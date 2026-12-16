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

public class MessagesEditChatQuery extends AbstractQueryBuilder<MessagesEditChatQuery, OkResponse>
{
    public MessagesEditChatQuery(final VkApiClient client, final GroupActor actor, final Integer chatId) {
        super(client, "messages.editChat", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.chatId(chatId);
    }
    
    public MessagesEditChatQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "messages.editChat", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    public MessagesEditChatQuery(final VkApiClient client, final UserActor actor, final Integer chatId) {
        super(client, "messages.editChat", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.chatId(chatId);
    }
    
    public MessagesEditChatQuery(final VkApiClient client, final UserActor actor) {
        super(client, "messages.editChat", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("chat_id")
    public MessagesEditChatQuery chatId(final Integer value) {
        return ((AbstractQueryBuilder<MessagesEditChatQuery, R>)this).unsafeParam("chat_id", (int)value);
    }
    
    @ApiParam("title")
    public MessagesEditChatQuery title(final String value) {
        return ((AbstractQueryBuilder<MessagesEditChatQuery, R>)this).unsafeParam("title", value);
    }
    
    @Override
    protected MessagesEditChatQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("chat_id", "access_token");
    }
}
