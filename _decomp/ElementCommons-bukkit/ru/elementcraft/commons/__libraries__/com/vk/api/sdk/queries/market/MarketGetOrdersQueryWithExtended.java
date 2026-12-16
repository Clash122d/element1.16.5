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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.responses.GetOrdersExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MarketGetOrdersQueryWithExtended extends AbstractQueryBuilder<MarketGetOrdersQueryWithExtended, GetOrdersExtendedResponse>
{
    public MarketGetOrdersQueryWithExtended(final VkApiClient client, final UserActor actor) {
        super(client, "market.getOrders", GetOrdersExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.extended(true);
    }
    
    @ApiParam("offset")
    public MarketGetOrdersQueryWithExtended offset(final Integer value) {
        return ((AbstractQueryBuilder<MarketGetOrdersQueryWithExtended, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public MarketGetOrdersQueryWithExtended count(final Integer value) {
        return ((AbstractQueryBuilder<MarketGetOrdersQueryWithExtended, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("extended")
    protected MarketGetOrdersQueryWithExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<MarketGetOrdersQueryWithExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("date_from")
    public MarketGetOrdersQueryWithExtended dateFrom(final String value) {
        return ((AbstractQueryBuilder<MarketGetOrdersQueryWithExtended, R>)this).unsafeParam("date_from", value);
    }
    
    @ApiParam("date_to")
    public MarketGetOrdersQueryWithExtended dateTo(final String value) {
        return ((AbstractQueryBuilder<MarketGetOrdersQueryWithExtended, R>)this).unsafeParam("date_to", value);
    }
    
    @Override
    protected MarketGetOrdersQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
