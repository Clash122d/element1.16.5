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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses.GetLastActivityResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesGetLastActivityQuery extends AbstractQueryBuilder<MessagesGetLastActivityQuery, GetLastActivityResponse>
{
    public MessagesGetLastActivityQuery(final VkApiClient client, final UserActor actor, final Long userId) {
        super(client, "messages.getLastActivity", GetLastActivityResponse.class);
        this.accessToken(actor.getAccessToken());
        this.userId(userId);
    }
    
    public MessagesGetLastActivityQuery(final VkApiClient client, final UserActor actor) {
        super(client, "messages.getLastActivity", GetLastActivityResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("user_id")
    public MessagesGetLastActivityQuery userId(final Long value) {
        return ((AbstractQueryBuilder<MessagesGetLastActivityQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @Override
    protected MessagesGetLastActivityQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("user_id", "access_token");
    }
}
