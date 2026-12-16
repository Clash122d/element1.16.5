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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses.GetReactedPeersResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesGetReactedPeersQuery extends AbstractQueryBuilder<MessagesGetReactedPeersQuery, GetReactedPeersResponse>
{
    public MessagesGetReactedPeersQuery(final VkApiClient client, final GroupActor actor, final Long peerId, final Integer cmid) {
        super(client, "messages.getReactedPeers", GetReactedPeersResponse.class);
        this.accessToken(actor.getAccessToken());
        this.peerId(peerId);
        this.cmid(cmid);
    }
    
    public MessagesGetReactedPeersQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "messages.getReactedPeers", GetReactedPeersResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    public MessagesGetReactedPeersQuery(final VkApiClient client, final UserActor actor, final Long peerId, final Integer cmid) {
        super(client, "messages.getReactedPeers", GetReactedPeersResponse.class);
        this.accessToken(actor.getAccessToken());
        this.peerId(peerId);
        this.cmid(cmid);
    }
    
    public MessagesGetReactedPeersQuery(final VkApiClient client, final UserActor actor) {
        super(client, "messages.getReactedPeers", GetReactedPeersResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("peer_id")
    public MessagesGetReactedPeersQuery peerId(final Long value) {
        return ((AbstractQueryBuilder<MessagesGetReactedPeersQuery, R>)this).unsafeParam("peer_id", value);
    }
    
    @ApiParam("cmid")
    public MessagesGetReactedPeersQuery cmid(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetReactedPeersQuery, R>)this).unsafeParam("cmid", (int)value);
    }
    
    @ApiParam("reaction_id")
    public MessagesGetReactedPeersQuery reactionId(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetReactedPeersQuery, R>)this).unsafeParam("reaction_id", (int)value);
    }
    
    @Override
    protected MessagesGetReactedPeersQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("peer_id", "cmid", "access_token");
    }
}
