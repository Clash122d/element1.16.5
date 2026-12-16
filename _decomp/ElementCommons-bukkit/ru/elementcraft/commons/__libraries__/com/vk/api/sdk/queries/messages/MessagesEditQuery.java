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

public class MessagesEditQuery extends AbstractQueryBuilder<MessagesEditQuery, BoolResponse>
{
    public MessagesEditQuery(final VkApiClient client, final GroupActor actor, final Long peerId) {
        super(client, "messages.edit", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.peerId(peerId);
    }
    
    public MessagesEditQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "messages.edit", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public MessagesEditQuery(final VkApiClient client, final UserActor actor, final Long peerId) {
        super(client, "messages.edit", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.peerId(peerId);
    }
    
    public MessagesEditQuery(final VkApiClient client, final UserActor actor) {
        super(client, "messages.edit", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("peer_id")
    public MessagesEditQuery peerId(final Long value) {
        return ((AbstractQueryBuilder<MessagesEditQuery, R>)this).unsafeParam("peer_id", value);
    }
    
    @ApiParam("message")
    public MessagesEditQuery message(final String value) {
        return ((AbstractQueryBuilder<MessagesEditQuery, R>)this).unsafeParam("message", value);
    }
    
    @ApiParam("lat")
    public MessagesEditQuery lat(final Number value) {
        return ((AbstractQueryBuilder<MessagesEditQuery, R>)this).unsafeParam("lat", new Number[] { value });
    }
    
    @ApiParam("long")
    public MessagesEditQuery lng(final Number value) {
        return ((AbstractQueryBuilder<MessagesEditQuery, R>)this).unsafeParam("long", new Number[] { value });
    }
    
    @ApiParam("attachment")
    public MessagesEditQuery attachment(final String value) {
        return ((AbstractQueryBuilder<MessagesEditQuery, R>)this).unsafeParam("attachment", value);
    }
    
    @ApiParam("keep_forward_messages")
    public MessagesEditQuery keepForwardMessages(final Boolean value) {
        return ((AbstractQueryBuilder<MessagesEditQuery, R>)this).unsafeParam("keep_forward_messages", (boolean)value);
    }
    
    @ApiParam("keep_snippets")
    public MessagesEditQuery keepSnippets(final Boolean value) {
        return ((AbstractQueryBuilder<MessagesEditQuery, R>)this).unsafeParam("keep_snippets", (boolean)value);
    }
    
    @ApiParam("group_id")
    public MessagesEditQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<MessagesEditQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("dont_parse_links")
    public MessagesEditQuery dontParseLinks(final Boolean value) {
        return ((AbstractQueryBuilder<MessagesEditQuery, R>)this).unsafeParam("dont_parse_links", (boolean)value);
    }
    
    @ApiParam("disable_mentions")
    public MessagesEditQuery disableMentions(final Boolean value) {
        return ((AbstractQueryBuilder<MessagesEditQuery, R>)this).unsafeParam("disable_mentions", (boolean)value);
    }
    
    @ApiParam("message_id")
    public MessagesEditQuery messageId(final Integer value) {
        return ((AbstractQueryBuilder<MessagesEditQuery, R>)this).unsafeParam("message_id", (int)value);
    }
    
    @ApiParam("cmid")
    public MessagesEditQuery cmid(final Integer value) {
        return ((AbstractQueryBuilder<MessagesEditQuery, R>)this).unsafeParam("cmid", (int)value);
    }
    
    @ApiParam("template")
    public MessagesEditQuery template(final String value) {
        return ((AbstractQueryBuilder<MessagesEditQuery, R>)this).unsafeParam("template", value);
    }
    
    @ApiParam("keyboard")
    public MessagesEditQuery keyboard(final String value) {
        return ((AbstractQueryBuilder<MessagesEditQuery, R>)this).unsafeParam("keyboard", value);
    }
    
    @Override
    protected MessagesEditQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("peer_id", "access_token");
    }
}
