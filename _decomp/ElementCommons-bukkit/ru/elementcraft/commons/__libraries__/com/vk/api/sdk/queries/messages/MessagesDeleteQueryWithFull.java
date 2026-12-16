// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages;

import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.responses.DeleteFullResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesDeleteQueryWithFull extends AbstractQueryBuilder<MessagesDeleteQueryWithFull, List<DeleteFullResponse>>
{
    public MessagesDeleteQueryWithFull(final VkApiClient client, final GroupActor actor) {
        super(client, "messages.delete", Utils.buildParametrizedType(List.class, DeleteFullResponse.class));
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public MessagesDeleteQueryWithFull(final VkApiClient client, final UserActor actor) {
        super(client, "messages.delete", Utils.buildParametrizedType(List.class, DeleteFullResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("spam")
    public MessagesDeleteQueryWithFull spam(final Boolean value) {
        return ((AbstractQueryBuilder<MessagesDeleteQueryWithFull, R>)this).unsafeParam("spam", (boolean)value);
    }
    
    @ApiParam("reason")
    public MessagesDeleteQueryWithFull reason(final Integer value) {
        return ((AbstractQueryBuilder<MessagesDeleteQueryWithFull, R>)this).unsafeParam("reason", (int)value);
    }
    
    @ApiParam("group_id")
    public MessagesDeleteQueryWithFull groupId(final Long value) {
        return ((AbstractQueryBuilder<MessagesDeleteQueryWithFull, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("delete_for_all")
    public MessagesDeleteQueryWithFull deleteForAll(final Boolean value) {
        return ((AbstractQueryBuilder<MessagesDeleteQueryWithFull, R>)this).unsafeParam("delete_for_all", (boolean)value);
    }
    
    @ApiParam("peer_id")
    public MessagesDeleteQueryWithFull peerId(final Long value) {
        return ((AbstractQueryBuilder<MessagesDeleteQueryWithFull, R>)this).unsafeParam("peer_id", value);
    }
    
    @ApiParam("message_ids")
    public MessagesDeleteQueryWithFull messageIds(final Integer... value) {
        return ((AbstractQueryBuilder<MessagesDeleteQueryWithFull, R>)this).unsafeParam("message_ids", value);
    }
    
    @ApiParam("message_ids")
    public MessagesDeleteQueryWithFull messageIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<MessagesDeleteQueryWithFull, R>)this).unsafeParam("message_ids", value);
    }
    
    @ApiParam("cmids")
    public MessagesDeleteQueryWithFull cmids(final Integer... value) {
        return ((AbstractQueryBuilder<MessagesDeleteQueryWithFull, R>)this).unsafeParam("cmids", value);
    }
    
    @ApiParam("cmids")
    public MessagesDeleteQueryWithFull cmids(final List<Integer> value) {
        return ((AbstractQueryBuilder<MessagesDeleteQueryWithFull, R>)this).unsafeParam("cmids", value);
    }
    
    @Override
    protected MessagesDeleteQueryWithFull getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
