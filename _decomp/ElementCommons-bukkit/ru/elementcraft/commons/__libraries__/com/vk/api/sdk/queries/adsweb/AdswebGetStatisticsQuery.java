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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.adsweb.responses.GetStatisticsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdswebGetStatisticsQuery extends AbstractQueryBuilder<AdswebGetStatisticsQuery, GetStatisticsResponse>
{
    public AdswebGetStatisticsQuery(final VkApiClient client, final UserActor actor, final Integer officeId, final String idsType, final String ids, final String period, final String dateFrom, final String dateTo) {
        super(client, "adsweb.getStatistics", GetStatisticsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.officeId(officeId);
        this.idsType(idsType);
        this.ids(ids);
        this.period(period);
        this.dateFrom(dateFrom);
        this.dateTo(dateTo);
    }
    
    public AdswebGetStatisticsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "adsweb.getStatistics", GetStatisticsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("office_id")
    public AdswebGetStatisticsQuery officeId(final Integer value) {
        return ((AbstractQueryBuilder<AdswebGetStatisticsQuery, R>)this).unsafeParam("office_id", (int)value);
    }
    
    @ApiParam("ids_type")
    public AdswebGetStatisticsQuery idsType(final String value) {
        return ((AbstractQueryBuilder<AdswebGetStatisticsQuery, R>)this).unsafeParam("ids_type", value);
    }
    
    @ApiParam("ids")
    public AdswebGetStatisticsQuery ids(final String value) {
        return ((AbstractQueryBuilder<AdswebGetStatisticsQuery, R>)this).unsafeParam("ids", value);
    }
    
    @ApiParam("period")
    public AdswebGetStatisticsQuery period(final String value) {
        return ((AbstractQueryBuilder<AdswebGetStatisticsQuery, R>)this).unsafeParam("period", value);
    }
    
    @ApiParam("date_from")
    public AdswebGetStatisticsQuery dateFrom(final String value) {
        return ((AbstractQueryBuilder<AdswebGetStatisticsQuery, R>)this).unsafeParam("date_from", value);
    }
    
    @ApiParam("date_to")
    public AdswebGetStatisticsQuery dateTo(final String value) {
        return ((AbstractQueryBuilder<AdswebGetStatisticsQuery, R>)this).unsafeParam("date_to", value);
    }
    
    @ApiParam("fields")
    public AdswebGetStatisticsQuery fields(final String value) {
        return ((AbstractQueryBuilder<AdswebGetStatisticsQuery, R>)this).unsafeParam("fields", value);
    }
    
    @ApiParam("limit")
    public AdswebGetStatisticsQuery limit(final Integer value) {
        return ((AbstractQueryBuilder<AdswebGetStatisticsQuery, R>)this).unsafeParam("limit", (int)value);
    }
    
    @ApiParam("page_id")
    public AdswebGetStatisticsQuery pageId(final String value) {
        return ((AbstractQueryBuilder<AdswebGetStatisticsQuery, R>)this).unsafeParam("page_id", value);
    }
    
    @Override
    protected AdswebGetStatisticsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("ids_type", "date_from", "office_id", "period", "ids", "access_token", "date_to");
    }
}
