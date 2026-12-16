// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.auth.AuthRestoreQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Auth extends AbstractAction
{
    public Auth(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("auth.restore")
    public AuthRestoreQuery restore(final UserActor actor, final String phone, final String lastName) {
        return new AuthRestoreQuery(this.getClient(), actor, phone, lastName);
    }
    
    @ApiMethod("auth.restore")
    public AuthRestoreQuery restore(final UserActor actor) {
        return new AuthRestoreQuery(this.getClient(), actor);
    }
    
    @ApiMethod("auth.restore")
    public AuthRestoreQuery restore(final String phone, final String lastName) {
        return new AuthRestoreQuery(this.getClient(), phone, lastName);
    }
    
    @ApiMethod("auth.restore")
    public AuthRestoreQuery restore() {
        return new AuthRestoreQuery(this.getClient());
    }
    
    @ApiMethod("auth.restore")
    public AuthRestoreQuery restore(final ServiceActor actor, final String phone, final String lastName) {
        return new AuthRestoreQuery(this.getClient(), actor, phone, lastName);
    }
    
    @ApiMethod("auth.restore")
    public AuthRestoreQuery restore(final ServiceActor actor) {
        return new AuthRestoreQuery(this.getClient(), actor);
    }
}
