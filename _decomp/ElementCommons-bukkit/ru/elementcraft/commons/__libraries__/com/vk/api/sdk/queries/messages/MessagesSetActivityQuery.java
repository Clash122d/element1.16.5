// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages.SetActivityType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesSetActivityQuery extends AbstractQueryBuilder<MessagesSetActivityQuery, OkResponse>
{
    public MessagesSetActivityQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "messages.setActivity", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public MessagesSetActivityQuery(final VkApiClient client, final UserActor actor) {
        super(client, "messages.setActivity", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("user_id")
    public MessagesSetActivityQuery userId(final Long value) {
        return ((AbstractQueryBuilder<MessagesSetActivityQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("type")
    public MessagesSetActivityQuery type(final SetActivityType value) {
        return ((AbstractQueryBuilder<MessagesSetActivityQuery, R>)this).unsafeParam("type", (EnumParam)value);
    }
    
    @ApiParam("peer_id")
    public MessagesSetActivityQuery peerId(final Long value) {
        return ((AbstractQueryBuilder<MessagesSetActivityQuery, R>)this).unsafeParam("peer_id", value);
    }
    
    @ApiParam("group_id")
    public MessagesSetActivityQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<MessagesSetActivityQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @Override
    protected MessagesSetActivityQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
