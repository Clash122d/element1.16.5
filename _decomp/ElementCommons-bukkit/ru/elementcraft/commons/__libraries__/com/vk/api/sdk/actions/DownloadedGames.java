// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiMethod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.downloadedgames.DownloadedGamesGetPaidStatusQueryWithStatus;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class DownloadedGames extends AbstractAction
{
    public DownloadedGames(final VkApiClient client) {
        super(client);
    }
    
    @ApiMethod("downloadedGames.getPaidStatus")
    public DownloadedGamesGetPaidStatusQueryWithStatus getPaidStatusStatus(final UserActor actor) {
        return new DownloadedGamesGetPaidStatusQueryWithStatus(this.getClient(), actor);
    }
}
