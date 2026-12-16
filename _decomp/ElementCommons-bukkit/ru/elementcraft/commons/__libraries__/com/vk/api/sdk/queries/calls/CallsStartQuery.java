// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.calls;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.calls.responses.StartResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class CallsStartQuery extends AbstractQueryBuilder<CallsStartQuery, StartResponse>
{
    public CallsStartQuery(final VkApiClient client, final UserActor actor) {
        super(client, "calls.start", StartResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public CallsStartQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<CallsStartQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @Override
    protected CallsStartQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
