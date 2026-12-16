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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class CallsForceFinishQuery extends AbstractQueryBuilder<CallsForceFinishQuery, OkResponse>
{
    public CallsForceFinishQuery(final VkApiClient client, final UserActor actor, final String callId) {
        super(client, "calls.forceFinish", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.callId(callId);
    }
    
    public CallsForceFinishQuery(final VkApiClient client, final UserActor actor) {
        super(client, "calls.forceFinish", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("call_id")
    public CallsForceFinishQuery callId(final String value) {
        return ((AbstractQueryBuilder<CallsForceFinishQuery, R>)this).unsafeParam("call_id", value);
    }
    
    @Override
    protected CallsForceFinishQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("call_id", "access_token");
    }
}
