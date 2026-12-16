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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses.GetReactionsAssetsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesGetReactionsAssetsQuery extends AbstractQueryBuilder<MessagesGetReactionsAssetsQuery, GetReactionsAssetsResponse>
{
    public MessagesGetReactionsAssetsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "messages.getReactionsAssets", GetReactionsAssetsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("client_version")
    public MessagesGetReactionsAssetsQuery clientVersion(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetReactionsAssetsQuery, R>)this).unsafeParam("client_version", (int)value);
    }
    
    @Override
    protected MessagesGetReactionsAssetsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
