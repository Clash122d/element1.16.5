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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.responses.GetRejectionReasonResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdsGetRejectionReasonQuery extends AbstractQueryBuilder<AdsGetRejectionReasonQuery, GetRejectionReasonResponse>
{
    public AdsGetRejectionReasonQuery(final VkApiClient client, final UserActor actor, final Integer accountId, final Integer adId) {
        super(client, "ads.getRejectionReason", GetRejectionReasonResponse.class);
        this.accessToken(actor.getAccessToken());
        this.accountId(accountId);
        this.adId(adId);
    }
    
    public AdsGetRejectionReasonQuery(final VkApiClient client, final UserActor actor) {
        super(client, "ads.getRejectionReason", GetRejectionReasonResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("account_id")
    public AdsGetRejectionReasonQuery accountId(final Integer value) {
        return ((AbstractQueryBuilder<AdsGetRejectionReasonQuery, R>)this).unsafeParam("account_id", (int)value);
    }
    
    @ApiParam("ad_id")
    public AdsGetRejectionReasonQuery adId(final Integer value) {
        return ((AbstractQueryBuilder<AdsGetRejectionReasonQuery, R>)this).unsafeParam("ad_id", (int)value);
    }
    
    @Override
    protected AdsGetRejectionReasonQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("ad_id", "account_id", "access_token");
    }
}
