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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses.GetImportantMessagesExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesGetImportantMessagesQueryWithExtended extends AbstractQueryBuilder<MessagesGetImportantMessagesQueryWithExtended, GetImportantMessagesExtendedResponse>
{
    public MessagesGetImportantMessagesQueryWithExtended(final VkApiClient client, final GroupActor actor) {
        super(client, "messages.getImportantMessages", GetImportantMessagesExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.extended(true);
    }
    
    public MessagesGetImportantMessagesQueryWithExtended(final VkApiClient client, final UserActor actor) {
        super(client, "messages.getImportantMessages", GetImportantMessagesExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.extended(true);
    }
    
    @ApiParam("count")
    public MessagesGetImportantMessagesQueryWithExtended count(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetImportantMessagesQueryWithExtended, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("offset")
    public MessagesGetImportantMessagesQueryWithExtended offset(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetImportantMessagesQueryWithExtended, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("start_message_id")
    public MessagesGetImportantMessagesQueryWithExtended startMessageId(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetImportantMessagesQueryWithExtended, R>)this).unsafeParam("start_message_id", (int)value);
    }
    
    @ApiParam("preview_length")
    public MessagesGetImportantMessagesQueryWithExtended previewLength(final Integer value) {
        return ((AbstractQueryBuilder<MessagesGetImportantMessagesQueryWithExtended, R>)this).unsafeParam("preview_length", (int)value);
    }
    
    @ApiParam("extended")
    protected MessagesGetImportantMessagesQueryWithExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<MessagesGetImportantMessagesQueryWithExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("group_id")
    public MessagesGetImportantMessagesQueryWithExtended groupId(final Long value) {
        return ((AbstractQueryBuilder<MessagesGetImportantMessagesQueryWithExtended, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("fields")
    public MessagesGetImportantMessagesQueryWithExtended fields(final UserGroupFields... value) {
        return ((AbstractQueryBuilder<MessagesGetImportantMessagesQueryWithExtended, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public MessagesGetImportantMessagesQueryWithExtended fields(final List<UserGroupFields> value) {
        return ((AbstractQueryBuilder<MessagesGetImportantMessagesQueryWithExtended, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected MessagesGetImportantMessagesQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
