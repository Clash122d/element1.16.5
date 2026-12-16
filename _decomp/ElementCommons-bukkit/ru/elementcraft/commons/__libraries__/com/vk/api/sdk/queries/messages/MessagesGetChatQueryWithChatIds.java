// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.NameCase;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses.GetChatChatIdsResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesGetChatQueryWithChatIds extends AbstractQueryBuilder<MessagesGetChatQueryWithChatIds, List<GetChatChatIdsResponse>>
{
    public MessagesGetChatQueryWithChatIds(final VkApiClient client, final UserActor actor, final Integer... chatIds) {
        super(client, "messages.getChat", Utils.buildParametrizedType(List.class, GetChatChatIdsResponse.class));
        this.accessToken(actor.getAccessToken());
        this.chatIds(chatIds);
    }
    
    public MessagesGetChatQueryWithChatIds(final VkApiClient client, final UserActor actor, final List<Integer> chatIds) {
        super(client, "messages.getChat", Utils.buildParametrizedType(List.class, GetChatChatIdsResponse.class));
        this.accessToken(actor.getAccessToken());
        this.chatIds(chatIds);
    }
    
    @ApiParam("chat_id")
    public MessagesGetChatQueryWithChatIds chatId(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetChatQueryWithChatIds, R>)this).unsafeParam("chat_id", (int)value);
    }
    
    @ApiParam("name_case")
    public MessagesGetChatQueryWithChatIds nameCase(final NameCase value) {
        return ((AbstractQueryBuilder<MessagesGetChatQueryWithChatIds, R>)this).unsafeParam("name_case", (EnumParam)value);
    }
    
    @ApiParam("chat_ids")
    protected MessagesGetChatQueryWithChatIds chatIds(final Integer... value) {
        return ((AbstractQueryBuilder<MessagesGetChatQueryWithChatIds, R>)this).unsafeParam("chat_ids", value);
    }
    
    @ApiParam("chat_ids")
    protected MessagesGetChatQueryWithChatIds chatIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<MessagesGetChatQueryWithChatIds, R>)this).unsafeParam("chat_ids", value);
    }
    
    @ApiParam("fields")
    public MessagesGetChatQueryWithChatIds fields(final Fields... value) {
        return ((AbstractQueryBuilder<MessagesGetChatQueryWithChatIds, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public MessagesGetChatQueryWithChatIds fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<MessagesGetChatQueryWithChatIds, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected MessagesGetChatQueryWithChatIds getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
