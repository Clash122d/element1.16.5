// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.NameCase;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses.GetChatResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesGetChatQuery extends AbstractQueryBuilder<MessagesGetChatQuery, GetChatResponse>
{
    public MessagesGetChatQuery(final VkApiClient client, final UserActor actor) {
        super(client, "messages.getChat", GetChatResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("chat_id")
    public MessagesGetChatQuery chatId(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetChatQuery, R>)this).unsafeParam("chat_id", (int)value);
    }
    
    @ApiParam("name_case")
    public MessagesGetChatQuery nameCase(final NameCase value) {
        return ((AbstractQueryBuilder<MessagesGetChatQuery, R>)this).unsafeParam("name_case", (EnumParam)value);
    }
    
    @ApiParam("chat_ids")
    public MessagesGetChatQuery chatIds(final Integer... value) {
        return ((AbstractQueryBuilder<MessagesGetChatQuery, R>)this).unsafeParam("chat_ids", value);
    }
    
    @ApiParam("chat_ids")
    public MessagesGetChatQuery chatIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<MessagesGetChatQuery, R>)this).unsafeParam("chat_ids", value);
    }
    
    @ApiParam("fields")
    public MessagesGetChatQuery fields(final Fields... value) {
        return ((AbstractQueryBuilder<MessagesGetChatQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public MessagesGetChatQuery fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<MessagesGetChatQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected MessagesGetChatQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
