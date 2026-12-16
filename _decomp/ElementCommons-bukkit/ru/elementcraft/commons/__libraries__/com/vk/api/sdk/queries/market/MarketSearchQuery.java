// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.SearchRev;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.SearchSort;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.responses.SearchResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MarketSearchQuery extends AbstractQueryBuilder<MarketSearchQuery, SearchResponse>
{
    public MarketSearchQuery(final VkApiClient client, final UserActor actor, final Long ownerId) {
        super(client, "market.search", SearchResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
    }
    
    public MarketSearchQuery(final VkApiClient client, final UserActor actor) {
        super(client, "market.search", SearchResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public MarketSearchQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<MarketSearchQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("album_id")
    public MarketSearchQuery albumId(final Integer value) {
        return ((AbstractQueryBuilder<MarketSearchQuery, R>)this).unsafeParam("album_id", (int)value);
    }
    
    @ApiParam("q")
    public MarketSearchQuery q(final String value) {
        return ((AbstractQueryBuilder<MarketSearchQuery, R>)this).unsafeParam("q", value);
    }
    
    @ApiParam("price_from")
    public MarketSearchQuery priceFrom(final Integer value) {
        return ((AbstractQueryBuilder<MarketSearchQuery, R>)this).unsafeParam("price_from", (int)value);
    }
    
    @ApiParam("price_to")
    public MarketSearchQuery priceTo(final Integer value) {
        return ((AbstractQueryBuilder<MarketSearchQuery, R>)this).unsafeParam("price_to", (int)value);
    }
    
    @ApiParam("sort")
    public MarketSearchQuery sort(final SearchSort value) {
        return ((AbstractQueryBuilder<MarketSearchQuery, R>)this).unsafeParam("sort", (EnumParam)value);
    }
    
    @ApiParam("rev")
    public MarketSearchQuery rev(final SearchRev value) {
        return ((AbstractQueryBuilder<MarketSearchQuery, R>)this).unsafeParam("rev", (EnumParam)value);
    }
    
    @ApiParam("offset")
    public MarketSearchQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<MarketSearchQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public MarketSearchQuery count(final Integer value) {
        return ((AbstractQueryBuilder<MarketSearchQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("extended")
    public MarketSearchQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<MarketSearchQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("need_variants")
    public MarketSearchQuery needVariants(final Boolean value) {
        return ((AbstractQueryBuilder<MarketSearchQuery, R>)this).unsafeParam("need_variants", (boolean)value);
    }
    
    @ApiParam("status")
    public MarketSearchQuery status(final Integer... value) {
        return ((AbstractQueryBuilder<MarketSearchQuery, R>)this).unsafeParam("status", value);
    }
    
    @ApiParam("status")
    public MarketSearchQuery status(final List<Integer> value) {
        return ((AbstractQueryBuilder<MarketSearchQuery, R>)this).unsafeParam("status", value);
    }
    
    @Override
    protected MarketSearchQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("owner_id", "access_token");
    }
}
