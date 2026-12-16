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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.BoolResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesDeleteReactionQuery extends AbstractQueryBuilder<MessagesDeleteReactionQuery, BoolResponse>
{
    public MessagesDeleteReactionQuery(final VkApiClient client, final GroupActor actor, final Long peerId, final Integer cmid) {
        super(client, "messages.deleteReaction", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.peerId(peerId);
        this.cmid(cmid);
    }
    
    public MessagesDeleteReactionQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "messages.deleteReaction", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    public MessagesDeleteReactionQuery(final VkApiClient client, final UserActor actor, final Long peerId, final Integer cmid) {
        super(client, "messages.deleteReaction", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.peerId(peerId);
        this.cmid(cmid);
    }
    
    public MessagesDeleteReactionQuery(final VkApiClient client, final UserActor actor) {
        super(client, "messages.deleteReaction", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("peer_id")
    public MessagesDeleteReactionQuery peerId(final Long value) {
        return ((AbstractQueryBuilder<MessagesDeleteReactionQuery, R>)this).unsafeParam("peer_id", value);
    }
    
    @ApiParam("cmid")
    public MessagesDeleteReactionQuery cmid(final Integer value) {
        return ((AbstractQueryBuilder<MessagesDeleteReactionQuery, R>)this).unsafeParam("cmid", (int)value);
    }
    
    @Override
    protected MessagesDeleteReactionQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("peer_id", "cmid", "access_token");
    }
}
