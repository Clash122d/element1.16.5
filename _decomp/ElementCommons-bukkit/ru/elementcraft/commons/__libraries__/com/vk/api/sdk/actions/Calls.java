// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.calls.CallsStartQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.calls.CallsForceFinishQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Calls extends AbstractAction
{
    public Calls(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("calls.forceFinish")
    public CallsForceFinishQuery forceFinish(final UserActor actor, final String callId) {
        return new CallsForceFinishQuery(this.getClient(), actor, callId);
    }
    
    @ApiMethod("calls.forceFinish")
    public CallsForceFinishQuery forceFinish(final UserActor actor) {
        return new CallsForceFinishQuery(this.getClient(), actor);
    }
    
    @ApiMethod("calls.start")
    public CallsStartQuery start(final UserActor actor) {
        return new CallsStartQuery(this.getClient(), actor);
    }
}
