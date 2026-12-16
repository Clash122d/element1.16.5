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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.adsweb.responses.GetAdUnitsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdswebGetAdUnitsQuery extends AbstractQueryBuilder<AdswebGetAdUnitsQuery, GetAdUnitsResponse>
{
    public AdswebGetAdUnitsQuery(final VkApiClient client, final UserActor actor, final Integer officeId) {
        super(client, "adsweb.getAdUnits", GetAdUnitsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.officeId(officeId);
    }
    
    public AdswebGetAdUnitsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "adsweb.getAdUnits", GetAdUnitsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("office_id")
    public AdswebGetAdUnitsQuery officeId(final Integer value) {
        return ((AbstractQueryBuilder<AdswebGetAdUnitsQuery, R>)this).unsafeParam("office_id", (int)value);
    }
    
    @ApiParam("sites_ids")
    public AdswebGetAdUnitsQuery sitesIds(final String value) {
        return ((AbstractQueryBuilder<AdswebGetAdUnitsQuery, R>)this).unsafeParam("sites_ids", value);
    }
    
    @ApiParam("ad_units_ids")
    public AdswebGetAdUnitsQuery adUnitsIds(final String value) {
        return ((AbstractQueryBuilder<AdswebGetAdUnitsQuery, R>)this).unsafeParam("ad_units_ids", value);
    }
    
    @ApiParam("fields")
    public AdswebGetAdUnitsQuery fields(final String value) {
        return ((AbstractQueryBuilder<AdswebGetAdUnitsQuery, R>)this).unsafeParam("fields", value);
    }
    
    @ApiParam("limit")
    public AdswebGetAdUnitsQuery limit(final Integer value) {
        return ((AbstractQueryBuilder<AdswebGetAdUnitsQuery, R>)this).unsafeParam("limit", (int)value);
    }
    
    @ApiParam("offset")
    public AdswebGetAdUnitsQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<AdswebGetAdUnitsQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @Override
    protected AdswebGetAdUnitsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("office_id", "access_token");
    }
}
