// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.BoolResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesMarkReactionsAsReadQuery extends AbstractQueryBuilder<MessagesMarkReactionsAsReadQuery, BoolResponse>
{
    public MessagesMarkReactionsAsReadQuery(final VkApiClient client, final UserActor actor, final Long peerId) {
        super(client, "messages.markReactionsAsRead", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.peerId(peerId);
    }
    
    public MessagesMarkReactionsAsReadQuery(final VkApiClient client, final UserActor actor) {
        super(client, "messages.markReactionsAsRead", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("peer_id")
    public MessagesMarkReactionsAsReadQuery peerId(final Long value) {
        return ((AbstractQueryBuilder<MessagesMarkReactionsAsReadQuery, R>)this).unsafeParam("peer_id", value);
    }
    
    @ApiParam("cmids")
    public MessagesMarkReactionsAsReadQuery cmids(final Integer... value) {
        return ((AbstractQueryBuilder<MessagesMarkReactionsAsReadQuery, R>)this).unsafeParam("cmids", value);
    }
    
    @ApiParam("cmids")
    public MessagesMarkReactionsAsReadQuery cmids(final List<Integer> value) {
        return ((AbstractQueryBuilder<MessagesMarkReactionsAsReadQuery, R>)this).unsafeParam("cmids", value);
    }
    
    @Override
    protected MessagesMarkReactionsAsReadQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("peer_id", "access_token");
    }
}
