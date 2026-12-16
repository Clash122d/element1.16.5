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

public class MessagesRestoreQuery extends AbstractQueryBuilder<MessagesRestoreQuery, OkResponse>
{
    public MessagesRestoreQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "messages.restore", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public MessagesRestoreQuery(final VkApiClient client, final UserActor actor) {
        super(client, "messages.restore", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("message_id")
    public MessagesRestoreQuery messageId(final Integer value) {
        return ((AbstractQueryBuilder<MessagesRestoreQuery, R>)this).unsafeParam("message_id", (int)value);
    }
    
    @ApiParam("group_id")
    public MessagesRestoreQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<MessagesRestoreQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("cmid")
    public MessagesRestoreQuery cmid(final Integer value) {
        return ((AbstractQueryBuilder<MessagesRestoreQuery, R>)this).unsafeParam("cmid", (int)value);
    }
    
    @ApiParam("peer_id")
    public MessagesRestoreQuery peerId(final Long value) {
        return ((AbstractQueryBuilder<MessagesRestoreQuery, R>)this).unsafeParam("peer_id", value);
    }
    
    @Override
    protected MessagesRestoreQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
