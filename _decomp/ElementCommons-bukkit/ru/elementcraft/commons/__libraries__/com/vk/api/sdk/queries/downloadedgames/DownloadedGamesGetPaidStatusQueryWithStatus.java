// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.downloadedgames;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.downloadedgames.responses.PaidStatusResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class DownloadedGamesGetPaidStatusQueryWithStatus extends AbstractQueryBuilder<DownloadedGamesGetPaidStatusQueryWithStatus, PaidStatusResponse>
{
    public DownloadedGamesGetPaidStatusQueryWithStatus(final VkApiClient client, final UserActor actor) {
        super(client, "downloadedGames.getPaidStatus", PaidStatusResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("user_id")
    public DownloadedGamesGetPaidStatusQueryWithStatus userId(final Long value) {
        return ((AbstractQueryBuilder<DownloadedGamesGetPaidStatusQueryWithStatus, R>)this).unsafeParam("user_id", value);
    }
    
    @Override
    protected DownloadedGamesGetPaidStatusQueryWithStatus getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
