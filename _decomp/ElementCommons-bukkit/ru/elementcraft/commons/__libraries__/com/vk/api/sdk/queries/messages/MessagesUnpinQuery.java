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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesUnpinQuery extends AbstractQueryBuilder<MessagesUnpinQuery, OkResponse>
{
    public MessagesUnpinQuery(final VkApiClient client, final GroupActor actor, final Long peerId) {
        super(client, "messages.unpin", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.peerId(peerId);
    }
    
    public MessagesUnpinQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "messages.unpin", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public MessagesUnpinQuery(final VkApiClient client, final UserActor actor, final Long peerId) {
        super(client, "messages.unpin", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.peerId(peerId);
    }
    
    public MessagesUnpinQuery(final VkApiClient client, final UserActor actor) {
        super(client, "messages.unpin", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("peer_id")
    public MessagesUnpinQuery peerId(final Long value) {
        return ((AbstractQueryBuilder<MessagesUnpinQuery, R>)this).unsafeParam("peer_id", value);
    }
    
    @ApiParam("group_id")
    public MessagesUnpinQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<MessagesUnpinQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @Override
    protected MessagesUnpinQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("peer_id", "access_token");
    }
}
