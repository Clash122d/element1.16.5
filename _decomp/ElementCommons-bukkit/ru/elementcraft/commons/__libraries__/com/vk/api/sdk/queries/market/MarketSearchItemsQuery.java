// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.SearchItemsSortDirection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.SearchItemsSortBy;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.responses.SearchResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MarketSearchItemsQuery extends AbstractQueryBuilder<MarketSearchItemsQuery, SearchResponse>
{
    public MarketSearchItemsQuery(final VkApiClient client, final UserActor actor, final String q) {
        super(client, "market.searchItems", SearchResponse.class);
        this.accessToken(actor.getAccessToken());
        this.q(q);
    }
    
    public MarketSearchItemsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "market.searchItems", SearchResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("q")
    public MarketSearchItemsQuery q(final String value) {
        return ((AbstractQueryBuilder<MarketSearchItemsQuery, R>)this).unsafeParam("q", value);
    }
    
    @ApiParam("offset")
    public MarketSearchItemsQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<MarketSearchItemsQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public MarketSearchItemsQuery count(final Integer value) {
        return ((AbstractQueryBuilder<MarketSearchItemsQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("category_id")
    public MarketSearchItemsQuery categoryId(final Integer value) {
        return ((AbstractQueryBuilder<MarketSearchItemsQuery, R>)this).unsafeParam("category_id", (int)value);
    }
    
    @ApiParam("price_from")
    public MarketSearchItemsQuery priceFrom(final Integer value) {
        return ((AbstractQueryBuilder<MarketSearchItemsQuery, R>)this).unsafeParam("price_from", (int)value);
    }
    
    @ApiParam("price_to")
    public MarketSearchItemsQuery priceTo(final Integer value) {
        return ((AbstractQueryBuilder<MarketSearchItemsQuery, R>)this).unsafeParam("price_to", (int)value);
    }
    
    @ApiParam("sort_by")
    public MarketSearchItemsQuery sortBy(final SearchItemsSortBy value) {
        return ((AbstractQueryBuilder<MarketSearchItemsQuery, R>)this).unsafeParam("sort_by", (EnumParam)value);
    }
    
    @ApiParam("sort_direction")
    public MarketSearchItemsQuery sortDirection(final SearchItemsSortDirection value) {
        return ((AbstractQueryBuilder<MarketSearchItemsQuery, R>)this).unsafeParam("sort_direction", (EnumParam)value);
    }
    
    @ApiParam("country")
    public MarketSearchItemsQuery country(final Integer value) {
        return ((AbstractQueryBuilder<MarketSearchItemsQuery, R>)this).unsafeParam("country", (int)value);
    }
    
    @ApiParam("city")
    public MarketSearchItemsQuery city(final Integer value) {
        return ((AbstractQueryBuilder<MarketSearchItemsQuery, R>)this).unsafeParam("city", (int)value);
    }
    
    @Override
    protected MarketSearchItemsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("q", "access_token");
    }
}
