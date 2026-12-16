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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.responses.GetAdsLayoutResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdsGetAdsLayoutQuery extends AbstractQueryBuilder<AdsGetAdsLayoutQuery, List<GetAdsLayoutResponse>>
{
    public AdsGetAdsLayoutQuery(final VkApiClient client, final UserActor actor, final Integer accountId) {
        super(client, "ads.getAdsLayout", Utils.buildParametrizedType(List.class, GetAdsLayoutResponse.class));
        this.accessToken(actor.getAccessToken());
        this.accountId(accountId);
    }
    
    public AdsGetAdsLayoutQuery(final VkApiClient client, final UserActor actor) {
        super(client, "ads.getAdsLayout", Utils.buildParametrizedType(List.class, GetAdsLayoutResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("account_id")
    public AdsGetAdsLayoutQuery accountId(final Integer value) {
        return ((AbstractQueryBuilder<AdsGetAdsLayoutQuery, R>)this).unsafeParam("account_id", (int)value);
    }
    
    @ApiParam("client_id")
    public AdsGetAdsLayoutQuery clientId(final Integer value) {
        return ((AbstractQueryBuilder<AdsGetAdsLayoutQuery, R>)this).unsafeParam("client_id", (int)value);
    }
    
    @ApiParam("include_deleted")
    public AdsGetAdsLayoutQuery includeDeleted(final Boolean value) {
        return ((AbstractQueryBuilder<AdsGetAdsLayoutQuery, R>)this).unsafeParam("include_deleted", (boolean)value);
    }
    
    @ApiParam("only_deleted")
    public AdsGetAdsLayoutQuery onlyDeleted(final Boolean value) {
        return ((AbstractQueryBuilder<AdsGetAdsLayoutQuery, R>)this).unsafeParam("only_deleted", (boolean)value);
    }
    
    @ApiParam("campaign_ids")
    public AdsGetAdsLayoutQuery campaignIds(final String value) {
        return ((AbstractQueryBuilder<AdsGetAdsLayoutQuery, R>)this).unsafeParam("campaign_ids", value);
    }
    
    @ApiParam("ad_ids")
    public AdsGetAdsLayoutQuery adIds(final String value) {
        return ((AbstractQueryBuilder<AdsGetAdsLayoutQuery, R>)this).unsafeParam("ad_ids", value);
    }
    
    @ApiParam("limit")
    public AdsGetAdsLayoutQuery limit(final Integer value) {
        return ((AbstractQueryBuilder<AdsGetAdsLayoutQuery, R>)this).unsafeParam("limit", (int)value);
    }
    
    @ApiParam("offset")
    public AdsGetAdsLayoutQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<AdsGetAdsLayoutQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @Override
    protected AdsGetAdsLayoutQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("account_id", "access_token");
    }
}
