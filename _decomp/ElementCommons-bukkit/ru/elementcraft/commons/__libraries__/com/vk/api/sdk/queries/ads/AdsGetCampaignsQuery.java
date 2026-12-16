// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads;

import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.responses.GetCampaignsResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdsGetCampaignsQuery extends AbstractQueryBuilder<AdsGetCampaignsQuery, List<GetCampaignsResponse>>
{
    public AdsGetCampaignsQuery(final VkApiClient client, final UserActor actor, final Integer accountId) {
        super(client, "ads.getCampaigns", Utils.buildParametrizedType(List.class, GetCampaignsResponse.class));
        this.accessToken(actor.getAccessToken());
        this.accountId(accountId);
    }
    
    public AdsGetCampaignsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "ads.getCampaigns", Utils.buildParametrizedType(List.class, GetCampaignsResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("account_id")
    public AdsGetCampaignsQuery accountId(final Integer value) {
        return ((AbstractQueryBuilder<AdsGetCampaignsQuery, R>)this).unsafeParam("account_id", (int)value);
    }
    
    @ApiParam("client_id")
    public AdsGetCampaignsQuery clientId(final Integer value) {
        return ((AbstractQueryBuilder<AdsGetCampaignsQuery, R>)this).unsafeParam("client_id", (int)value);
    }
    
    @ApiParam("include_deleted")
    public AdsGetCampaignsQuery includeDeleted(final Boolean value) {
        return ((AbstractQueryBuilder<AdsGetCampaignsQuery, R>)this).unsafeParam("include_deleted", (boolean)value);
    }
    
    @ApiParam("campaign_ids")
    public AdsGetCampaignsQuery campaignIds(final String value) {
        return ((AbstractQueryBuilder<AdsGetCampaignsQuery, R>)this).unsafeParam("campaign_ids", value);
    }
    
    @ApiParam("fields")
    public AdsGetCampaignsQuery fields(final String... value) {
        return ((AbstractQueryBuilder<AdsGetCampaignsQuery, R>)this).unsafeParam("fields", value);
    }
    
    @ApiParam("fields")
    public AdsGetCampaignsQuery fields(final List<String> value) {
        return ((AbstractQueryBuilder<AdsGetCampaignsQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected AdsGetCampaignsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("account_id", "access_token");
    }
}
