// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.SearchItemsBasicSortDirection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.SearchItemsBasicSortBy;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.responses.SearchBasicResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MarketSearchItemsBasicQueryWithBasic extends AbstractQueryBuilder<MarketSearchItemsBasicQueryWithBasic, SearchBasicResponse>
{
    public MarketSearchItemsBasicQueryWithBasic(final VkApiClient client, final UserActor actor, final String q) {
        super(client, "market.searchItemsBasic", SearchBasicResponse.class);
        this.accessToken(actor.getAccessToken());
        this.q(q);
    }
    
    @ApiParam("q")
    public MarketSearchItemsBasicQueryWithBasic q(final String value) {
        return ((AbstractQueryBuilder<MarketSearchItemsBasicQueryWithBasic, R>)this).unsafeParam("q", value);
    }
    
    @ApiParam("offset")
    public MarketSearchItemsBasicQueryWithBasic offset(final Integer value) {
        return ((AbstractQueryBuilder<MarketSearchItemsBasicQueryWithBasic, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public MarketSearchItemsBasicQueryWithBasic count(final Integer value) {
        return ((AbstractQueryBuilder<MarketSearchItemsBasicQueryWithBasic, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("category_id")
    public MarketSearchItemsBasicQueryWithBasic categoryId(final Integer value) {
        return ((AbstractQueryBuilder<MarketSearchItemsBasicQueryWithBasic, R>)this).unsafeParam("category_id", (int)value);
    }
    
    @ApiParam("price_from")
    public MarketSearchItemsBasicQueryWithBasic priceFrom(final Integer value) {
        return ((AbstractQueryBuilder<MarketSearchItemsBasicQueryWithBasic, R>)this).unsafeParam("price_from", (int)value);
    }
    
    @ApiParam("price_to")
    public MarketSearchItemsBasicQueryWithBasic priceTo(final Integer value) {
        return ((AbstractQueryBuilder<MarketSearchItemsBasicQueryWithBasic, R>)this).unsafeParam("price_to", (int)value);
    }
    
    @ApiParam("sort_by")
    public MarketSearchItemsBasicQueryWithBasic sortBy(final SearchItemsBasicSortBy value) {
        return ((AbstractQueryBuilder<MarketSearchItemsBasicQueryWithBasic, R>)this).unsafeParam("sort_by", (EnumParam)value);
    }
    
    @ApiParam("sort_direction")
    public MarketSearchItemsBasicQueryWithBasic sortDirection(final SearchItemsBasicSortDirection value) {
        return ((AbstractQueryBuilder<MarketSearchItemsBasicQueryWithBasic, R>)this).unsafeParam("sort_direction", (EnumParam)value);
    }
    
    @ApiParam("country")
    public MarketSearchItemsBasicQueryWithBasic country(final Integer value) {
        return ((AbstractQueryBuilder<MarketSearchItemsBasicQueryWithBasic, R>)this).unsafeParam("country", (int)value);
    }
    
    @ApiParam("city")
    public MarketSearchItemsBasicQueryWithBasic city(final Integer value) {
        return ((AbstractQueryBuilder<MarketSearchItemsBasicQueryWithBasic, R>)this).unsafeParam("city", (int)value);
    }
    
    @ApiParam("only_my_groups")
    public MarketSearchItemsBasicQueryWithBasic onlyMyGroups(final Boolean value) {
        return ((AbstractQueryBuilder<MarketSearchItemsBasicQueryWithBasic, R>)this).unsafeParam("only_my_groups", (boolean)value);
    }
    
    @Override
    protected MarketSearchItemsBasicQueryWithBasic getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("q", "access_token");
    }
}
