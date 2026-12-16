// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads;

import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.GetStatisticsPeriod;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.GetStatisticsIdsType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.responses.GetStatisticsResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdsGetStatisticsQuery extends AbstractQueryBuilder<AdsGetStatisticsQuery, List<GetStatisticsResponse>>
{
    public AdsGetStatisticsQuery(final VkApiClient client, final UserActor actor, final Integer accountId, final GetStatisticsIdsType idsType, final String ids, final GetStatisticsPeriod period, final String dateFrom, final String dateTo) {
        super(client, "ads.getStatistics", Utils.buildParametrizedType(List.class, GetStatisticsResponse.class));
        this.accessToken(actor.getAccessToken());
        this.accountId(accountId);
        this.idsType(idsType);
        this.ids(ids);
        this.period(period);
        this.dateFrom(dateFrom);
        this.dateTo(dateTo);
    }
    
    public AdsGetStatisticsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "ads.getStatistics", Utils.buildParametrizedType(List.class, GetStatisticsResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("account_id")
    public AdsGetStatisticsQuery accountId(final Integer value) {
        return ((AbstractQueryBuilder<AdsGetStatisticsQuery, R>)this).unsafeParam("account_id", (int)value);
    }
    
    @ApiParam("ids_type")
    public AdsGetStatisticsQuery idsType(final GetStatisticsIdsType value) {
        return ((AbstractQueryBuilder<AdsGetStatisticsQuery, R>)this).unsafeParam("ids_type", (EnumParam)value);
    }
    
    @ApiParam("ids")
    public AdsGetStatisticsQuery ids(final String value) {
        return ((AbstractQueryBuilder<AdsGetStatisticsQuery, R>)this).unsafeParam("ids", value);
    }
    
    @ApiParam("period")
    public AdsGetStatisticsQuery period(final GetStatisticsPeriod value) {
        return ((AbstractQueryBuilder<AdsGetStatisticsQuery, R>)this).unsafeParam("period", (EnumParam)value);
    }
    
    @ApiParam("date_from")
    public AdsGetStatisticsQuery dateFrom(final String value) {
        return ((AbstractQueryBuilder<AdsGetStatisticsQuery, R>)this).unsafeParam("date_from", value);
    }
    
    @ApiParam("date_to")
    public AdsGetStatisticsQuery dateTo(final String value) {
        return ((AbstractQueryBuilder<AdsGetStatisticsQuery, R>)this).unsafeParam("date_to", value);
    }
    
    @ApiParam("stats_fields")
    public AdsGetStatisticsQuery statsFields(final String... value) {
        return ((AbstractQueryBuilder<AdsGetStatisticsQuery, R>)this).unsafeParam("stats_fields", value);
    }
    
    @ApiParam("stats_fields")
    public AdsGetStatisticsQuery statsFields(final List<String> value) {
        return ((AbstractQueryBuilder<AdsGetStatisticsQuery, R>)this).unsafeParam("stats_fields", value);
    }
    
    @Override
    protected AdsGetStatisticsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("ids_type", "date_from", "period", "ids", "account_id", "access_token", "date_to");
    }
}
