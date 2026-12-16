// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads;

import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.GetDemographicsPeriod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.GetDemographicsIdsType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.responses.GetDemographicsResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdsGetDemographicsQuery extends AbstractQueryBuilder<AdsGetDemographicsQuery, List<GetDemographicsResponse>>
{
    public AdsGetDemographicsQuery(final VkApiClient client, final UserActor actor, final Integer accountId, final GetDemographicsIdsType idsType, final String ids, final GetDemographicsPeriod period, final String dateFrom, final String dateTo) {
        super(client, "ads.getDemographics", Utils.buildParametrizedType(List.class, GetDemographicsResponse.class));
        this.accessToken(actor.getAccessToken());
        this.accountId(accountId);
        this.idsType(idsType);
        this.ids(ids);
        this.period(period);
        this.dateFrom(dateFrom);
        this.dateTo(dateTo);
    }
    
    public AdsGetDemographicsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "ads.getDemographics", Utils.buildParametrizedType(List.class, GetDemographicsResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("account_id")
    public AdsGetDemographicsQuery accountId(final Integer value) {
        return ((AbstractQueryBuilder<AdsGetDemographicsQuery, R>)this).unsafeParam("account_id", (int)value);
    }
    
    @ApiParam("ids_type")
    public AdsGetDemographicsQuery idsType(final GetDemographicsIdsType value) {
        return ((AbstractQueryBuilder<AdsGetDemographicsQuery, R>)this).unsafeParam("ids_type", (EnumParam)value);
    }
    
    @ApiParam("ids")
    public AdsGetDemographicsQuery ids(final String value) {
        return ((AbstractQueryBuilder<AdsGetDemographicsQuery, R>)this).unsafeParam("ids", value);
    }
    
    @ApiParam("period")
    public AdsGetDemographicsQuery period(final GetDemographicsPeriod value) {
        return ((AbstractQueryBuilder<AdsGetDemographicsQuery, R>)this).unsafeParam("period", (EnumParam)value);
    }
    
    @ApiParam("date_from")
    public AdsGetDemographicsQuery dateFrom(final String value) {
        return ((AbstractQueryBuilder<AdsGetDemographicsQuery, R>)this).unsafeParam("date_from", value);
    }
    
    @ApiParam("date_to")
    public AdsGetDemographicsQuery dateTo(final String value) {
        return ((AbstractQueryBuilder<AdsGetDemographicsQuery, R>)this).unsafeParam("date_to", value);
    }
    
    @Override
    protected AdsGetDemographicsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("ids_type", "date_from", "period", "ids", "account_id", "access_token", "date_to");
    }
}
