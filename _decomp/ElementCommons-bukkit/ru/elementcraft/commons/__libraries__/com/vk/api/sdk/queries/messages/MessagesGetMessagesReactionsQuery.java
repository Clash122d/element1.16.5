// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages;

import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.util.List;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses.GetMessagesReactionsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesGetMessagesReactionsQuery extends AbstractQueryBuilder<MessagesGetMessagesReactionsQuery, GetMessagesReactionsResponse>
{
    public MessagesGetMessagesReactionsQuery(final VkApiClient client, final GroupActor actor, final Long peerId, final Integer... cmids) {
        super(client, "messages.getMessagesReactions", GetMessagesReactionsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.peerId(peerId);
        this.cmids(cmids);
    }
    
    public MessagesGetMessagesReactionsQuery(final VkApiClient client, final GroupActor actor, final Long peerId, final List<Integer> cmids) {
        super(client, "messages.getMessagesReactions", GetMessagesReactionsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.peerId(peerId);
        this.cmids(cmids);
    }
    
    public MessagesGetMessagesReactionsQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "messages.getMessagesReactions", GetMessagesReactionsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    public MessagesGetMessagesReactionsQuery(final VkApiClient client, final UserActor actor, final Long peerId, final Integer... cmids) {
        super(client, "messages.getMessagesReactions", GetMessagesReactionsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.peerId(peerId);
        this.cmids(cmids);
    }
    
    public MessagesGetMessagesReactionsQuery(final VkApiClient client, final UserActor actor, final Long peerId, final List<Integer> cmids) {
        super(client, "messages.getMessagesReactions", GetMessagesReactionsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.peerId(peerId);
        this.cmids(cmids);
    }
    
    public MessagesGetMessagesReactionsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "messages.getMessagesReactions", GetMessagesReactionsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("peer_id")
    public MessagesGetMessagesReactionsQuery peerId(final Long value) {
        return ((AbstractQueryBuilder<MessagesGetMessagesReactionsQuery, R>)this).unsafeParam("peer_id", value);
    }
    
    @ApiParam("cmids")
    public MessagesGetMessagesReactionsQuery cmids(final Integer... value) {
        return ((AbstractQueryBuilder<MessagesGetMessagesReactionsQuery, R>)this).unsafeParam("cmids", value);
    }
    
    @ApiParam("cmids")
    public MessagesGetMessagesReactionsQuery cmids(final List<Integer> value) {
        return ((AbstractQueryBuilder<MessagesGetMessagesReactionsQuery, R>)this).unsafeParam("cmids", value);
    }
    
    @Override
    protected MessagesGetMessagesReactionsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("peer_id", "cmids", "access_token");
    }
}
