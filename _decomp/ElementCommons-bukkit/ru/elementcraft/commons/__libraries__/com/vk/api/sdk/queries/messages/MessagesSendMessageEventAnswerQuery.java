// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesSendMessageEventAnswerQuery extends AbstractQueryBuilder<MessagesSendMessageEventAnswerQuery, OkResponse>
{
    public MessagesSendMessageEventAnswerQuery(final VkApiClient client, final GroupActor actor, final String eventId, final Long userId, final Long peerId) {
        super(client, "messages.sendMessageEventAnswer", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.eventId(eventId);
        this.userId(userId);
        this.peerId(peerId);
    }
    
    public MessagesSendMessageEventAnswerQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "messages.sendMessageEventAnswer", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("event_id")
    public MessagesSendMessageEventAnswerQuery eventId(final String value) {
        return ((AbstractQueryBuilder<MessagesSendMessageEventAnswerQuery, R>)this).unsafeParam("event_id", value);
    }
    
    @ApiParam("user_id")
    public MessagesSendMessageEventAnswerQuery userId(final Long value) {
        return ((AbstractQueryBuilder<MessagesSendMessageEventAnswerQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("peer_id")
    public MessagesSendMessageEventAnswerQuery peerId(final Long value) {
        return ((AbstractQueryBuilder<MessagesSendMessageEventAnswerQuery, R>)this).unsafeParam("peer_id", value);
    }
    
    @ApiParam("event_data")
    public MessagesSendMessageEventAnswerQuery eventData(final String value) {
        return ((AbstractQueryBuilder<MessagesSendMessageEventAnswerQuery, R>)this).unsafeParam("event_data", value);
    }
    
    @Override
    protected MessagesSendMessageEventAnswerQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("peer_id", "event_id", "user_id", "access_token");
    }
}
