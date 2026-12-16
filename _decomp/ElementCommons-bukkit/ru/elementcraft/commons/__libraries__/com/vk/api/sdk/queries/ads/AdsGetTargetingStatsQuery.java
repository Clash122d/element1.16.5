// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.GetTargetingStatsAdFormat;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.responses.GetTargetingStatsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdsGetTargetingStatsQuery extends AbstractQueryBuilder<AdsGetTargetingStatsQuery, GetTargetingStatsResponse>
{
    public AdsGetTargetingStatsQuery(final VkApiClient client, final UserActor actor, final Integer accountId, final String linkUrl) {
        super(client, "ads.getTargetingStats", GetTargetingStatsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.accountId(accountId);
        this.linkUrl(linkUrl);
    }
    
    public AdsGetTargetingStatsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "ads.getTargetingStats", GetTargetingStatsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("account_id")
    public AdsGetTargetingStatsQuery accountId(final Integer value) {
        return ((AbstractQueryBuilder<AdsGetTargetingStatsQuery, R>)this).unsafeParam("account_id", (int)value);
    }
    
    @ApiParam("client_id")
    public AdsGetTargetingStatsQuery clientId(final Integer value) {
        return ((AbstractQueryBuilder<AdsGetTargetingStatsQuery, R>)this).unsafeParam("client_id", (int)value);
    }
    
    @ApiParam("criteria")
    public AdsGetTargetingStatsQuery criteria(final String value) {
        return ((AbstractQueryBuilder<AdsGetTargetingStatsQuery, R>)this).unsafeParam("criteria", value);
    }
    
    @ApiParam("ad_id")
    public AdsGetTargetingStatsQuery adId(final Integer value) {
        return ((AbstractQueryBuilder<AdsGetTargetingStatsQuery, R>)this).unsafeParam("ad_id", (int)value);
    }
    
    @ApiParam("ad_format")
    public AdsGetTargetingStatsQuery adFormat(final GetTargetingStatsAdFormat value) {
        return ((AbstractQueryBuilder<AdsGetTargetingStatsQuery, R>)this).unsafeParam("ad_format", (EnumParam)value);
    }
    
    @ApiParam("ad_platform")
    public AdsGetTargetingStatsQuery adPlatform(final String value) {
        return ((AbstractQueryBuilder<AdsGetTargetingStatsQuery, R>)this).unsafeParam("ad_platform", value);
    }
    
    @ApiParam("ad_platform_no_wall")
    public AdsGetTargetingStatsQuery adPlatformNoWall(final String value) {
        return ((AbstractQueryBuilder<AdsGetTargetingStatsQuery, R>)this).unsafeParam("ad_platform_no_wall", value);
    }
    
    @ApiParam("ad_platform_no_ad_network")
    public AdsGetTargetingStatsQuery adPlatformNoAdNetwork(final String value) {
        return ((AbstractQueryBuilder<AdsGetTargetingStatsQuery, R>)this).unsafeParam("ad_platform_no_ad_network", value);
    }
    
    @ApiParam("publisher_platforms")
    public AdsGetTargetingStatsQuery publisherPlatforms(final String value) {
        return ((AbstractQueryBuilder<AdsGetTargetingStatsQuery, R>)this).unsafeParam("publisher_platforms", value);
    }
    
    @ApiParam("link_url")
    public AdsGetTargetingStatsQuery linkUrl(final String value) {
        return ((AbstractQueryBuilder<AdsGetTargetingStatsQuery, R>)this).unsafeParam("link_url", value);
    }
    
    @ApiParam("link_domain")
    public AdsGetTargetingStatsQuery linkDomain(final String value) {
        return ((AbstractQueryBuilder<AdsGetTargetingStatsQuery, R>)this).unsafeParam("link_domain", value);
    }
    
    @ApiParam("need_precise")
    public AdsGetTargetingStatsQuery needPrecise(final Boolean value) {
        return ((AbstractQueryBuilder<AdsGetTargetingStatsQuery, R>)this).unsafeParam("need_precise", (boolean)value);
    }
    
    @ApiParam("impressions_limit_period")
    public AdsGetTargetingStatsQuery impressionsLimitPeriod(final Integer value) {
        return ((AbstractQueryBuilder<AdsGetTargetingStatsQuery, R>)this).unsafeParam("impressions_limit_period", (int)value);
    }
    
    @Override
    protected AdsGetTargetingStatsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("link_url", "account_id", "access_token");
    }
}
