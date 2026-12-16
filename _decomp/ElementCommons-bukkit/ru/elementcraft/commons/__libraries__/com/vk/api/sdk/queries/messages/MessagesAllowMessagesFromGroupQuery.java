// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.messages;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MessagesAllowMessagesFromGroupQuery extends AbstractQueryBuilder<MessagesAllowMessagesFromGroupQuery, OkResponse>
{
    public MessagesAllowMessagesFromGroupQuery(final VkApiClient client, final UserActor actor, final Long groupId) {
        super(client, "messages.allowMessagesFromGroup", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
    }
    
    public MessagesAllowMessagesFromGroupQuery(final VkApiClient client, final UserActor actor) {
        super(client, "messages.allowMessagesFromGroup", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public MessagesAllowMessagesFromGroupQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<MessagesAllowMessagesFromGroupQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("key")
    public MessagesAllowMessagesFromGroupQuery key(final String value) {
        return ((AbstractQueryBuilder<MessagesAllowMessagesFromGroupQuery, R>)this).unsafeParam("key", value);
    }
    
    @Override
    protected MessagesAllowMessagesFromGroupQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "access_token");
    }
}
