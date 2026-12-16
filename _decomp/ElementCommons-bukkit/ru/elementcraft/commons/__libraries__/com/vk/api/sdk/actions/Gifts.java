// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.gifts.GiftsGetQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class Gifts extends AbstractAction
{
    public Gifts(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("gifts.get")
    public GiftsGetQuery get(final UserActor actor) {
        return new GiftsGetQuery(this.getClient(), actor);
    }
}
