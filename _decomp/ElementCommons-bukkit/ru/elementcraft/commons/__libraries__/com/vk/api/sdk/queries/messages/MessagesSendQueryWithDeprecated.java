// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.SendIntent;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.Keyboard;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.Forward;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesSendQueryWithDeprecated extends AbstractQueryBuilder<MessagesSendQueryWithDeprecated, Integer>
{
    public MessagesSendQueryWithDeprecated(final VkApiClient client, final GroupActor actor) {
        super(client, "messages.send", Integer.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public MessagesSendQueryWithDeprecated(final VkApiClient client, final UserActor actor) {
        super(client, "messages.send", Integer.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("user_id")
    public MessagesSendQueryWithDeprecated userId(final Long value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithDeprecated, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("random_id")
    public MessagesSendQueryWithDeprecated randomId(final Integer value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithDeprecated, R>)this).unsafeParam("random_id", (int)value);
    }
    
    @ApiParam("peer_id")
    public MessagesSendQueryWithDeprecated peerId(final Long value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithDeprecated, R>)this).unsafeParam("peer_id", value);
    }
    
    @ApiParam("domain")
    public MessagesSendQueryWithDeprecated domain(final String value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithDeprecated, R>)this).unsafeParam("domain", value);
    }
    
    @ApiParam("chat_id")
    public MessagesSendQueryWithDeprecated chatId(final Integer value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithDeprecated, R>)this).unsafeParam("chat_id", (int)value);
    }
    
    @ApiParam("message")
    public MessagesSendQueryWithDeprecated message(final String value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithDeprecated, R>)this).unsafeParam("message", value);
    }
    
    @ApiParam("lat")
    public MessagesSendQueryWithDeprecated lat(final Number value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithDeprecated, R>)this).unsafeParam("lat", new Number[] { value });
    }
    
    @ApiParam("long")
    public MessagesSendQueryWithDeprecated lng(final Number value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithDeprecated, R>)this).unsafeParam("long", new Number[] { value });
    }
    
    @ApiParam("attachment")
    public MessagesSendQueryWithDeprecated attachment(final String value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithDeprecated, R>)this).unsafeParam("attachment", value);
    }
    
    @ApiParam("reply_to")
    public MessagesSendQueryWithDeprecated replyTo(final Integer value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithDeprecated, R>)this).unsafeParam("reply_to", (int)value);
    }
    
    @ApiParam("forward")
    public MessagesSendQueryWithDeprecated forward(final Forward value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithDeprecated, R>)this).unsafeParam("forward", new Forward[] { value });
    }
    
    @ApiParam("sticker_id")
    public MessagesSendQueryWithDeprecated stickerId(final Integer value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithDeprecated, R>)this).unsafeParam("sticker_id", (int)value);
    }
    
    @ApiParam("group_id")
    public MessagesSendQueryWithDeprecated groupId(final Long value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithDeprecated, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("keyboard")
    public MessagesSendQueryWithDeprecated keyboard(final Keyboard value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithDeprecated, R>)this).unsafeParam("keyboard", new Keyboard[] { value });
    }
    
    @ApiParam("template")
    public MessagesSendQueryWithDeprecated template(final String value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithDeprecated, R>)this).unsafeParam("template", value);
    }
    
    @ApiParam("payload")
    public MessagesSendQueryWithDeprecated payload(final String value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithDeprecated, R>)this).unsafeParam("payload", value);
    }
    
    @ApiParam("content_source")
    public MessagesSendQueryWithDeprecated contentSource(final String value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithDeprecated, R>)this).unsafeParam("content_source", value);
    }
    
    @ApiParam("dont_parse_links")
    public MessagesSendQueryWithDeprecated dontParseLinks(final Boolean value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithDeprecated, R>)this).unsafeParam("dont_parse_links", (boolean)value);
    }
    
    @ApiParam("disable_mentions")
    public MessagesSendQueryWithDeprecated disableMentions(final Boolean value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithDeprecated, R>)this).unsafeParam("disable_mentions", (boolean)value);
    }
    
    @ApiParam("intent")
    public MessagesSendQueryWithDeprecated intent(final SendIntent value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithDeprecated, R>)this).unsafeParam("intent", (EnumParam)value);
    }
    
    @ApiParam("subscribe_id")
    public MessagesSendQueryWithDeprecated subscribeId(final Integer value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithDeprecated, R>)this).unsafeParam("subscribe_id", (int)value);
    }
    
    @ApiParam("peer_ids")
    public MessagesSendQueryWithDeprecated peerIds(final Long... value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithDeprecated, R>)this).unsafeParam("peer_ids", value);
    }
    
    @ApiParam("peer_ids")
    public MessagesSendQueryWithDeprecated peerIds(final List<Long> value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithDeprecated, R>)this).unsafeParam("peer_ids", value);
    }
    
    @ApiParam("forward_messages")
    public MessagesSendQueryWithDeprecated forwardMessages(final Integer... value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithDeprecated, R>)this).unsafeParam("forward_messages", value);
    }
    
    @ApiParam("forward_messages")
    public MessagesSendQueryWithDeprecated forwardMessages(final List<Integer> value) {
        return ((AbstractQueryBuilder<MessagesSendQueryWithDeprecated, R>)this).unsafeParam("forward_messages", value);
    }
    
    @Override
    protected MessagesSendQueryWithDeprecated getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
