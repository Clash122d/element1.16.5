// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.responses.GetOrdersResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MarketGetOrdersQuery extends AbstractQueryBuilder<MarketGetOrdersQuery, GetOrdersResponse>
{
    public MarketGetOrdersQuery(final VkApiClient client, final UserActor actor) {
        super(client, "market.getOrders", GetOrdersResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("offset")
    public MarketGetOrdersQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<MarketGetOrdersQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public MarketGetOrdersQuery count(final Integer value) {
        return ((AbstractQueryBuilder<MarketGetOrdersQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("extended")
    public MarketGetOrdersQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<MarketGetOrdersQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("date_from")
    public MarketGetOrdersQuery dateFrom(final String value) {
        return ((AbstractQueryBuilder<MarketGetOrdersQuery, R>)this).unsafeParam("date_from", value);
    }
    
    @ApiParam("date_to")
    public MarketGetOrdersQuery dateTo(final String value) {
        return ((AbstractQueryBuilder<MarketGetOrdersQuery, R>)this).unsafeParam("date_to", value);
    }
    
    @Override
    protected MarketGetOrdersQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
