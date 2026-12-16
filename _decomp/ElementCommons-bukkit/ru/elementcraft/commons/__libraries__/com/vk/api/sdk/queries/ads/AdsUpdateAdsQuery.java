// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads;

import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.responses.UpdateAdsResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdsUpdateAdsQuery extends AbstractQueryBuilder<AdsUpdateAdsQuery, List<UpdateAdsResponse>>
{
    public AdsUpdateAdsQuery(final VkApiClient client, final UserActor actor, final Integer accountId, final String data) {
        super(client, "ads.updateAds", Utils.buildParametrizedType(List.class, UpdateAdsResponse.class));
        this.accessToken(actor.getAccessToken());
        this.accountId(accountId);
        this.data(data);
    }
    
    public AdsUpdateAdsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "ads.updateAds", Utils.buildParametrizedType(List.class, UpdateAdsResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("account_id")
    public AdsUpdateAdsQuery accountId(final Integer value) {
        return ((AbstractQueryBuilder<AdsUpdateAdsQuery, R>)this).unsafeParam("account_id", (int)value);
    }
    
    @ApiParam("data")
    public AdsUpdateAdsQuery data(final String value) {
        return ((AbstractQueryBuilder<AdsUpdateAdsQuery, R>)this).unsafeParam("data", value);
    }
    
    @Override
    protected AdsUpdateAdsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("data", "account_id", "access_token");
    }
}
