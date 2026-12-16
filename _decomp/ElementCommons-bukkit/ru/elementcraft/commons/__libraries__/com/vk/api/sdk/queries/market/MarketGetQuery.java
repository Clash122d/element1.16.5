// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.responses.GetResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MarketGetQuery extends AbstractQueryBuilder<MarketGetQuery, GetResponse>
{
    public MarketGetQuery(final VkApiClient client, final UserActor actor, final Long ownerId) {
        super(client, "market.get", GetResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
    }
    
    public MarketGetQuery(final VkApiClient client, final UserActor actor) {
        super(client, "market.get", GetResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public MarketGetQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<MarketGetQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("album_id")
    public MarketGetQuery albumId(final Integer value) {
        return ((AbstractQueryBuilder<MarketGetQuery, R>)this).unsafeParam("album_id", (int)value);
    }
    
    @ApiParam("count")
    public MarketGetQuery count(final Integer value) {
        return ((AbstractQueryBuilder<MarketGetQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("offset")
    public MarketGetQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<MarketGetQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("extended")
    public MarketGetQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<MarketGetQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("date_from")
    public MarketGetQuery dateFrom(final String value) {
        return ((AbstractQueryBuilder<MarketGetQuery, R>)this).unsafeParam("date_from", value);
    }
    
    @ApiParam("date_to")
    public MarketGetQuery dateTo(final String value) {
        return ((AbstractQueryBuilder<MarketGetQuery, R>)this).unsafeParam("date_to", value);
    }
    
    @ApiParam("need_variants")
    public MarketGetQuery needVariants(final Boolean value) {
        return ((AbstractQueryBuilder<MarketGetQuery, R>)this).unsafeParam("need_variants", (boolean)value);
    }
    
    @ApiParam("with_disabled")
    public MarketGetQuery withDisabled(final Boolean value) {
        return ((AbstractQueryBuilder<MarketGetQuery, R>)this).unsafeParam("with_disabled", (boolean)value);
    }
    
    @ApiParam("fields")
    public MarketGetQuery fields(final String... value) {
        return ((AbstractQueryBuilder<MarketGetQuery, R>)this).unsafeParam("fields", value);
    }
    
    @ApiParam("fields")
    public MarketGetQuery fields(final List<String> value) {
        return ((AbstractQueryBuilder<MarketGetQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected MarketGetQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("owner_id", "access_token");
    }
}
