// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages;

import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.NameCase;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.util.List;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses.GetChatFieldsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesGetChatQueryWithFields extends AbstractQueryBuilder<MessagesGetChatQueryWithFields, GetChatFieldsResponse>
{
    public MessagesGetChatQueryWithFields(final VkApiClient client, final UserActor actor, final Fields... fields) {
        super(client, "messages.getChat", GetChatFieldsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.fields(fields);
    }
    
    public MessagesGetChatQueryWithFields(final VkApiClient client, final UserActor actor, final List<Fields> fields) {
        super(client, "messages.getChat", GetChatFieldsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.fields(fields);
    }
    
    @ApiParam("chat_id")
    public MessagesGetChatQueryWithFields chatId(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetChatQueryWithFields, R>)this).unsafeParam("chat_id", (int)value);
    }
    
    @ApiParam("name_case")
    public MessagesGetChatQueryWithFields nameCase(final NameCase value) {
        return ((AbstractQueryBuilder<MessagesGetChatQueryWithFields, R>)this).unsafeParam("name_case", (EnumParam)value);
    }
    
    @ApiParam("chat_ids")
    public MessagesGetChatQueryWithFields chatIds(final Integer... value) {
        return ((AbstractQueryBuilder<MessagesGetChatQueryWithFields, R>)this).unsafeParam("chat_ids", value);
    }
    
    @ApiParam("chat_ids")
    public MessagesGetChatQueryWithFields chatIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<MessagesGetChatQueryWithFields, R>)this).unsafeParam("chat_ids", value);
    }
    
    @ApiParam("fields")
    protected MessagesGetChatQueryWithFields fields(final Fields... value) {
        return ((AbstractQueryBuilder<MessagesGetChatQueryWithFields, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    protected MessagesGetChatQueryWithFields fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<MessagesGetChatQueryWithFields, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected MessagesGetChatQueryWithFields getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
