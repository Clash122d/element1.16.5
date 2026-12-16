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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.responses.GetAdsTargetingResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdsGetAdsTargetingQuery extends AbstractQueryBuilder<AdsGetAdsTargetingQuery, List<GetAdsTargetingResponse>>
{
    public AdsGetAdsTargetingQuery(final VkApiClient client, final UserActor actor, final Integer accountId) {
        super(client, "ads.getAdsTargeting", Utils.buildParametrizedType(List.class, GetAdsTargetingResponse.class));
        this.accessToken(actor.getAccessToken());
        this.accountId(accountId);
    }
    
    public AdsGetAdsTargetingQuery(final VkApiClient client, final UserActor actor) {
        super(client, "ads.getAdsTargeting", Utils.buildParametrizedType(List.class, GetAdsTargetingResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("account_id")
    public AdsGetAdsTargetingQuery accountId(final Integer value) {
        return ((AbstractQueryBuilder<AdsGetAdsTargetingQuery, R>)this).unsafeParam("account_id", (int)value);
    }
    
    @ApiParam("client_id")
    public AdsGetAdsTargetingQuery clientId(final Integer value) {
        return ((AbstractQueryBuilder<AdsGetAdsTargetingQuery, R>)this).unsafeParam("client_id", (int)value);
    }
    
    @ApiParam("include_deleted")
    public AdsGetAdsTargetingQuery includeDeleted(final Boolean value) {
        return ((AbstractQueryBuilder<AdsGetAdsTargetingQuery, R>)this).unsafeParam("include_deleted", (boolean)value);
    }
    
    @ApiParam("only_deleted")
    public AdsGetAdsTargetingQuery onlyDeleted(final Boolean value) {
        return ((AbstractQueryBuilder<AdsGetAdsTargetingQuery, R>)this).unsafeParam("only_deleted", (boolean)value);
    }
    
    @ApiParam("campaign_ids")
    public AdsGetAdsTargetingQuery campaignIds(final String value) {
        return ((AbstractQueryBuilder<AdsGetAdsTargetingQuery, R>)this).unsafeParam("campaign_ids", value);
    }
    
    @ApiParam("ad_ids")
    public AdsGetAdsTargetingQuery adIds(final String value) {
        return ((AbstractQueryBuilder<AdsGetAdsTargetingQuery, R>)this).unsafeParam("ad_ids", value);
    }
    
    @ApiParam("limit")
    public AdsGetAdsTargetingQuery limit(final Integer value) {
        return ((AbstractQueryBuilder<AdsGetAdsTargetingQuery, R>)this).unsafeParam("limit", (int)value);
    }
    
    @ApiParam("offset")
    public AdsGetAdsTargetingQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<AdsGetAdsTargetingQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @Override
    protected AdsGetAdsTargetingQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("account_id", "access_token");
    }
}
