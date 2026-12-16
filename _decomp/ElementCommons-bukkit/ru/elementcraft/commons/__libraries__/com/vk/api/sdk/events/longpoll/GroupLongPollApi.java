// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.events.longpoll;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;

public abstract class GroupLongPollApi extends LongPollApi
{
    private final GroupActor actor;
    
    protected GroupLongPollApi(final VkApiClient client, final GroupActor actor, final int waitTime) {
        super(client, waitTime);
        this.actor = actor;
    }
    
    public void run() {
        super.run(this.actor);
    }
}
