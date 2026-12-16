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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class StatusSetQuery extends AbstractQueryBuilder<StatusSetQuery, OkResponse>
{
    public StatusSetQuery(final VkApiClient client, final UserActor actor) {
        super(client, "status.set", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("text")
    public StatusSetQuery text(final String value) {
        return ((AbstractQueryBuilder<StatusSetQuery, R>)this).unsafeParam("text", value);
    }
    
    @ApiParam("group_id")
    public StatusSetQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<StatusSetQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @Override
    protected StatusSetQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
