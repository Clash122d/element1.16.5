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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses.GetChatChatIdsFieldsResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesGetChatQueryWithChatIdsFields extends AbstractQueryBuilder<MessagesGetChatQueryWithChatIdsFields, List<GetChatChatIdsFieldsResponse>>
{
    public MessagesGetChatQueryWithChatIdsFields(final VkApiClient client, final UserActor actor) {
        super(client, "messages.getChat", Utils.buildParametrizedType(List.class, GetChatChatIdsFieldsResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("chat_id")
    public MessagesGetChatQueryWithChatIdsFields chatId(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetChatQueryWithChatIdsFields, R>)this).unsafeParam("chat_id", (int)value);
    }
    
    @ApiParam("name_case")
    public MessagesGetChatQueryWithChatIdsFields nameCase(final NameCase value) {
        return ((AbstractQueryBuilder<MessagesGetChatQueryWithChatIdsFields, R>)this).unsafeParam("name_case", (EnumParam)value);
    }
    
    @ApiParam("chat_ids")
    public MessagesGetChatQueryWithChatIdsFields chatIds(final Integer... value) {
        return ((AbstractQueryBuilder<MessagesGetChatQueryWithChatIdsFields, R>)this).unsafeParam("chat_ids", value);
    }
    
    @ApiParam("chat_ids")
    public MessagesGetChatQueryWithChatIdsFields chatIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<MessagesGetChatQueryWithChatIdsFields, R>)this).unsafeParam("chat_ids", value);
    }
    
    @ApiParam("fields")
    public MessagesGetChatQueryWithChatIdsFields fields(final Fields... value) {
        return ((AbstractQueryBuilder<MessagesGetChatQueryWithChatIdsFields, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public MessagesGetChatQueryWithChatIdsFields fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<MessagesGetChatQueryWithChatIdsFields, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected MessagesGetChatQueryWithChatIdsFields getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
