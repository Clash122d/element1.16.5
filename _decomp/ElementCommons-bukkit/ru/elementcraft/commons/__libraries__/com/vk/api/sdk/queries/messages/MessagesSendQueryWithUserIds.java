// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages;

import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.SendIntent;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.Keyboard;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.Forward;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses.SendUserIdsResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesSendQueryWithUserIds extends AbstractQueryBuilder<MessagesSendQueryWithUserIds, List<SendUserIdsResponse>>
{
    public MessagesSendQueryWithUserIds(final VkApiClient client, final GroupActor actor) {
        super(client, "messages.send", Utils.buildParametrizedType(List.class, SendUserIdsResponse.class));
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public MessagesSendQueryWithUserIds(final VkApiClient client, final UserActor actor) {
        super(client, "messages.send", Utils.buildParametrizedType(List.class, SendUserIdsResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("user_id")
    public MessagesSendQueryWithUserIds userId(final Long value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithUserIds, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("random_id")
    public MessagesSendQueryWithUserIds randomId(final Integer value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithUserIds, R>)this).unsafeParam("random_id", (int)value);
    }
    
    @ApiParam("peer_id")
    public MessagesSendQueryWithUserIds peerId(final Long value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithUserIds, R>)this).unsafeParam("peer_id", value);
    }
    
    @ApiParam("domain")
    public MessagesSendQueryWithUserIds domain(final String value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithUserIds, R>)this).unsafeParam("domain", value);
    }
    
    @ApiParam("chat_id")
    public MessagesSendQueryWithUserIds chatId(final Integer value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithUserIds, R>)this).unsafeParam("chat_id", (int)value);
    }
    
    @ApiParam("message")
    public MessagesSendQueryWithUserIds message(final String value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithUserIds, R>)this).unsafeParam("message", value);
    }
    
    @ApiParam("lat")
    public MessagesSendQueryWithUserIds lat(final Number value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithUserIds, R>)this).unsafeParam("lat", new Number[] { value });
    }
    
    @ApiParam("long")
    public MessagesSendQueryWithUserIds lng(final Number value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithUserIds, R>)this).unsafeParam("long", new Number[] { value });
    }
    
    @ApiParam("attachment")
    public MessagesSendQueryWithUserIds attachment(final String value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithUserIds, R>)this).unsafeParam("attachment", value);
    }
    
    @ApiParam("reply_to")
    public MessagesSendQueryWithUserIds replyTo(final Integer value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithUserIds, R>)this).unsafeParam("reply_to", (int)value);
    }
    
    @ApiParam("forward")
    public MessagesSendQueryWithUserIds forward(final Forward value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithUserIds, R>)this).unsafeParam("forward", new Forward[] { value });
    }
    
    @ApiParam("sticker_id")
    public MessagesSendQueryWithUserIds stickerId(final Integer value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithUserIds, R>)this).unsafeParam("sticker_id", (int)value);
    }
    
    @ApiParam("group_id")
    public MessagesSendQueryWithUserIds groupId(final Long value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithUserIds, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("keyboard")
    public MessagesSendQueryWithUserIds keyboard(final Keyboard value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithUserIds, R>)this).unsafeParam("keyboard", new Keyboard[] { value });
    }
    
    @ApiParam("template")
    public MessagesSendQueryWithUserIds template(final String value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithUserIds, R>)this).unsafeParam("template", value);
    }
    
    @ApiParam("payload")
    public MessagesSendQueryWithUserIds payload(final String value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithUserIds, R>)this).unsafeParam("payload", value);
    }
    
    @ApiParam("content_source")
    public MessagesSendQueryWithUserIds contentSource(final String value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithUserIds, R>)this).unsafeParam("content_source", value);
    }
    
    @ApiParam("dont_parse_links")
    public MessagesSendQueryWithUserIds dontParseLinks(final Boolean value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithUserIds, R>)this).unsafeParam("dont_parse_links", (boolean)value);
    }
    
    @ApiParam("disable_mentions")
    public MessagesSendQueryWithUserIds disableMentions(final Boolean value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithUserIds, R>)this).unsafeParam("disable_mentions", (boolean)value);
    }
    
    @ApiParam("intent")
    public MessagesSendQueryWithUserIds intent(final SendIntent value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithUserIds, R>)this).unsafeParam("intent", (EnumParam)value);
    }
    
    @ApiParam("subscribe_id")
    public MessagesSendQueryWithUserIds subscribeId(final Integer value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithUserIds, R>)this).unsafeParam("subscribe_id", (int)value);
    }
    
    @ApiParam("peer_ids")
    public MessagesSendQueryWithUserIds peerIds(final Long... value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithUserIds, R>)this).unsafeParam("peer_ids", value);
    }
    
    @ApiParam("peer_ids")
    public MessagesSendQueryWithUserIds peerIds(final List<Long> value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithUserIds, R>)this).unsafeParam("peer_ids", value);
    }
    
    @ApiParam("forward_messages")
    public MessagesSendQueryWithUserIds forwardMessages(final Integer... value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithUserIds, R>)this).unsafeParam("forward_messages", value);
    }
    
    @ApiParam("forward_messages")
    public MessagesSendQueryWithUserIds forwardMessages(final List<Integer> value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithUserIds, R>)this).unsafeParam("forward_messages", value);
    }
    
    @Override
    protected MessagesSendQueryWithUserIds getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
