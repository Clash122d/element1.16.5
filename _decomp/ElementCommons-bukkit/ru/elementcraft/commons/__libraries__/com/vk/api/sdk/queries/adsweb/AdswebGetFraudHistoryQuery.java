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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.adsweb.responses.GetFraudHistoryResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdswebGetFraudHistoryQuery extends AbstractQueryBuilder<AdswebGetFraudHistoryQuery, GetFraudHistoryResponse>
{
    public AdswebGetFraudHistoryQuery(final VkApiClient client, final UserActor actor, final Integer officeId) {
        super(client, "adsweb.getFraudHistory", GetFraudHistoryResponse.class);
        this.accessToken(actor.getAccessToken());
        this.officeId(officeId);
    }
    
    public AdswebGetFraudHistoryQuery(final VkApiClient client, final UserActor actor) {
        super(client, "adsweb.getFraudHistory", GetFraudHistoryResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("office_id")
    public AdswebGetFraudHistoryQuery officeId(final Integer value) {
        return ((AbstractQueryBuilder<AdswebGetFraudHistoryQuery, R>)this).unsafeParam("office_id", (int)value);
    }
    
    @ApiParam("sites_ids")
    public AdswebGetFraudHistoryQuery sitesIds(final String value) {
        return ((AbstractQueryBuilder<AdswebGetFraudHistoryQuery, R>)this).unsafeParam("sites_ids", value);
    }
    
    @ApiParam("limit")
    public AdswebGetFraudHistoryQuery limit(final Integer value) {
        return ((AbstractQueryBuilder<AdswebGetFraudHistoryQuery, R>)this).unsafeParam("limit", (int)value);
    }
    
    @ApiParam("offset")
    public AdswebGetFraudHistoryQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<AdswebGetFraudHistoryQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @Override
    protected AdswebGetFraudHistoryQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("office_id", "access_token");
    }
}
