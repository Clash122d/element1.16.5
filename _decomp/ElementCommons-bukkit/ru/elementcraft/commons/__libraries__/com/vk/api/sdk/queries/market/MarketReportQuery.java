// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.ReportReason;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MarketReportQuery extends AbstractQueryBuilder<MarketReportQuery, OkResponse>
{
    public MarketReportQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final Integer itemId) {
        super(client, "market.report", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.itemId(itemId);
    }
    
    public MarketReportQuery(final VkApiClient client, final UserActor actor) {
        super(client, "market.report", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public MarketReportQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<MarketReportQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("item_id")
    public MarketReportQuery itemId(final Integer value) {
        return ((AbstractQueryBuilder<MarketReportQuery, R>)this).unsafeParam("item_id", (int)value);
    }
    
    @ApiParam("reason")
    public MarketReportQuery reason(final ReportReason value) {
        return ((AbstractQueryBuilder<MarketReportQuery, R>)this).unsafeParam("reason", (EnumParam)value);
    }
    
    @Override
    protected MarketReportQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("item_id", "owner_id", "access_token");
    }
}
