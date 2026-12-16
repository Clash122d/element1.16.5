// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.status;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.status.responses.GetResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class StatusGetQuery extends AbstractQueryBuilder<StatusGetQuery, GetResponse>
{
    public StatusGetQuery(final VkApiClient client, final UserActor actor) {
        super(client, "status.get", GetResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("user_id")
    public StatusGetQuery userId(final Long value) {
        return ((AbstractQueryBuilder<StatusGetQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("group_id")
    public StatusGetQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<StatusGetQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @Override
    protected StatusGetQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
