// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses.GetChatPreviewResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesGetChatPreviewQuery extends AbstractQueryBuilder<MessagesGetChatPreviewQuery, GetChatPreviewResponse>
{
    public MessagesGetChatPreviewQuery(final VkApiClient client, final UserActor actor) {
        super(client, "messages.getChatPreview", GetChatPreviewResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("peer_id")
    public MessagesGetChatPreviewQuery peerId(final Long value) {
        return ((AbstractQueryBuilder<MessagesGetChatPreviewQuery, R>)this).unsafeParam("peer_id", value);
    }
    
    @ApiParam("link")
    public MessagesGetChatPreviewQuery link(final String value) {
        return ((AbstractQueryBuilder<MessagesGetChatPreviewQuery, R>)this).unsafeParam("link", value);
    }
    
    @ApiParam("fields")
    public MessagesGetChatPreviewQuery fields(final Fields... value) {
        return ((AbstractQueryBuilder<MessagesGetChatPreviewQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public MessagesGetChatPreviewQuery fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<MessagesGetChatPreviewQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected MessagesGetChatPreviewQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
