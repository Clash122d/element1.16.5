// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.events.longpoll;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;

public abstract class UserLongPollApi extends LongPollApi
{
    private final UserActor actor;
    private final Long groupId;
    
    protected UserLongPollApi(final VkApiClient client, final UserActor actor, final Long groupId, final int waitTime) {
        super(client, waitTime);
        this.actor = actor;
        this.groupId = groupId;
    }
    
    public void run() {
        super.run(this.actor, this.groupId);
    }
}
