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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses.DeleteChatPhotoResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesDeleteChatPhotoQuery extends AbstractQueryBuilder<MessagesDeleteChatPhotoQuery, DeleteChatPhotoResponse>
{
    public MessagesDeleteChatPhotoQuery(final VkApiClient client, final GroupActor actor, final Integer chatId) {
        super(client, "messages.deleteChatPhoto", DeleteChatPhotoResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.chatId(chatId);
    }
    
    public MessagesDeleteChatPhotoQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "messages.deleteChatPhoto", DeleteChatPhotoResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public MessagesDeleteChatPhotoQuery(final VkApiClient client, final UserActor actor, final Integer chatId) {
        super(client, "messages.deleteChatPhoto", DeleteChatPhotoResponse.class);
        this.accessToken(actor.getAccessToken());
        this.chatId(chatId);
    }
    
    public MessagesDeleteChatPhotoQuery(final VkApiClient client, final UserActor actor) {
        super(client, "messages.deleteChatPhoto", DeleteChatPhotoResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("chat_id")
    public MessagesDeleteChatPhotoQuery chatId(final Integer value) {
        return ((AbstractQueryBuilder<MessagesDeleteChatPhotoQuery, R>)this).unsafeParam("chat_id", (int)value);
    }
    
    @ApiParam("group_id")
    public MessagesDeleteChatPhotoQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<MessagesDeleteChatPhotoQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @Override
    protected MessagesDeleteChatPhotoQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("chat_id", "access_token");
    }
}
