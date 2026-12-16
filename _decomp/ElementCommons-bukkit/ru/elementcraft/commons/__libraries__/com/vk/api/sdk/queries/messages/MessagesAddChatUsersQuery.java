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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses.AddChatUsersResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesAddChatUsersQuery extends AbstractQueryBuilder<MessagesAddChatUsersQuery, AddChatUsersResponse>
{
    public MessagesAddChatUsersQuery(final VkApiClient client, final UserActor actor) {
        super(client, "messages.addChatUsers", AddChatUsersResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("chat_id")
    public MessagesAddChatUsersQuery chatId(final Long value) {
        return ((AbstractQueryBuilder<MessagesAddChatUsersQuery, R>)this).unsafeParam("chat_id", value);
    }
    
    @ApiParam("visible_messages_count")
    public MessagesAddChatUsersQuery visibleMessagesCount(final Integer value) {
        return ((AbstractQueryBuilder<MessagesAddChatUsersQuery, R>)this).unsafeParam("visible_messages_count", (int)value);
    }
    
    @Override
    protected MessagesAddChatUsersQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
