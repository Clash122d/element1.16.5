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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.responses.SearchExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MarketSearchQueryWithExtended extends AbstractQueryBuilder<MarketSearchQueryWithExtended, SearchExtendedResponse>
{
    public MarketSearchQueryWithExtended(final VkApiClient client, final UserActor actor, final Long ownerId) {
        super(client, "market.search", SearchExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.extended(true);
    }
    
    @ApiParam("owner_id")
    public MarketSearchQueryWithExtended ownerId(final Long value) {
        return ((AbstractQueryBuilder<MarketSearchQueryWithExtended, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("album_id")
    public MarketSearchQueryWithExtended albumId(final Integer value) {
        return ((AbstractQueryBuilder<MarketSearchQueryWithExtended, R>)this).unsafeParam("album_id", (int)value);
    }
    
    @ApiParam("q")
    public MarketSearchQueryWithExtended q(final String value) {
        return ((AbstractQueryBuilder<MarketSearchQueryWithExtended, R>)this).unsafeParam("q", value);
    }
    
    @ApiParam("price_from")
    public MarketSearchQueryWithExtended priceFrom(final Integer value) {
        return ((AbstractQueryBuilder<MarketSearchQueryWithExtended, R>)this).unsafeParam("price_from", (int)value);
    }
    
    @ApiParam("price_to")
    public MarketSearchQueryWithExtended priceTo(final Integer value) {
        return ((AbstractQueryBuilder<MarketSearchQueryWithExtended, R>)this).unsafeParam("price_to", (int)value);
    }
    
    @ApiParam("sort")
    public MarketSearchQueryWithExtended sort(final SearchSort value) {
        return ((AbstractQueryBuilder<MarketSearchQueryWithExtended, R>)this).unsafeParam("sort", (EnumParam)value);
    }
    
    @ApiParam("rev")
    public MarketSearchQueryWithExtended rev(final SearchRev value) {
        return ((AbstractQueryBuilder<MarketSearchQueryWithExtended, R>)this).unsafeParam("rev", (EnumParam)value);
    }
    
    @ApiParam("offset")
    public MarketSearchQueryWithExtended offset(final Integer value) {
        return ((AbstractQueryBuilder<MarketSearchQueryWithExtended, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public MarketSearchQueryWithExtended count(final Integer value) {
        return ((AbstractQueryBuilder<MarketSearchQueryWithExtended, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("extended")
    protected MarketSearchQueryWithExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<MarketSearchQueryWithExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("need_variants")
    public MarketSearchQueryWithExtended needVariants(final Boolean value) {
        return ((AbstractQueryBuilder<MarketSearchQueryWithExtended, R>)this).unsafeParam("need_variants", (boolean)value);
    }
    
    @ApiParam("status")
    public MarketSearchQueryWithExtended status(final Integer... value) {
        return ((AbstractQueryBuilder<MarketSearchQueryWithExtended, R>)this).unsafeParam("status", value);
    }
    
    @ApiParam("status")
    public MarketSearchQueryWithExtended status(final List<Integer> value) {
        return ((AbstractQueryBuilder<MarketSearchQueryWithExtended, R>)this).unsafeParam("status", value);
    }
    
    @Override
    protected MarketSearchQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("owner_id", "access_token");
    }
}
