// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.GetHistoryAttachmentsMediaType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses.GetHistoryAttachmentsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesGetHistoryAttachmentsQuery extends AbstractQueryBuilder<MessagesGetHistoryAttachmentsQuery, GetHistoryAttachmentsResponse>
{
    public MessagesGetHistoryAttachmentsQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "messages.getHistoryAttachments", GetHistoryAttachmentsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public MessagesGetHistoryAttachmentsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "messages.getHistoryAttachments", GetHistoryAttachmentsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public MessagesGetHistoryAttachmentsQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<MessagesGetHistoryAttachmentsQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("peer_id")
    public MessagesGetHistoryAttachmentsQuery peerId(final Long value) {
        return ((AbstractQueryBuilder<MessagesGetHistoryAttachmentsQuery, R>)this).unsafeParam("peer_id", value);
    }
    
    @ApiParam("cmid")
    public MessagesGetHistoryAttachmentsQuery cmid(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetHistoryAttachmentsQuery, R>)this).unsafeParam("cmid", (int)value);
    }
    
    @ApiParam("attachment_position")
    public MessagesGetHistoryAttachmentsQuery attachmentPosition(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetHistoryAttachmentsQuery, R>)this).unsafeParam("attachment_position", (int)value);
    }
    
    @ApiParam("offset")
    public MessagesGetHistoryAttachmentsQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetHistoryAttachmentsQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public MessagesGetHistoryAttachmentsQuery count(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetHistoryAttachmentsQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("extended")
    public MessagesGetHistoryAttachmentsQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<MessagesGetHistoryAttachmentsQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("max_forwards_level")
    public MessagesGetHistoryAttachmentsQuery maxForwardsLevel(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetHistoryAttachmentsQuery, R>)this).unsafeParam("max_forwards_level", (int)value);
    }
    
    @ApiParam("message_video")
    public MessagesGetHistoryAttachmentsQuery messageVideo(final Boolean value) {
        return ((AbstractQueryBuilder<MessagesGetHistoryAttachmentsQuery, R>)this).unsafeParam("message_video", (boolean)value);
    }
    
    @ApiParam("media_type")
    public MessagesGetHistoryAttachmentsQuery mediaType(final GetHistoryAttachmentsMediaType value) {
        return ((AbstractQueryBuilder<MessagesGetHistoryAttachmentsQuery, R>)this).unsafeParam("media_type", (EnumParam)value);
    }
    
    @ApiParam("start_from")
    public MessagesGetHistoryAttachmentsQuery startFrom(final String value) {
        return ((AbstractQueryBuilder<MessagesGetHistoryAttachmentsQuery, R>)this).unsafeParam("start_from", value);
    }
    
    @ApiParam("preserve_order")
    public MessagesGetHistoryAttachmentsQuery preserveOrder(final Boolean value) {
        return ((AbstractQueryBuilder<MessagesGetHistoryAttachmentsQuery, R>)this).unsafeParam("preserve_order", (boolean)value);
    }
    
    @ApiParam("photo_sizes")
    public MessagesGetHistoryAttachmentsQuery photoSizes(final Boolean value) {
        return ((AbstractQueryBuilder<MessagesGetHistoryAttachmentsQuery, R>)this).unsafeParam("photo_sizes", (boolean)value);
    }
    
    @ApiParam("attachment_types")
    public MessagesGetHistoryAttachmentsQuery attachmentTypes(final String... value) {
        return ((AbstractQueryBuilder<MessagesGetHistoryAttachmentsQuery, R>)this).unsafeParam("attachment_types", value);
    }
    
    @ApiParam("attachment_types")
    public MessagesGetHistoryAttachmentsQuery attachmentTypes(final List<String> value) {
        return ((AbstractQueryBuilder<MessagesGetHistoryAttachmentsQuery, R>)this).unsafeParam("attachment_types", value);
    }
    
    @ApiParam("fields")
    public MessagesGetHistoryAttachmentsQuery fields(final Fields... value) {
        return ((AbstractQueryBuilder<MessagesGetHistoryAttachmentsQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public MessagesGetHistoryAttachmentsQuery fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<MessagesGetHistoryAttachmentsQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected MessagesGetHistoryAttachmentsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
