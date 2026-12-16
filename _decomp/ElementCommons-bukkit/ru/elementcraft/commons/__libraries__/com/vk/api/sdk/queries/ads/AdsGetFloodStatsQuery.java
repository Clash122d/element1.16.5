// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.responses.GetFloodStatsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdsGetFloodStatsQuery extends AbstractQueryBuilder<AdsGetFloodStatsQuery, GetFloodStatsResponse>
{
    public AdsGetFloodStatsQuery(final VkApiClient client, final UserActor actor, final Integer accountId) {
        super(client, "ads.getFloodStats", GetFloodStatsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.accountId(accountId);
    }
    
    public AdsGetFloodStatsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "ads.getFloodStats", GetFloodStatsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("account_id")
    public AdsGetFloodStatsQuery accountId(final Integer value) {
        return ((AbstractQueryBuilder<AdsGetFloodStatsQuery, R>)this).unsafeParam("account_id", (int)value);
    }
    
    @Override
    protected AdsGetFloodStatsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("account_id", "access_token");
    }
}
