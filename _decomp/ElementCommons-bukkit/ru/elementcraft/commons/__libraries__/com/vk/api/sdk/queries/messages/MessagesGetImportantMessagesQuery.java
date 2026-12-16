// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.UserGroupFields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses.GetImportantMessagesResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesGetImportantMessagesQuery extends AbstractQueryBuilder<MessagesGetImportantMessagesQuery, GetImportantMessagesResponse>
{
    public MessagesGetImportantMessagesQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "messages.getImportantMessages", GetImportantMessagesResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public MessagesGetImportantMessagesQuery(final VkApiClient client, final UserActor actor) {
        super(client, "messages.getImportantMessages", GetImportantMessagesResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("count")
    public MessagesGetImportantMessagesQuery count(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetImportantMessagesQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("offset")
    public MessagesGetImportantMessagesQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetImportantMessagesQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("start_message_id")
    public MessagesGetImportantMessagesQuery startMessageId(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetImportantMessagesQuery, R>)this).unsafeParam("start_message_id", (int)value);
    }
    
    @ApiParam("preview_length")
    public MessagesGetImportantMessagesQuery previewLength(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetImportantMessagesQuery, R>)this).unsafeParam("preview_length", (int)value);
    }
    
    @ApiParam("extended")
    public MessagesGetImportantMessagesQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<MessagesGetImportantMessagesQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("group_id")
    public MessagesGetImportantMessagesQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<MessagesGetImportantMessagesQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("fields")
    public MessagesGetImportantMessagesQuery fields(final UserGroupFields... value) {
        return ((AbstractQueryBuilder<MessagesGetImportantMessagesQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public MessagesGetImportantMessagesQuery fields(final List<UserGroupFields> value) {
        return ((AbstractQueryBuilder<MessagesGetImportantMessagesQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected MessagesGetImportantMessagesQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
