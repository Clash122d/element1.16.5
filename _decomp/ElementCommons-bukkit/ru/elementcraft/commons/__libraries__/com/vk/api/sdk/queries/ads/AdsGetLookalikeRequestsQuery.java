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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.responses.GetLookalikeRequestsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdsGetLookalikeRequestsQuery extends AbstractQueryBuilder<AdsGetLookalikeRequestsQuery, GetLookalikeRequestsResponse>
{
    public AdsGetLookalikeRequestsQuery(final VkApiClient client, final UserActor actor, final Integer accountId) {
        super(client, "ads.getLookalikeRequests", GetLookalikeRequestsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.accountId(accountId);
    }
    
    public AdsGetLookalikeRequestsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "ads.getLookalikeRequests", GetLookalikeRequestsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("account_id")
    public AdsGetLookalikeRequestsQuery accountId(final Integer value) {
        return ((AbstractQueryBuilder<AdsGetLookalikeRequestsQuery, R>)this).unsafeParam("account_id", (int)value);
    }
    
    @ApiParam("client_id")
    public AdsGetLookalikeRequestsQuery clientId(final Integer value) {
        return ((AbstractQueryBuilder<AdsGetLookalikeRequestsQuery, R>)this).unsafeParam("client_id", (int)value);
    }
    
    @ApiParam("requests_ids")
    public AdsGetLookalikeRequestsQuery requestsIds(final String value) {
        return ((AbstractQueryBuilder<AdsGetLookalikeRequestsQuery, R>)this).unsafeParam("requests_ids", value);
    }
    
    @ApiParam("offset")
    public AdsGetLookalikeRequestsQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<AdsGetLookalikeRequestsQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("limit")
    public AdsGetLookalikeRequestsQuery limit(final Integer value) {
        return ((AbstractQueryBuilder<AdsGetLookalikeRequestsQuery, R>)this).unsafeParam("limit", (int)value);
    }
    
    @ApiParam("sort_by")
    public AdsGetLookalikeRequestsQuery sortBy(final String value) {
        return ((AbstractQueryBuilder<AdsGetLookalikeRequestsQuery, R>)this).unsafeParam("sort_by", value);
    }
    
    @Override
    protected AdsGetLookalikeRequestsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("account_id", "access_token");
    }
}
