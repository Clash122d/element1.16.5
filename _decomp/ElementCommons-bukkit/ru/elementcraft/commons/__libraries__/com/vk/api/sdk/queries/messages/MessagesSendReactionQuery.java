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

public class MessagesSendReactionQuery extends AbstractQueryBuilder<MessagesSendReactionQuery, BoolResponse>
{
    public MessagesSendReactionQuery(final VkApiClient client, final GroupActor actor, final Long peerId, final Integer cmid, final Integer reactionId) {
        super(client, "messages.sendReaction", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.peerId(peerId);
        this.cmid(cmid);
        this.reactionId(reactionId);
    }
    
    public MessagesSendReactionQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "messages.sendReaction", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    public MessagesSendReactionQuery(final VkApiClient client, final UserActor actor, final Long peerId, final Integer cmid, final Integer reactionId) {
        super(client, "messages.sendReaction", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.peerId(peerId);
        this.cmid(cmid);
        this.reactionId(reactionId);
    }
    
    public MessagesSendReactionQuery(final VkApiClient client, final UserActor actor) {
        super(client, "messages.sendReaction", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("peer_id")
    public MessagesSendReactionQuery peerId(final Long value) {
        return ((AbstractQueryBuilder<MessagesSendReactionQuery, R>)this).unsafeParam("peer_id", value);
    }
    
    @ApiParam("cmid")
    public MessagesSendReactionQuery cmid(final Integer value) {
        return ((AbstractQueryBuilder<MessagesSendReactionQuery, R>)this).unsafeParam("cmid", (int)value);
    }
    
    @ApiParam("reaction_id")
    public MessagesSendReactionQuery reactionId(final Integer value) {
        return ((AbstractQueryBuilder<MessagesSendReactionQuery, R>)this).unsafeParam("reaction_id", (int)value);
    }
    
    @Override
    protected MessagesSendReactionQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("reaction_id", "peer_id", "cmid", "access_token");
    }
}
