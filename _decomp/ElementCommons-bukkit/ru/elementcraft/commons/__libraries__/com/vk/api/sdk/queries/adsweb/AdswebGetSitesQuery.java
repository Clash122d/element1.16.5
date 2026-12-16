// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.adsweb;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.adsweb.responses.GetSitesResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdswebGetSitesQuery extends AbstractQueryBuilder<AdswebGetSitesQuery, GetSitesResponse>
{
    public AdswebGetSitesQuery(final VkApiClient client, final UserActor actor, final Integer officeId) {
        super(client, "adsweb.getSites", GetSitesResponse.class);
        this.accessToken(actor.getAccessToken());
        this.officeId(officeId);
    }
    
    public AdswebGetSitesQuery(final VkApiClient client, final UserActor actor) {
        super(client, "adsweb.getSites", GetSitesResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("office_id")
    public AdswebGetSitesQuery officeId(final Integer value) {
        return ((AbstractQueryBuilder<AdswebGetSitesQuery, R>)this).unsafeParam("office_id", (int)value);
    }
    
    @ApiParam("sites_ids")
    public AdswebGetSitesQuery sitesIds(final String value) {
        return ((AbstractQueryBuilder<AdswebGetSitesQuery, R>)this).unsafeParam("sites_ids", value);
    }
    
    @ApiParam("fields")
    public AdswebGetSitesQuery fields(final String value) {
        return ((AbstractQueryBuilder<AdswebGetSitesQuery, R>)this).unsafeParam("fields", value);
    }
    
    @ApiParam("limit")
    public AdswebGetSitesQuery limit(final Integer value) {
        return ((AbstractQueryBuilder<AdswebGetSitesQuery, R>)this).unsafeParam("limit", (int)value);
    }
    
    @ApiParam("offset")
    public AdswebGetSitesQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<AdswebGetSitesQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @Override
    protected AdswebGetSitesQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("office_id", "access_token");
    }
}
