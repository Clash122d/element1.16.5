// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.status.StatusSetQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.status.StatusGetQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Status extends AbstractAction
{
    public Status(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("status.get")
    public StatusGetQuery get(final UserActor actor) {
        return new StatusGetQuery(this.getClient(), actor);
    }
    
    @ApiMethod("status.set")
    public StatusSetQuery set(final UserActor actor) {
        return new StatusSetQuery(this.getClient(), actor);
    }
}
